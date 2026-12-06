package com.subjunctify

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.key
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.intl.LocaleList
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import kotlin.random.Random

private const val MIXED_ROUND_SIZE = 15
private const val CONJUGATION_ROUND_SIZE = 20

/** Stands for every verb in [conjugationVerb][App], rather than one verb's index. */
private const val ALL_VERBS = -1

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val preference = ThemePreference(this)
        setContent {
            var choice by remember { mutableStateOf(preference.load()) }
            val dark = choice ?: isSystemInDarkTheme()

            // By default the system bars follow the device, which would hide their icons whenever
            // the toggle disagrees with it.
            DisposableEffect(dark) {
                enableEdgeToEdge(
                    statusBarStyle = SystemBarStyle.auto(
                        AndroidColor.TRANSPARENT,
                        AndroidColor.TRANSPARENT,
                    ) { dark },
                    navigationBarStyle = SystemBarStyle.auto(
                        LIGHT_NAVIGATION_SCRIM,
                        DARK_NAVIGATION_SCRIM,
                    ) { dark },
                )
                onDispose {}
            }

            val theme = remember(dark) {
                ThemeState(dark) {
                    choice = !dark
                    preference.save(!dark)
                }
            }
            AppTheme(theme) { App() }
        }
    }

    /** Each return to the app picks up anything changed in Supabase and retries waiting uploads. */
    override fun onStart() {
        super.onStart()
        ReviewStore.get(this).sync()
    }
}

// The same scrims enableEdgeToEdge() uses by default. They only show on Android 9 and below.
private val LIGHT_NAVIGATION_SCRIM = AndroidColor.argb(0xE6, 0xFF, 0xFF, 0xFF)
private val DARK_NAVIGATION_SCRIM = AndroidColor.argb(0x80, 0x1B, 0x1B, 0x1B)

/**
 * Navigation is just these values: no course = the course list, a review queue = reviewing, no
 * lesson = the lesson list, no mode = the explanation. The queue is fixed when a review starts, so answers don't reshuffle it mid-session.
 */
@Composable
private fun App() {
    var courseIndex by rememberSaveable { mutableStateOf<Int?>(null) }
    var lessonIndex by rememberSaveable { mutableStateOf<Int?>(null) }
    var mode by rememberSaveable { mutableStateOf<Mode?>(null) }
    var reviewQueue by rememberSaveable { mutableStateOf<ArrayList<String>?>(null) }
    var completedOpen by rememberSaveable { mutableStateOf(false) }
    var conjugationsOpen by rememberSaveable { mutableStateOf(false) }
    var conjugationVerb by rememberSaveable { mutableStateOf<Int?>(null) }
    var guidesOpen by rememberSaveable { mutableStateOf(false) }
    var guideIndex by rememberSaveable { mutableStateOf<Int?>(null) }
    var guideLevel by rememberSaveable { mutableStateOf(GUIDE_LEVELS.first()) }
    var guideConcept by rememberSaveable { mutableIntStateOf(0) }

    val context = LocalContext.current
    val store = remember { ReviewStore.get(context) }
    val onAnswered = { exercise: Exercise, answeredIn: Mode, passed: Boolean ->
        store.recordAnswer(exercise.id, answeredIn, passed)
    }
    // Collected here so returning to the lesson list doesn't briefly show every lesson as unstarted.
    val lessonRounds by store.lessonRounds.collectAsState(initial = null)
    val lessonStartTimes = remember(lessonRounds) { lessonRounds.orEmpty().lessonStartTimes() }

    if (guidesOpen) {
        GrammarGuide(
            guideIndex = guideIndex,
            level = guideLevel,
            concept = guideConcept,
            mode = mode,
            onClose = { guidesOpen = false },
            onOpen = {
                guideIndex = it
                guideConcept = 0
            },
            onLevel = {
                guideLevel = it
                guideConcept = 0
            },
            onConcept = { guideConcept = it },
            onMode = { mode = it },
        )
        return
    }

    val course = courseIndex?.let { courses[it] }?.takeUnless { it.hidden }
    if (course == null) {
        CourseListScreen(
            onOpen = { courseIndex = it },
            onOpenGuides = {
                guidesOpen = true
                guideIndex = null
            },
        )
        return
    }

    val lesson = lessonIndex?.let { course.lessons[it] }
    val activeMode = mode
    val queue = reviewQueue
    when {
        queue != null && activeMode != null -> PracticeScreen(
            title = if (queue.all { it in conjugationIds }) "Repaso de conjugaciones" else "Repaso",
            exercises = remember(queue) { queue.mapNotNull(exercisesById::get) },
            language = course.language,
            mode = activeMode,
            onAnswered = onAnswered,
            canRetry = false,
            exitLabel = "Terminar",
            onExit = {
                reviewQueue = null
                mode = null
            },
        )
        conjugationsOpen -> {
            val verb = conjugationVerb
            if (activeMode == null || verb == null) {
                ConjugationsScreen(
                    course = course,
                    cards = store.cards,
                    onBack = { conjugationsOpen = false },
                    onPractise = {
                        conjugationVerb = it
                        mode = Mode.TRANSLATE
                    },
                    onReview = { exerciseIds ->
                        mode = Mode.TRANSLATE
                        reviewQueue = ArrayList(exerciseIds)
                    },
                )
            } else {
                val single = course.conjugations.getOrNull(verb)
                PracticeScreen(
                    title = single?.infinitive?.replaceFirstChar(Char::uppercase) ?: "Conjugaciones",
                    exercises = remember(verb) { single?.drills ?: course.conjugationDrills },
                    roundSize = if (single == null) CONJUGATION_ROUND_SIZE else Int.MAX_VALUE,
                    language = course.language,
                    mode = activeMode,
                    onAnswered = onAnswered,
                    canRetry = true,
                    exitLabel = "Volver a las conjugaciones",
                    onExit = {
                        mode = null
                        conjugationVerb = null
                    },
                )
            }
        }
        // Rotation reloads the rounds. Waiting for them means a round in progress keeps its place,
        // because its restored position would otherwise point into an empty list of sentences.
        completedOpen && lessonRounds == null -> Unit
        completedOpen -> {
            val completed = remember(course, lessonStartTimes) { course.completedLessons(lessonStartTimes) }
            if (activeMode == null) {
                CompletedLessonsScreen(
                    lessons = completed,
                    course = course,
                    onBack = { completedOpen = false },
                    onPractise = { mode = it },
                )
            } else {
                PracticeScreen(
                    title = "Lecciones completadas",
                    exercises = remember(completed) { completed.flatMap { it.exercises } },
                    roundSize = MIXED_ROUND_SIZE,
                    language = course.language,
                    mode = activeMode,
                    onAnswered = onAnswered,
                    canRetry = true,
                    exitLabel = "Volver a las frases",
                    onExit = { mode = null },
                )
            }
        }
        lesson == null -> LessonListScreen(
            course = course,
            cards = store.cards,
            lessonStartTimes = lessonStartTimes,
            onOpenCompleted = { completedOpen = true },
            onOpenConjugations = { conjugationsOpen = true },
            onBack = { courseIndex = null },
            onOpen = { lessonIndex = it },
            onReview = { reviewMode, exerciseIds ->
                mode = reviewMode
                reviewQueue = ArrayList(exerciseIds)
            },
        )
        activeMode == null -> LessonScreen(
            lesson = lesson,
            course = course,
            onBack = { lessonIndex = null },
            onPractise = { mode = it },
        )
        else -> PracticeScreen(
            title = lesson.title,
            exercises = lesson.exercises,
            language = course.language,
            mode = activeMode,
            onAnswered = onAnswered,
            onRoundFinished = { store.recordRoundFinished(lesson.id, activeMode) },
            canRetry = true,
            exitLabel = "Volver a la lección",
            onExit = { mode = null },
        )
    }
}

/**
 * The Grammar Guide: no guide = the list of guides, no mode = the guide itself, with its practice
 * buttons. Its rounds are kept out of spaced repetition and the lessons' progress.
 */
@Composable
private fun GrammarGuide(
    guideIndex: Int?,
    level: String,
    concept: Int,
    mode: Mode?,
    onClose: () -> Unit,
    onOpen: (Int?) -> Unit,
    onLevel: (String) -> Unit,
    onConcept: (Int) -> Unit,
    onMode: (Mode?) -> Unit,
) {
    val guide = guideIndex?.let { guides.getOrNull(it) }
    val sets = guide?.practice?.get(level).orEmpty()
    val set = sets.getOrNull(concept) ?: sets.firstOrNull()
    when {
        guide == null -> GuideListScreen(onBack = onClose, onOpen = onOpen)
        mode == null -> GuideScreen(
            guide = guide,
            level = level,
            concept = concept,
            onLevel = onLevel,
            onConcept = onConcept,
            onBack = { onOpen(null) },
            onPractise = onMode,
        )
        else -> PracticeScreen(
            title = "$level · ${set?.concept.orEmpty()}",
            exercises = set?.exercises.orEmpty(),
            language = Language.CATALAN,
            mode = mode,
            onAnswered = { _, _, _ -> },
            canRetry = true,
            exitLabel = "Volver a la guía",
            onExit = { onMode(null) },
        )
    }
}

/** The current time, kept fresh enough that cards fall due while the screen is open. */
@Composable
private fun currentTime(): Instant {
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val time by produceState(Instant.now(), lifecycle) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            while (true) {
                value = Instant.now()
                delay(60_000)
            }
        }
    }
    return time
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AppScaffold(
    title: String,
    onBack: (() -> Unit)? = null,
    bottomBar: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit,
) {
    if (onBack != null) BackHandler(onBack = onBack)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (onBack != null) TextButton(onClick = onBack) { Text("← Atrás") }
                },
                actions = { ThemeToggle() },
            )
        },
        bottomBar = bottomBar,
        content = content,
    )
}

@Composable
private fun ThemeToggle() {
    val theme = LocalThemeState.current
    IconButton(onClick = theme.toggle) {
        Icon(
            painter = painterResource(if (theme.isDark) R.drawable.ic_light_mode else R.drawable.ic_dark_mode),
            contentDescription = if (theme.isDark) "Cambiar al modo claro" else "Cambiar al modo oscuro",
        )
    }
}

@Composable
private fun CourseListScreen(onOpen: (Int) -> Unit, onOpenGuides: () -> Unit) {
    AppScaffold(title = "CatLang") { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("¿Qué quieres practicar?", style = MaterialTheme.typography.bodyLarge)
            courses.forEachIndexed { index, course ->
                if (course.hidden) return@forEachIndexed
                Card(Modifier.fillMaxWidth().clickable { onOpen(index) }) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = course.title,
                                style = MaterialTheme.typography.titleLarge,
                                modifier = Modifier.weight(1f),
                            )
                            Text(
                                text = course.level,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(start = 12.dp),
                            )
                        }
                        Text(course.description, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            text = "${course.lessons.size} temas",
                            style = MaterialTheme.typography.labelMedium,
                        )
                    }
                }
            }
            GrammarGuideCard(onClick = onOpenGuides)
        }
    }
}

@Composable
private fun LessonListScreen(
    course: Course,
    cards: Flow<List<ReviewCard>>,
    lessonStartTimes: Map<String, Instant>,
    onOpenCompleted: () -> Unit,
    onOpenConjugations: () -> Unit,
    onBack: () -> Unit,
    onOpen: (Int) -> Unit,
    onReview: (Mode, List<String>) -> Unit,
) {
    val loadedCards by cards.collectAsState(initial = null)
    AppScaffold(title = "${course.title} ${course.level}", onBack = onBack) { padding ->
        // Outside the list, so the panel growing when reviews fall due can't scroll the lessons.
        Column(Modifier.fillMaxSize().padding(top = padding.calculateTopPadding() + 8.dp)) {
            CompletedLessonsCard(
                completedCount = course.completedLessons(lessonStartTimes).size,
                onClick = onOpenCompleted,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 8.dp),
            )
            if (course.conjugations.isNotEmpty()) {
                ConjugationsCard(
                    verbCount = course.conjugations.size,
                    dueCount = loadedCards?.conjugationsIn(course)?.due(Mode.TRANSLATE, currentTime())?.size ?: 0,
                    onClick = onOpenConjugations,
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 8.dp),
                )
            }
            loadedCards?.let {
                ReviewPanel(
                    course = course,
                    cards = it.inCourse(course),
                    onReview = onReview,
                    modifier = Modifier.padding(horizontal = 16.dp),
                )
            }
            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 8.dp,
                    bottom = padding.calculateBottomPadding() + 16.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                itemsIndexed(course.lessons) { index, lesson ->
                    val startedAt = lessonStartTimes[lesson.id]
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onOpen(index) },
                        colors = if (startedAt == null) {
                            CardDefaults.cardColors()
                        } else {
                            CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                            )
                        },
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(lesson.title, style = MaterialTheme.typography.titleMedium)
                                if (startedAt != null) {
                                    Text(
                                        text = "Empezada el ${formatDate(startedAt)}",
                                        style = MaterialTheme.typography.labelMedium,
                                        modifier = Modifier.padding(top = 4.dp),
                                    )
                                }
                            }
                            // Some category names are long, so they wrap beside the title.
                            Column(
                                modifier = Modifier
                                    .padding(start = 12.dp)
                                    .then(if (lesson.category != null) Modifier.weight(0.6f) else Modifier),
                                horizontalAlignment = Alignment.End,
                            ) {
                                lesson.category?.let {
                                    Text(
                                        text = it,
                                        style = MaterialTheme.typography.labelMedium,
                                        textAlign = TextAlign.End,
                                    )
                                }
                                Text(
                                    text = lesson.level,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (startedAt == null) MaterialTheme.colorScheme.primary else LocalContentColor.current,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CompletedLessonsCard(completedCount: Int, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        ),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text("Lecciones completadas", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = when (completedCount) {
                        0 -> "Ninguna todavía"
                        1 -> "Práctica variada de 1 lección"
                        else -> "Práctica variada de $completedCount lecciones"
                    },
                    style = MaterialTheme.typography.bodySmall,
                )
            }
            Text("→", style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun CompletedLessonsScreen(
    lessons: List<Lesson>,
    course: Course,
    onBack: () -> Unit,
    onPractise: (Mode) -> Unit,
) {
    AppScaffold(
        title = "Lecciones completadas",
        onBack = onBack,
        bottomBar = {
            if (lessons.isNotEmpty()) {
                Column(
                    modifier = Modifier.navigationBarsPadding().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = "Practica $MIXED_ROUND_SIZE frases al azar",
                        style = MaterialTheme.typography.labelLarge,
                    )
                    PractiseButtons(course, onPractise)
                }
            }
        },
    ) { padding ->
        if (lessons.isEmpty()) {
            Text(
                text = "Termina una ronda de traducción y otra de escucha de una lección " +
                    "y sus frases aparecerán aquí.",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(padding).padding(16.dp),
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                for (lesson in lessons) {
                    item(key = lesson.id) {
                        Text(
                            text = lesson.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(top = 8.dp),
                        )
                    }
                    items(lesson.exercises, key = { it.id }) { exercise ->
                        Column {
                            Text(exercise.answer, fontWeight = FontWeight.Bold)
                            Text(exercise.prompt, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ConjugationsCard(verbCount: Int, dueCount: Int, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        ),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text("Conjugaciones", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = when (dueCount) {
                        0 -> "Pronombre e infinitivo de $verbCount verbos, a la forma del presente"
                        1 -> "1 forma por repasar"
                        else -> "$dueCount formas por repasar"
                    },
                    style = MaterialTheme.typography.bodySmall,
                )
            }
            Text("→", style = MaterialTheme.typography.titleMedium)
        }
    }
}

/**
 * Drills the present tense on its own: a pronoun and an infinitive, answered with the form. [onPractise]
 * takes a verb's index in the course, or [ALL_VERBS] for a mixed round.
 */
@Composable
private fun ConjugationsScreen(
    course: Course,
    cards: Flow<List<ReviewCard>>,
    onBack: () -> Unit,
    onPractise: (Int) -> Unit,
    onReview: (List<String>) -> Unit,
) {
    val loadedCards by cards.collectAsState(initial = null)
    val now = currentTime()
    val drillCards = loadedCards?.conjugationsIn(course)
    AppScaffold(title = "Conjugaciones", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = padding.calculateTopPadding() + 8.dp,
                bottom = padding.calculateBottomPadding() + 16.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item(key = "review") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    ),
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Repaso", style = MaterialTheme.typography.titleMedium)
                        val due = drillCards?.due(Mode.TRANSLATE, now)?.size ?: 0
                        when {
                            drillCards == null -> Unit
                            due > 0 -> {
                                Text(if (due == 1) "1 forma pendiente" else "$due formas pendientes")
                                Button(
                                    onClick = { onReview(drillCards.nextSession(Mode.TRANSLATE, now)) },
                                    modifier = Modifier.fillMaxWidth(),
                                ) { Text("Repasar conjugaciones ($due)") }
                            }
                            drillCards.isNotEmpty() -> Text(
                                "Todo al día. Próximo repaso: ${drillCards.nextReview(now, ZoneId.systemDefault())}.",
                            )
                            else -> Text("Practica un verbo y sus formas volverán aquí para que las repases.")
                        }
                    }
                }
            }
            item(key = "mixed") {
                OutlinedButton(onClick = { onPractise(ALL_VERBS) }, Modifier.fillMaxWidth()) {
                    Text("Practica $CONJUGATION_ROUND_SIZE formas al azar")
                }
            }
            item(key = "verbs-heading") {
                Text(
                    text = "O elige un verbo",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(top = 8.dp),
                )
            }
            itemsIndexed(course.conjugations) { index, verb ->
                Card(Modifier.fillMaxWidth().clickable { onPractise(index) }) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(verb.infinitive, style = MaterialTheme.typography.titleMedium)
                            Text(verb.meaning, style = MaterialTheme.typography.bodySmall)
                        }
                        Text(
                            text = verb.category,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
            }
        }
    }
}

/** A date in the device's own format, such as "6 Nov 2026". */
private fun formatDate(time: Instant): String =
    time.atZone(ZoneId.systemDefault()).toLocalDate()
        .format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM))

@Composable
private fun ReviewPanel(
    course: Course,
    cards: List<ReviewCard>,
    onReview: (Mode, List<String>) -> Unit,
    modifier: Modifier = Modifier,
) {
    val now = currentTime()
    val translateDue = cards.due(Mode.TRANSLATE, now).size
    val listenDue = cards.due(Mode.LISTEN, now).size
    val totalDue = translateDue + listenDue

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        ),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Repaso", style = MaterialTheme.typography.titleMedium)
            when {
                totalDue > 0 -> {
                    Text(if (totalDue == 1) "1 repaso pendiente" else "$totalDue repasos pendientes")
                    if (translateDue > 0) {
                        Button(
                            onClick = { onReview(Mode.TRANSLATE, cards.nextSession(Mode.TRANSLATE, now)) },
                            modifier = Modifier.fillMaxWidth(),
                        ) { Text("Escribir en ${course.language.displayName} ($translateDue)") }
                    }
                    if (listenDue > 0) {
                        OutlinedButton(
                            onClick = { onReview(Mode.LISTEN, cards.nextSession(Mode.LISTEN, now)) },
                            modifier = Modifier.fillMaxWidth(),
                        ) { Text("Transcribir en ${course.language.displayName} ($listenDue)") }
                    }
                }
                cards.isNotEmpty() -> Text(
                    "Todo al día. Próximo repaso: ${cards.nextReview(now, ZoneId.systemDefault())}.",
                )
                else -> Text("Practica una lección y sus frases volverán aquí para que las repases.")
            }
        }
    }
}

@Composable
private fun LessonScreen(
    lesson: Lesson,
    course: Course,
    onBack: () -> Unit,
    onPractise: (Mode) -> Unit,
) {
    AppScaffold(
        title = lesson.level,
        onBack = onBack,
        bottomBar = {
            Column(
                modifier = Modifier.navigationBarsPadding().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = "Practica ${lesson.exercises.size} frases",
                    style = MaterialTheme.typography.labelLarge,
                )
                PractiseButtons(course, onPractise)
            }
        },
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
            Text(lesson.title, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Explanation(lesson.explanation)
        }
    }
}

@Composable
private fun PractiseButtons(course: Course, onPractise: (Mode) -> Unit) =
    PractiseButtons(course.language, course.promptLanguage, onPractise)

/**
 * One button per mode. Speaking is left out on devices that can't recognise speech. [promptLanguage]
 * is the language the sentences are written in, as its Spanish name.
 */
@Composable
internal fun PractiseButtons(courseLanguage: Language, promptLanguage: String, onPractise: (Mode) -> Unit) {
    val language = courseLanguage.displayName
    val prompt = promptLanguage
    val context = LocalContext.current
    val canSpeak = remember { canRecognizeSpeech(context) }
    Button(onClick = { onPractise(Mode.TRANSLATE) }, Modifier.fillMaxWidth()) {
        Text("Lee en $prompt, escribe en $language")
    }
    OutlinedButton(onClick = { onPractise(Mode.LISTEN) }, Modifier.fillMaxWidth()) {
        Text("Escucha en $language y transcríbelo")
    }
    if (canSpeak) {
        OutlinedButton(onClick = { onPractise(Mode.SPEAK) }, Modifier.fillMaxWidth()) {
            Text("Lee en $prompt, dilo en $language")
        }
    }
}

/** Renders lesson notes: `## ` is a heading, `| ` is a table row, `- ` a bullet, `**x**` is bold. */
@Composable
private fun Explanation(text: String) {
    for (line in text.lines()) {
        when {
            line.isBlank() -> Spacer(Modifier.height(8.dp))
            line.startsWith("## ") -> Text(
                text = line.removePrefix("## "),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
            )
            line.startsWith("| ") -> Text(
                text = line.removePrefix("| "),
                style = MaterialTheme.typography.bodySmall,
                fontFamily = FontFamily.Monospace,
            )
            line.startsWith("- ") -> Text(
                text = withBold("•  " + line.removePrefix("- ")),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(start = 8.dp, bottom = 2.dp),
            )
            else -> Text(withBold(line), style = MaterialTheme.typography.bodyMedium)
        }
    }
}

private fun withBold(text: String): AnnotatedString = buildAnnotatedString {
    text.split("**").forEachIndexed { index, part ->
        if (index % 2 == 1) withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(part) }
        else append(part)
    }
}

@Composable
private fun PracticeScreen(
    title: String,
    exercises: List<Exercise>,
    roundSize: Int = Int.MAX_VALUE,
    language: Language,
    mode: Mode,
    onAnswered: (Exercise, Mode, Boolean) -> Unit,
    onRoundFinished: () -> Unit = {},
    canRetry: Boolean,
    exitLabel: String,
    onExit: () -> Unit,
) {
    var index by rememberSaveable { mutableIntStateOf(0) }
    var score by rememberSaveable { mutableIntStateOf(0) }
    var answer by rememberSaveable { mutableStateOf("") }
    var verdict by rememberSaveable { mutableStateOf<Verdict?>(null) }
    // The recogniser's guesses at the last spoken attempt, best first, waiting to be submitted.
    var spoken by rememberSaveable { mutableStateOf<List<String>>(emptyList()) }

    // Saved as a seed so that rotating the screen keeps the order, and with it the place in the round.
    var shuffleSeed by rememberSaveable { mutableLongStateOf(Random.nextLong()) }
    val shuffled = remember(exercises, shuffleSeed) { exercises.shuffled(Random(shuffleSeed)).take(roundSize) }

    val total = shuffled.size
    val conjugating = remember(shuffled) { shuffled.all { it.id in conjugationIds } }
    if (index == total) {
        ResultScreen(
            title = title,
            score = score,
            total = total,
            unit = if (conjugating) "formas correctas" else "frases correctas",
            onRetry = if (canRetry) {
                {
                    index = 0
                    score = 0
                    shuffleSeed = Random.nextLong()
                }
            } else {
                null
            },
            exitLabel = exitLabel,
            onExit = onExit,
        )
        return
    }

    val exercise = shuffled[index]
    val focusManager = LocalFocusManager.current
    val focus = remember { FocusRequester() }

    // Created with the round rather than the feedback, so the voice is ready by the first answer.
    val context = LocalContext.current
    val speaker = if (mode == Mode.SPEAK) remember { Speaker(context, language) } else null
    if (speaker != null) {
        DisposableEffect(speaker) {
            onDispose { speaker.shutdown() }
        }
    }
    val grade = { result: Verdict ->
        verdict = result
        if (result == Verdict.CORRECT) score++
        onAnswered(exercise, mode, result == Verdict.CORRECT)
        if (index + 1 == total) onRoundFinished()
    }
    val submit = {
        if (answer.isNotBlank() && verdict == null) {
            grade(exercise.check(answer, mode))
            focusManager.clearFocus()
        }
    }
    // Shows the guess that passed, or otherwise the recogniser's best one.
    val submitSpoken = {
        if (spoken.isNotEmpty() && verdict == null) {
            val result = exercise.checkSpoken(spoken)
            answer = spoken.firstOrNull { exercise.checkSpoken(listOf(it)) == Verdict.CORRECT } ?: spoken.first()
            grade(result)
        }
    }

    // Keyboard opens for each new question, unless the current one has already been answered.
    // Speaking has no text field to focus.
    LaunchedEffect(index) {
        if (verdict == null && mode != Mode.SPEAK) focus.requestFocus()
    }

    AppScaffold(title = title, onBack = onExit) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .consumeWindowInsets(padding)
                .padding(padding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = listOfNotNull(
                    "${if (conjugating) "Forma" else "Frase"} ${index + 1} de $total",
                    exercise.concept,
                ).joinToString(" · "),
                style = MaterialTheme.typography.labelLarge,
            )
            LinearProgressIndicator(
                progress = { index.toFloat() / total },
                modifier = Modifier.fillMaxWidth(),
            )

            when (mode) {
                Mode.TRANSLATE ->
                    if (exercise.id in conjugationIds) ConjugatePrompt(exercise) else TranslatePrompt(exercise, language)
                Mode.LISTEN -> ListenPrompt(exercise, language, autoPlay = verdict == null)
                // A fresh listener for each sentence, so a problem with the last one doesn't linger.
                Mode.SPEAK -> key(exercise.id) {
                    SpeakPrompt(
                        exercise,
                        language,
                        answered = verdict != null,
                        heard = spoken.firstOrNull(),
                        onListen = { spoken = emptyList() },
                        onHeard = { spoken = it },
                    )
                }
            }

            if (mode != Mode.SPEAK) OutlinedTextField(
                value = answer,
                // The field wraps long sentences, so Enter would otherwise add a new line.
                onValueChange = { if ('\n' in it) submit() else answer = it },
                label = { Text("Tu respuesta en ${language.displayName}") },
                readOnly = verdict != null,
                minLines = 2,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    autoCorrectEnabled = false,
                    imeAction = ImeAction.Done,
                    hintLocales = LocaleList(language.localeTag),
                ),
                keyboardActions = KeyboardActions(onDone = { submit() }),
                modifier = Modifier.fillMaxWidth().focusRequester(focus),
            )

            val result = verdict
            if (result == null) {
                if (mode == Mode.SPEAK) {
                    if (spoken.isNotEmpty()) Button(onClick = submitSpoken, Modifier.fillMaxWidth()) { Text("Comprobar") }
                } else {
                    Button(
                        onClick = submit,
                        enabled = answer.isNotBlank(),
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Comprobar") }
                }
            } else {
                Feedback(result, exercise, heard = answer.takeIf { mode == Mode.SPEAK }, speaker = speaker)
                Button(
                    onClick = {
                        index++
                        answer = ""
                        spoken = emptyList()
                        verdict = null
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        when {
                            index + 1 == total -> "Ver resultados"
                            conjugating -> "Siguiente forma"
                            else -> "Siguiente frase"
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun TranslatePrompt(exercise: Exercise, language: Language) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text("Traduce al ${language.displayName}", style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.height(4.dp))
            Text(exercise.prompt, style = MaterialTheme.typography.titleLarge)
        }
    }
}

/** The prompt is "pronoun (infinitive)", as the drills build it. */
@Composable
private fun ConjugatePrompt(exercise: Exercise) {
    val pronoun = exercise.prompt.substringBefore(" (")
    val infinitive = exercise.prompt.substringAfter(" (").removeSuffix(")")
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text("Conjuga en presente", style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.height(4.dp))
            Text(
                text = buildAnnotatedString {
                    append(pronoun)
                    append("  ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)) {
                        append(infinitive)
                    }
                },
                style = MaterialTheme.typography.headlineMedium,
            )
        }
    }
}

@Composable
private fun ListenPrompt(exercise: Exercise, language: Language, autoPlay: Boolean) {
    val context = LocalContext.current
    val speaker = remember { Speaker(context, language) }
    DisposableEffect(speaker) {
        onDispose { speaker.shutdown() }
    }
    LaunchedEffect(exercise, speaker.status) {
        if (autoPlay && speaker.status == VoiceStatus.READY) speaker.speak(exercise.answer)
    }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Escribe lo que oyes", style = MaterialTheme.typography.labelMedium)
            if (speaker.status == VoiceStatus.UNAVAILABLE) {
                Text(
                    "No hay ninguna voz en ${language.voiceName}. Instala «${language.voiceSetting}» en los ajustes " +
                        "de síntesis de voz del dispositivo y vuelve a abrir este ejercicio.",
                    color = MaterialTheme.colorScheme.error,
                )
            } else {
                val ready = speaker.status == VoiceStatus.READY
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { speaker.speak(exercise.answer) },
                        enabled = ready,
                        modifier = Modifier.weight(1f),
                    ) { Text("▶ Reproducir") }
                    OutlinedButton(
                        onClick = { speaker.speak(exercise.answer, slowly = true) },
                        enabled = ready,
                        modifier = Modifier.weight(1f),
                    ) { Text("▶ Despacio") }
                }
            }
        }
    }
}

/**
 * [heard] is the best guess at the last attempt, shown so it can be checked before submitting, or
 * recorded again. [onListen] is called as each new attempt starts, and [onHeard] once it's heard.
 */
@Composable
private fun SpeakPrompt(
    exercise: Exercise,
    language: Language,
    answered: Boolean,
    heard: String?,
    onListen: () -> Unit,
    onHeard: (List<String>) -> Unit,
) {
    val context = LocalContext.current
    val available = remember { canRecognizeSpeech(context) }
    val currentOnHeard by rememberUpdatedState(onHeard)
    val listener = remember { Listener(context, language) { currentOnHeard(it) } }
    DisposableEffect(listener) {
        onDispose { listener.shutdown() }
    }

    var permissionDenied by remember { mutableStateOf(false) }
    val requestPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        permissionDenied = !granted
        if (granted) {
            onListen()
            listener.start()
        }
    }
    val startListening = {
        if (context.checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
            onListen()
            listener.start()
        } else {
            requestPermission.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Dilo en ${language.displayName}", style = MaterialTheme.typography.labelMedium)
            Text(exercise.prompt, style = MaterialTheme.typography.titleLarge)
            when {
                answered -> Unit
                !available -> Text(
                    "Este dispositivo no tiene servicio de reconocimiento de voz, así que no se pueden corregir los ejercicios orales.",
                    color = MaterialTheme.colorScheme.error,
                )
                listener.isListening -> {
                    Text(
                        text = listener.partial.ifEmpty { "Escuchando…" },
                        style = MaterialTheme.typography.bodyLarge,
                    )
                    OutlinedButton(onClick = listener::stop, Modifier.fillMaxWidth()) { Text("■ He terminado") }
                }
                else -> {
                    val problem = if (permissionDenied) {
                        "CatLang necesita acceso al micrófono para oírte. Permítelo cuando te lo pida o en los ajustes de la aplicación."
                    } else {
                        listener.problem
                    }
                    problem?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                    if (heard != null) {
                        Text("Se ha oído: «$heard»", style = MaterialTheme.typography.bodyLarge)
                        OutlinedButton(onClick = startListening, Modifier.fillMaxWidth()) { Text("🎤 Volver a grabar") }
                    } else {
                        Button(onClick = startListening, Modifier.fillMaxWidth()) { Text("🎤 Hablar") }
                    }
                }
            }
        }
    }
}

/**
 * [heard] is what the recogniser made of a spoken answer, shown so a miss can be understood. With a
 * [speaker], the model answer can be played to compare with how it was said.
 */
@Composable
private fun Feedback(verdict: Verdict, exercise: Exercise, heard: String? = null, speaker: Speaker? = null) {
    val isCorrect = verdict == Verdict.CORRECT
    val colors = MaterialTheme.colorScheme
    val container = if (isCorrect) colors.tertiaryContainer else colors.errorContainer
    val content = if (isCorrect) colors.onTertiaryContainer else colors.onErrorContainer
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = container, contentColor = content),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = if (isCorrect) "✓ Correcto" else "✗ Incorrecto",
                style = MaterialTheme.typography.titleMedium,
            )
            if (verdict == Verdict.ACCENTS_ONLY) {
                Text("Revisa los acentos: es lo único que no coincide.")
            }
            if (heard != null) Text("Se ha oído: «$heard»")
            Text(exercise.answer, fontWeight = FontWeight.Bold)
            Text(exercise.prompt)
            // Hidden without a voice: the Hearing exercise already explains how to install one.
            if (speaker != null && speaker.status != VoiceStatus.UNAVAILABLE) {
                OutlinedButton(
                    onClick = { speaker.speak(exercise.answer) },
                    enabled = speaker.status == VoiceStatus.READY,
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = content),
                    modifier = Modifier.fillMaxWidth(),
                ) { Text("▶ Escúchalo") }
            }
        }
    }
}

@Composable
private fun ResultScreen(
    title: String,
    score: Int,
    total: Int,
    unit: String,
    onRetry: (() -> Unit)?,
    exitLabel: String,
    onExit: () -> Unit,
) {
    AppScaffold(title = title, onBack = onExit) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        ) {
            Text("$score / $total", style = MaterialTheme.typography.displayMedium)
            Text(unit, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(12.dp))
            if (onRetry != null) {
                Button(onClick = onRetry, Modifier.fillMaxWidth()) { Text("Practicar otra vez") }
                OutlinedButton(onClick = onExit, Modifier.fillMaxWidth()) { Text(exitLabel) }
            } else {
                Button(onClick = onExit, Modifier.fillMaxWidth()) { Text(exitLabel) }
            }
        }
    }
}
