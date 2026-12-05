package com.subjunctify

import android.content.Context
import android.util.Log
import androidx.room.Entity
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Transaction
import androidx.room.Upsert
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.time.Instant
import java.time.ZoneId
import kotlin.random.Random

/**
 * A row changed on this phone that Supabase doesn't have yet. [rowKey] is the exercise ID of a card or
 * the lesson ID of a round. [queuedAt] changes on every write, so an upload only clears the entry if
 * nothing has changed the row since it was read.
 */
@Entity(tableName = "pending_upload", primaryKeys = ["kind", "rowKey", "mode"])
data class PendingUpload(val kind: String, val rowKey: String, val mode: Mode, val queuedAt: Long)

private const val CARD = "card"
private const val ROUND = "round"

@Dao
interface ReviewCardDao {
    @Query("SELECT * FROM review_card")
    fun observeAll(): Flow<List<ReviewCard>>

    @Query("SELECT * FROM review_card WHERE exerciseId = :exerciseId AND mode = :mode")
    suspend fun find(exerciseId: String, mode: Mode): ReviewCard?

    @Upsert
    suspend fun save(card: ReviewCard)

    @Upsert
    suspend fun queue(pending: PendingUpload)

    @Transaction
    suspend fun recordAnswer(exerciseId: String, mode: Mode, passed: Boolean, now: Instant, zone: ZoneId) {
        val card = find(exerciseId, mode) ?: ReviewCard(exerciseId, mode)
        save(card.afterAnswer(passed, now, zone))
        queue(PendingUpload(CARD, exerciseId, mode, Random.nextLong()))
    }

    /**
     * Takes Supabase's cards, except where this phone has an answer still to upload, which is newer.
     * Cards only on this phone are kept: the local database is a cache, but deleting is never needed.
     */
    @Transaction
    suspend fun mergeRemote(remote: List<ReviewCard>, pending: Set<Pair<String, Mode>>) {
        for (card in remote) {
            if (card.exerciseId to card.mode in pending) continue
            val local = find(card.exerciseId, card.mode)
            if (local == null || !local.matchesRemote(card)) save(card)
        }
    }
}

@Dao
interface LessonRoundDao {
    @Query("SELECT * FROM lesson_round")
    fun observeAll(): Flow<List<LessonRound>>

    @Query("SELECT * FROM lesson_round WHERE lessonId = :lessonId AND mode = :mode")
    suspend fun find(lessonId: String, mode: Mode): LessonRound?

    /** Ignores a repeat, so a lesson keeps the date of its first round in each mode. */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIfNew(round: LessonRound): Long

    @Upsert
    suspend fun save(round: LessonRound)

    @Upsert
    suspend fun queue(pending: PendingUpload)

    /** Only a lesson's first round in a mode is uploaded, since later ones change nothing. */
    @Transaction
    suspend fun recordFirst(round: LessonRound) {
        if (insertIfNew(round) != -1L) queue(PendingUpload(ROUND, round.lessonId, round.mode, Random.nextLong()))
    }

    /** Keeps the earlier date when both sides have a round, as the first round is what counts. */
    @Transaction
    suspend fun mergeRemote(remote: List<LessonRound>) {
        for (round in remote) {
            val local = find(round.lessonId, round.mode)
            if (local == null || round.completedAt < local.completedAt) save(round)
        }
    }
}

@Dao
interface PendingUploadDao {
    @Query("SELECT * FROM pending_upload")
    suspend fun all(): List<PendingUpload>

    /** Leaves the entry if the row was written again after it was read for uploading. */
    @Query("DELETE FROM pending_upload WHERE kind = :kind AND rowKey = :rowKey AND mode = :mode AND queuedAt = :queuedAt")
    suspend fun clear(kind: String, rowKey: String, mode: Mode, queuedAt: Long)
}

@Database(entities = [ReviewCard::class, LessonRound::class, PendingUpload::class], version = 4, exportSchema = false)
abstract class ReviewDatabase : RoomDatabase() {
    abstract fun cards(): ReviewCardDao
    abstract fun lessonRounds(): LessonRoundDao
    abstract fun pendingUploads(): PendingUploadDao
}

/**
 * Moves cards from being keyed on a sentence's model answer to its permanent ID. The table is rebuilt
 * because SQLite can't rename a column before API 30. A card whose answer matches no current sentence
 * keeps its old key, and stays ignored as it was before.
 */
private val KEY_CARDS_BY_EXERCISE_ID = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE review_card_new (
                exerciseId TEXT NOT NULL,
                mode TEXT NOT NULL,
                repetitions INTEGER NOT NULL,
                intervalDays INTEGER NOT NULL,
                ease REAL NOT NULL,
                dueAt INTEGER NOT NULL,
                PRIMARY KEY(exerciseId, mode)
            )
            """,
        )
        db.execSQL(
            """
            INSERT INTO review_card_new (exerciseId, mode, repetitions, intervalDays, ease, dueAt)
            SELECT sentence, mode, repetitions, intervalDays, ease, dueAt FROM review_card
            """,
        )
        for (exercise in exercisesById.values) {
            db.execSQL(
                "UPDATE review_card_new SET exerciseId = ? WHERE exerciseId = ?",
                arrayOf(exercise.id, exercise.answer),
            )
        }
        db.execSQL("DROP TABLE review_card")
        db.execSQL("ALTER TABLE review_card_new RENAME TO review_card")
    }
}

private val ADD_LESSON_ROUNDS = object : Migration(2, 3) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE lesson_round (
                lessonId TEXT NOT NULL,
                mode TEXT NOT NULL,
                completedAt INTEGER NOT NULL,
                PRIMARY KEY(lessonId, mode)
            )
            """,
        )
    }
}

/** Adds the upload queue. The existing tables and their rows are left as they are. */
private val ADD_PENDING_UPLOADS = object : Migration(3, 4) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE pending_upload (
                kind TEXT NOT NULL,
                rowKey TEXT NOT NULL,
                mode TEXT NOT NULL,
                queuedAt INTEGER NOT NULL,
                PRIMARY KEY(kind, rowKey, mode)
            )
            """,
        )
    }
}

/**
 * One per process, because an open database must outlive activities recreated by rotation.
 *
 * Supabase holds the progress. Room is a cache of it, so the screens read and write locally, without
 * waiting on the network and without needing a connection. Every write is queued and uploaded as soon
 * as possible, and [sync] uploads anything still queued, then takes Supabase's rows.
 */
class ReviewStore private constructor(context: Context) {
    private val database = Room
        .databaseBuilder(context.applicationContext, ReviewDatabase::class.java, "reviews.db")
        .addMigrations(KEY_CARDS_BY_EXERCISE_ID, ADD_LESSON_ROUNDS, ADD_PENDING_UPLOADS)
        .build()
    private val dao = database.cards()
    private val roundDao = database.lessonRounds()
    private val pendingDao = database.pendingUploads()

    // Missing in a build without Supabase settings in local.properties, which then stays local.
    private val supabase = BuildConfig.SUPABASE_URL.takeIf { it.isNotBlank() }
        ?.let { SupabaseClient(it, BuildConfig.SUPABASE_PUBLISHABLE_KEY) }

    // One sync at a time, so two uploads can't race to clear the same queue entries.
    private val syncLock = Mutex()

    // Not tied to a screen, so leaving straight after answering can't cancel the save.
    private val writes = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val cards: Flow<List<ReviewCard>> = dao.observeAll()
    val lessonRounds: Flow<List<LessonRound>> = roundDao.observeAll()

    /** Does nothing for a mode that isn't reviewed. */
    fun recordAnswer(exerciseId: String, mode: Mode, passed: Boolean) {
        if (mode !in REVIEWED_MODES) return
        val now = Instant.now()
        val zone = ZoneId.systemDefault()
        writes.launch {
            dao.recordAnswer(exerciseId, mode, passed, now, zone)
            upload()
        }
    }

    fun recordRoundFinished(lessonId: String, mode: Mode) {
        val round = LessonRound(lessonId, mode, Instant.now().toEpochMilli())
        writes.launch {
            roundDao.recordFirst(round)
            upload()
        }
    }

    /**
     * Uploads what's queued, then takes Supabase's rows. Called whenever the app comes to the
     * foreground. Offline, it fails quietly and the queue waits for the next time.
     */
    fun sync() {
        writes.launch { runSync(pull = true) }
    }

    private suspend fun upload() = runSync(pull = false)

    private suspend fun runSync(pull: Boolean) {
        val remote = supabase ?: return
        syncLock.withLock {
            try {
                val pending = pendingDao.all()
                val cards = pending.filter { it.kind == CARD }.mapNotNull { dao.find(it.rowKey, it.mode) }
                val rounds = pending.filter { it.kind == ROUND }.mapNotNull { roundDao.find(it.rowKey, it.mode) }
                remote.upsertCards(cards)
                remote.insertRounds(rounds)
                for (entry in pending) pendingDao.clear(entry.kind, entry.rowKey, entry.mode, entry.queuedAt)

                if (pull) {
                    val stillPending = pendingDao.all().filter { it.kind == CARD }.map { it.rowKey to it.mode }.toSet()
                    dao.mergeRemote(remote.fetchCards(), stillPending)
                    roundDao.mergeRemote(remote.fetchRounds())
                }
            } catch (e: Exception) {
                if (e is kotlinx.coroutines.CancellationException) throw e
                Log.w("ReviewStore", "Sync with Supabase failed; will retry", e)
            }
        }
    }

    companion object {
        private var instance: ReviewStore? = null

        /** Call from the main thread. */
        fun get(context: Context): ReviewStore =
            instance ?: ReviewStore(context).also { instance = it }
    }
}
