package com.subjunctify

/**
 * The language a course teaches, which sets the voice, the keyboard and the wording of its screens.
 * Spanish must have a voice for Spain, because the app teaches Castilian. Catalan isn't tied to a
 * region, so any Catalan voice will do.
 */
enum class Language(
    val displayName: String,
    val localeTag: String,
    val voiceName: String,
    val voiceSetting: String,
    val requiresRegionalVoice: Boolean,
) {
    SPANISH("español", "es-ES", "español de España", "Español (España)", true),
    CATALAN("catalán", "ca-ES", "catalán", "Catalán", false),
}

class Course(
    val title: String,
    val level: String,
    val description: String,
    val language: Language,
    /** The language the exercises are written in, as its Spanish name, such as "español". */
    val promptLanguage: String,
    val lessons: List<Lesson>,
    /** Kept out of the opening screen, but its content stays in the app and in review lookups. */
    val hidden: Boolean = false,
    /** Verbs to drill on their own, pronoun and infinitive to conjugated form. */
    val conjugations: List<VerbConjugation> = emptyList(),
) {
    val exerciseIds: Set<String> = lessons.flatMap { it.exercises }.map { it.id }.toSet()
}

/** The choices on the opening screen, in the order they're shown. */
val courses: List<Course> = listOf(
    Course(
        title = "Spanish grammar",
        level = "B2",
        description = "Tenses, conditions, connectors and more",
        language = Language.SPANISH,
        promptLanguage = "inglés",
        lessons = spanishB2Lessons,
        hidden = true,
    ),
    Course(
        title = "The Spanish subjunctive",
        level = "B1–C1",
        description = "From the present subjunctive to giving opinions",
        language = Language.SPANISH,
        promptLanguage = "inglés",
        lessons = subjunctiveLessons,
        hidden = true,
    ),
    Course(
        title = "Catalán",
        level = "A1",
        description = "Primeros pasos, de los saludos a los verbos de cada día",
        language = Language.CATALAN,
        promptLanguage = "español",
        lessons = catalanA1Lessons,
    ),
    Course(
        title = "CPNL",
        level = "A1",
        description = "Las unidades del curso ARA. Català per començar, de presentarse a moverse por la ciudad",
        language = Language.CATALAN,
        promptLanguage = "español",
        lessons = cpnlA1Lessons,
    ),
    Course(
        title = "Verbos catalanes",
        level = "A1",
        description = "Los 40 verbos más frecuentes, en presente y en frases de cada día",
        language = Language.CATALAN,
        promptLanguage = "español",
        lessons = catalanVerbLessons,
        conjugations = catalanConjugations,
    ),
)
