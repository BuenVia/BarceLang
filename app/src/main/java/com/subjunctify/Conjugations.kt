package com.subjunctify

// Conjugation drills for the Catalan verbs course: a pronoun and an infinitive, such as
// "nosaltres (ser)", answered with the present-tense form. They're the tables from the lessons in
// CatalanVerbLessons, so keep the two in step. Each form is an Exercise, so drills are checked and
// scheduled for review like sentences, but their cards are reviewed apart from the sentences'.

/** The persons in the order of the lessons' tables. The pronoun may be typed or left out. */
private val persons: List<Pair<String, String>> = listOf(
    "jo" to "{jo |}",
    "tu" to "{tu |}",
    "ell / ella" to "{ell |ella |}",
    "nosaltres" to "{nosaltres |}",
    "vosaltres" to "{vosaltres |}",
    "ells / elles" to "{ells |elles |}",
)

/**
 * One verb's present tense. [forms] are in the order of [persons], using the `{a|b}` syntax of
 * [Exercise] for accepted variants such as the pre-2017 spelling. [key] goes into the drills' IDs,
 * so like every exercise ID it must never change.
 */
class VerbConjugation(
    private val key: String,
    val infinitive: String,
    val meaning: String,
    val category: String,
    forms: List<String>,
) {
    init {
        require(forms.size == persons.size) { "$infinitive needs ${persons.size} forms" }
    }

    val drills: List<Exercise> = forms.mapIndexed { index, form ->
        val (pronoun, typedPronoun) = persons[index]
        Exercise(id = "ca-conj-$key-${index + 1}", prompt = "$pronoun ($infinitive)", pattern = typedPronoun + form)
    }
}

private const val IRREGULAR = "Irregular"
private const val REGULAR_AR = "Regular en -ar"
private const val REGULAR_IR = "Regular en -ir"
private const val INCHOATIVE_IR = "Incoativo en -ir"
private const val REFLEXIVE = "Pronominal"

val catalanConjugations: List<VerbConjugation> = listOf(
    VerbConjugation("ser", "ser", "ser", IRREGULAR, listOf("{soc|sóc}", "ets", "és", "som", "sou", "són")),
    VerbConjugation("haver", "haver", "haber", IRREGULAR, listOf("he", "has", "ha", "hem", "heu", "han")),
    VerbConjugation("estar", "estar", "estar", IRREGULAR, listOf("estic", "estàs", "està", "estem", "esteu", "estan")),
    VerbConjugation("tenir", "tenir", "tener", IRREGULAR, listOf("tinc", "tens", "té", "tenim", "teniu", "tenen")),
    VerbConjugation("fer", "fer", "hacer", IRREGULAR, listOf("faig", "fas", "fa", "fem", "feu", "fan")),
    VerbConjugation("poder", "poder", "poder", IRREGULAR, listOf("puc", "pots", "pot", "podem", "podeu", "poden")),
    VerbConjugation("dir", "dir", "decir", IRREGULAR, listOf("dic", "dius", "diu", "diem", "dieu", "diuen")),
    VerbConjugation("anar", "anar", "ir", IRREGULAR, listOf("vaig", "vas", "va", "anem", "aneu", "van")),
    VerbConjugation("veure", "veure", "ver", IRREGULAR, listOf("veig", "veus", "veu", "veiem", "veieu", "veuen")),
    VerbConjugation("donar", "donar", "dar", REGULAR_AR, listOf("dono", "dones", "{dona|dóna}", "donem", "doneu", "donen")),
    VerbConjugation("saber", "saber", "saber", IRREGULAR, listOf("sé", "saps", "sap", "sabem", "sabeu", "saben")),
    VerbConjugation("voler", "voler", "querer", IRREGULAR, listOf("vull", "vols", "vol", "volem", "voleu", "volen")),
    VerbConjugation("venir", "venir", "venir", IRREGULAR, listOf("vinc", "{vens|véns}", "ve", "venim", "veniu", "{venen|vénen}")),
    VerbConjugation("posar", "posar", "poner", REGULAR_AR, listOf("poso", "poses", "posa", "posem", "poseu", "posen")),
    VerbConjugation("posar-se", "posar-se", "ponerse", REFLEXIVE, listOf("em poso", "et poses", "es posa", "ens posem", "us poseu", "es posen")),
    VerbConjugation("passar", "passar", "pasar", REGULAR_AR, listOf("passo", "passes", "passa", "passem", "passeu", "passen")),
    VerbConjugation("sortir", "sortir", "salir", IRREGULAR, listOf("surto", "surts", "surt", "sortim", "sortiu", "surten")),
    VerbConjugation("quedar", "quedar", "quedar", REGULAR_AR, listOf("quedo", "quedes", "queda", "quedem", "quedeu", "queden")),
    VerbConjugation("quedar-se", "quedar-se", "quedarse", REFLEXIVE, listOf("em quedo", "et quedes", "es queda", "ens quedem", "us quedeu", "es queden")),
    VerbConjugation("parlar", "parlar", "hablar", REGULAR_AR, listOf("parlo", "parles", "parla", "parlem", "parleu", "parlen")),
    VerbConjugation("portar", "portar", "llevar, traer", REGULAR_AR, listOf("porto", "portes", "porta", "portem", "porteu", "porten")),
    VerbConjugation("trobar", "trobar", "encontrar", REGULAR_AR, listOf("trobo", "trobes", "troba", "trobem", "trobeu", "troben")),
    VerbConjugation("deixar", "deixar", "dejar", REGULAR_AR, listOf("deixo", "deixes", "deixa", "deixem", "deixeu", "deixen")),
    VerbConjugation("creure", "creure", "creer", IRREGULAR, listOf("crec", "creus", "creu", "creiem", "creieu", "creuen")),
    VerbConjugation("pensar", "pensar", "pensar", REGULAR_AR, listOf("penso", "penses", "pensa", "pensem", "penseu", "pensen")),
    VerbConjugation("prendre", "prendre", "tomar", IRREGULAR, listOf("prenc", "prens", "pren", "prenem", "preneu", "prenen")),
    VerbConjugation("coneixer", "conèixer", "conocer", IRREGULAR, listOf("conec", "coneixes", "coneix", "coneixem", "coneixeu", "coneixen")),
    VerbConjugation("viure", "viure", "vivir", IRREGULAR, listOf("visc", "vius", "viu", "vivim", "viviu", "viuen")),
    VerbConjugation("sentir", "sentir", "oír, sentir", REGULAR_IR, listOf("sento", "sents", "sent", "sentim", "sentiu", "senten")),
    VerbConjugation("arribar", "arribar", "llegar", REGULAR_AR, listOf("arribo", "arribes", "arriba", "arribem", "arribeu", "arriben")),
    VerbConjugation("tornar", "tornar", "volver, devolver", REGULAR_AR, listOf("torno", "tornes", "torna", "tornem", "torneu", "tornen")),
    VerbConjugation("seguir", "seguir", "seguir", INCHOATIVE_IR, listOf("segueixo", "segueixes", "segueix", "seguim", "seguiu", "segueixen")),
    VerbConjugation("comencar", "començar", "empezar", REGULAR_AR, listOf("començo", "comences", "comença", "comencem", "comenceu", "comencen")),
    VerbConjugation("mirar", "mirar", "mirar", REGULAR_AR, listOf("miro", "mires", "mira", "mirem", "mireu", "miren")),
    VerbConjugation("entendre", "entendre", "entender", IRREGULAR, listOf("entenc", "entens", "entén", "entenem", "enteneu", "entenen")),
    VerbConjugation("esperar", "esperar", "esperar", REGULAR_AR, listOf("espero", "esperes", "espera", "esperem", "espereu", "esperen")),
    VerbConjugation("demanar", "demanar", "pedir", REGULAR_AR, listOf("demano", "demanes", "demana", "demanem", "demaneu", "demanen")),
    VerbConjugation("escriure", "escriure", "escribir", IRREGULAR, listOf("escric", "escrius", "escriu", "escrivim", "escriviu", "escriuen")),
    VerbConjugation("llegir", "llegir", "leer", INCHOATIVE_IR, listOf("llegeixo", "llegeixes", "llegeix", "llegim", "llegiu", "llegeixen")),
    VerbConjugation("obrir", "obrir", "abrir", REGULAR_IR, listOf("obro", "obres", "obre", "obrim", "obriu", "obren")),
    VerbConjugation("beure", "beure", "beber", IRREGULAR, listOf("bec", "beus", "beu", "bevem", "beveu", "beuen")),
    VerbConjugation("menjar", "menjar", "comer", REGULAR_AR, listOf("menjo", "menges", "menja", "mengem", "mengeu", "mengen")),
)

/** Every drill of a course's verbs. */
val Course.conjugationDrills: List<Exercise> get() = conjugations.flatMap { it.drills }

/**
 * The IDs of every conjugation drill in the app, which tells a drill's card from a sentence's. Lazy,
 * because [courses] refers to this file's verbs while it's being built.
 */
val conjugationIds: Set<String> by lazy { courses.flatMap { it.conjugationDrills }.map { it.id }.toSet() }

/** The cards to review for [course]'s conjugations. Drills are only written, never heard. */
fun List<ReviewCard>.conjugationsIn(course: Course): List<ReviewCard> {
    val ids = course.conjugationDrills.map { it.id }.toSet()
    return filter { it.exerciseId in ids && it.mode == Mode.TRANSLATE }
}
