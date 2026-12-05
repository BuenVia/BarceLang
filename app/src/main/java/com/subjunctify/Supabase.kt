package com.subjunctify

import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.time.Instant
import java.time.OffsetDateTime

/**
 * The app's Supabase tables, through PostgREST. The tables mirror Room's, with snake_case columns and
 * `timestamptz` where Room stores epoch milliseconds. Only the publishable key is used: row level
 * security decides what it may do.
 */
class SupabaseClient(baseUrl: String, private val key: String) {
    private val restUrl = baseUrl.trimEnd('/') + "/rest/v1/"

    fun fetchCards(): List<ReviewCard> =
        fetchAll("review_card", "exercise_id,mode").map(::cardFromJson)

    fun fetchRounds(): List<LessonRound> =
        fetchAll("lesson_round", "lesson_id,mode").map(::roundFromJson)

    /** Later answers replace earlier ones, so a card's newest schedule wins. */
    fun upsertCards(cards: List<ReviewCard>) {
        if (cards.isEmpty()) return
        val body = JSONArray(cards.map(::cardToJson)).toString()
        send("POST", "review_card?on_conflict=exercise_id,mode", body, "resolution=merge-duplicates,return=minimal")
    }

    /** A lesson keeps the date of its first round in each mode, so a repeat is ignored. */
    fun insertRounds(rounds: List<LessonRound>) {
        if (rounds.isEmpty()) return
        val body = JSONArray(rounds.map(::roundToJson)).toString()
        send("POST", "lesson_round?on_conflict=lesson_id,mode", body, "resolution=ignore-duplicates,return=minimal")
    }

    /**
     * Every row, a page at a time. The server caps how many rows one request returns, so pages
     * continue until an empty one rather than until a short one.
     */
    private fun fetchAll(table: String, order: String): List<JSONObject> {
        val rows = mutableListOf<JSONObject>()
        while (true) {
            val page = JSONArray(send("GET", "$table?select=*&order=$order&limit=$PAGE_SIZE&offset=${rows.size}"))
            if (page.length() == 0) return rows
            for (i in 0 until page.length()) rows += page.getJSONObject(i)
        }
    }

    private fun send(method: String, path: String, body: String? = null, prefer: String? = null): String {
        val connection = URL(restUrl + path).openConnection() as HttpURLConnection
        try {
            connection.requestMethod = method
            connection.connectTimeout = TIMEOUT_MS
            connection.readTimeout = TIMEOUT_MS
            connection.setRequestProperty("apikey", key)
            connection.setRequestProperty("Accept", "application/json")
            if (prefer != null) connection.setRequestProperty("Prefer", prefer)
            if (body != null) {
                connection.doOutput = true
                connection.setRequestProperty("Content-Type", "application/json")
                connection.outputStream.use { it.write(body.toByteArray()) }
            }
            val code = connection.responseCode
            if (code !in 200..299) {
                val error = connection.errorStream?.bufferedReader()?.use { it.readText() }.orEmpty()
                throw IOException("Supabase $method $path failed with $code: $error")
            }
            return connection.inputStream.bufferedReader().use { it.readText() }
        } finally {
            connection.disconnect()
        }
    }

    private companion object {
        const val PAGE_SIZE = 1000
        const val TIMEOUT_MS = 15_000
    }
}

internal fun cardToJson(card: ReviewCard): JSONObject = JSONObject()
    .put("exercise_id", card.exerciseId)
    .put("mode", card.mode.name)
    .put("repetitions", card.repetitions)
    .put("interval_days", card.intervalDays)
    .put("ease", card.ease)
    .put("due_at", timestampOf(card.dueAt))

internal fun cardFromJson(json: JSONObject): ReviewCard = ReviewCard(
    exerciseId = json.getString("exercise_id"),
    mode = Mode.valueOf(json.getString("mode")),
    repetitions = json.getInt("repetitions"),
    intervalDays = json.getInt("interval_days"),
    ease = json.getDouble("ease"),
    dueAt = millisOf(json.getString("due_at")),
)

internal fun roundToJson(round: LessonRound): JSONObject = JSONObject()
    .put("lesson_id", round.lessonId)
    .put("mode", round.mode.name)
    .put("completed_at", timestampOf(round.completedAt))

internal fun roundFromJson(json: JSONObject): LessonRound = LessonRound(
    lessonId = json.getString("lesson_id"),
    mode = Mode.valueOf(json.getString("mode")),
    completedAt = millisOf(json.getString("completed_at")),
)

/** In UTC with milliseconds, which `timestamptz` keeps exactly. */
internal fun timestampOf(millis: Long): String = Instant.ofEpochMilli(millis).toString()

/** PostgREST writes offsets as "+00:00", which Instant.parse doesn't accept before Java 12. */
internal fun millisOf(timestamp: String): Long = OffsetDateTime.parse(timestamp).toInstant().toEpochMilli()

/**
 * Whether [remote] is [this] card as read back from Supabase. The database stores ease exactly,
 * but PostgREST rounds it to 15 digits on the way out, so 2.0999999999999996 comes back as 2.1.
 * Keeping the local value then means that reading the cards never changes them.
 */
internal fun ReviewCard.matchesRemote(remote: ReviewCard): Boolean =
    copy(ease = remote.ease) == remote && kotlin.math.abs(ease - remote.ease) < 1e-9
