package com.subjunctify

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ConjugationTest {
    private fun drill(id: String) = exercisesById.getValue(id)

    @Test
    fun drillsAreFoundForReviewAndKeptApartFromSentences() {
        val verbs = courses.first { it.conjugations.isNotEmpty() }
        assertEquals(verbs.conjugations.size * 6, conjugationIds.size)
        assertTrue(conjugationIds.all { it in exercisesById })
        assertTrue(conjugationIds.none { it in verbs.exerciseIds })
        val cards = listOf(ReviewCard("ca-conj-ser-1", Mode.TRANSLATE), ReviewCard(verbs.exerciseIds.first(), Mode.TRANSLATE))
        assertEquals(listOf("ca-conj-ser-1"), cards.conjugationsIn(verbs).map { it.exerciseId })
        assertEquals(listOf(verbs.exerciseIds.first()), cards.inCourse(verbs).map { it.exerciseId })
    }

    @Test
    fun theFormPassesWithOrWithoutItsPronoun() {
        val nosaltresSer = drill("ca-conj-ser-4")
        assertEquals("nosaltres (ser)", nosaltresSer.prompt)
        assertEquals("Nosaltres som", nosaltresSer.answer)
        assertEquals(Verdict.CORRECT, nosaltresSer.check("som", Mode.TRANSLATE))
        assertEquals(Verdict.CORRECT, nosaltresSer.check("Nosaltres som", Mode.TRANSLATE))
        assertEquals(Verdict.WRONG, nosaltresSer.check("sou", Mode.TRANSLATE))
        assertEquals(Verdict.CORRECT, drill("ca-conj-ser-3").check("ella és", Mode.TRANSLATE))
    }

    @Test
    fun accentsAndOldSpellingsAreHandled() {
        assertEquals(Verdict.CORRECT, drill("ca-conj-ser-1").check("sóc", Mode.TRANSLATE))
        assertEquals(Verdict.CORRECT, drill("ca-conj-venir-6").check("vénen", Mode.TRANSLATE))
        assertEquals(Verdict.ACCENTS_ONLY, drill("ca-conj-estar-2").check("estas", Mode.TRANSLATE))
        assertEquals(Verdict.CORRECT, drill("ca-conj-posar-se-1").check("jo em poso", Mode.TRANSLATE))
        assertEquals(Verdict.WRONG, drill("ca-conj-posar-se-1").check("poso", Mode.TRANSLATE))
    }

    /** The drills must teach what the lessons' tables show, so editing one without the other fails. */
    @Test
    fun drillsMatchTheLessonTables() {
        val verbs = courses.first { it.conjugations.isNotEmpty() }
        for (verb in verbs.conjugations.filterNot { it.infinitive.endsWith("-se") }) {
            val lesson = verbs.lessons.single { it.title.lowercase().startsWith(verb.infinitive + ":") }
            val table = lesson.explanation.lines()
                .dropWhile { it != "## Presente" }.drop(1).take(6)
                .map { it.trim().split(Regex("""\s+""")).last() }
            val forms = verb.drills.map { it.answer.substringAfter(' ') }
            assertEquals(verb.infinitive, table, forms)
        }
    }
}
