package com.subjunctify

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class GuideTest {
    // Unit tests run from the module's directory.
    private fun guideText(guide: Guide) = File("src/main/assets", guide.file).readText()

    @Test
    fun everyGuideHasItsFileAndSentencesForEveryConceptAtEveryLevel() {
        for (guide in guides) {
            assertTrue(guide.file, File("src/main/assets", guide.file).isFile)
            for (level in GUIDE_LEVELS) {
                val sets = guide.practice[level].orEmpty()
                assertTrue("${guide.id} $level has no concepts", sets.isNotEmpty())
                for (set in sets) assertTrue("${guide.id} $level ${set.concept}", set.exercises.isNotEmpty())
            }
        }
    }

    private val allExercises get() = guides.flatMap { guide -> guide.practice.values.flatten().flatMap { it.exercises } }

    @Test
    fun sentenceIdsAreUniqueAndDontClashWithTheCourses() {
        val ids = allExercises.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(ids.none { it in exercisesById })
    }

    @Test
    fun everySentenceHasAConceptAPromptAndAWellFormedAnswer() {
        for (exercise in allExercises) {
            assertFalse(exercise.id, exercise.concept.isNullOrBlank())
            assertFalse(exercise.id, exercise.prompt.isBlank())
            assertFalse(exercise.id, exercise.answer.isBlank())
            assertFalse(exercise.id, exercise.answer.any { it in "{}|’" })
        }
    }

    @Test
    fun noLevelAsksTheSameSpanishTwice() {
        for (guide in guides) {
            for ((level, sets) in guide.practice) {
                val exercises = sets.flatMap { it.exercises }
                val repeated = exercises.groupBy { it.prompt }.filterValues { it.size > 1 }.keys
                assertTrue("${guide.id} $level: $repeated", repeated.isEmpty())
            }
        }
    }

    @Test
    fun everyWordingPassesWhenWrittenAndTheAnswerWhenTranscribed() {
        for (exercise in allExercises) {
            for (wording in exercise.wordings) {
                assertEquals("${exercise.id}: $wording", Verdict.CORRECT, exercise.check(wording, Mode.TRANSLATE))
            }
            assertEquals(exercise.id, Verdict.CORRECT, exercise.check(exercise.answer, Mode.LISTEN))
        }
    }

    @Test
    fun guidesParseWithNoStrayMarkup() {
        for (guide in guides) {
            val blocks = parseMarkdown(guideText(guide))
            assertTrue(guide.id, blocks.first() is Block.Heading)
            val text = blocks.flatMap(::inlines).flatten().joinToString("") { it.text }
            assertFalse(guide.id, "**" in text)
            assertFalse(guide.id, "\$\\rightarrow\$" in text)
            assertFalse(guide.id, "<br>" in text)
        }
    }

    private fun Block.headingText() = (this as? Block.Heading)?.text?.joinToString("") { it.text }

    private fun section(guide: Guide, level: String, concept: String): List<Block> {
        val sets = guide.practice.getValue(level)
        val heading = sets.single { it.concept == concept }.heading
        return guideSection(parseMarkdown(guideText(guide)), level, heading, sets.map { it.heading })
    }

    @Test
    fun everyConceptHasItsSectionUnderItsLevel() {
        for (guide in guides) {
            for ((level, sets) in guide.practice) {
                for (set in sets) {
                    val section = section(guide, level, set.concept)
                    val where = "${guide.id} $level ${set.concept}"
                    assertTrue(where, section.first().headingText()!!.startsWith("Level $level"))
                    assertTrue(where, section.any { it.headingText()?.startsWith(set.heading) == true })
                    assertTrue(where, section.size > 2)
                }
            }
        }
    }

    @Test
    fun everyHeadingInALevelIsShownForSomeConcept() {
        for (guide in guides) {
            val blocks = parseMarkdown(guideText(guide))
            for ((level, sets) in guide.practice) {
                val shown = sets.flatMap { section(guide, level, it.concept) }.mapNotNull { it.headingText() }.toSet()
                val start = blocks.indexOfFirst { it is Block.Heading && it.level == 2 && it.headingText()!!.startsWith("Level $level") }
                val levelHeadings = blocks.drop(start + 1)
                    .takeWhile { !(it is Block.Heading && it.level <= 2) }
                    .filter { it is Block.Heading && it.level >= 3 }.map { it.headingText()!! }
                assertTrue(levelHeadings.isNotEmpty())
                for (heading in levelHeadings) assertTrue("${guide.id} $level: $heading", heading in shown)
            }
        }
    }

    @Test
    fun aSectionLeavesOutPartsThatAreOtherConcepts() {
        val nouns = guides.single { it.id == "nouns" }
        val definite = section(nouns, "A1", "Definite articles").mapNotNull { it.headingText() }
        assertTrue(definite.any { it.startsWith("4. Definite Articles") })
        assertFalse(definite.any { it.startsWith("The Apostrophe Rule") })
        assertFalse(definite.any { it.startsWith("3. Indefinite") })

        // The last section of a level stops before the rule and the next level.
        val apostrophe = section(nouns, "A1", "The apostrophe rule")
        assertFalse(apostrophe.last() == Block.Rule)
        assertFalse(apostrophe.any { it.headingText()?.startsWith("Level A2") == true })

        val adjectives = guides.single { it.id == "adjectives" }
        val twoEnding = section(adjectives, "A1", "Two-ending adjectives").mapNotNull { it.headingText() }
        assertEquals(3, twoEnding.size)
        assertTrue(twoEnding[1].startsWith("1. Gender Agreement"))
        assertTrue(twoEnding[2].startsWith("A. Two-Ending Adjectives"))
    }

    private fun inlines(block: Block): List<Inline> = when (block) {
        is Block.Heading -> listOf(block.text)
        is Block.Paragraph -> listOf(block.text)
        is Block.ListItem -> listOf(block.text)
        is Block.Table -> block.header + block.rows.flatten()
        is Block.Quote -> block.blocks.flatMap(::inlines)
        Block.Rule -> emptyList()
    }

    @Test
    fun emphasisNestsAndCloses() {
        assertEquals(
            listOf(Run("Has d'", bold = true, italic = true), Run("estudiar més.", italic = true)),
            parseInline("***Has d'**estudiar més.*"),
        )
        assertEquals(
            listOf(Run("gro", italic = true), Run("c", bold = true, italic = true)),
            parseInline("*gro**c***"),
        )
        assertEquals(listOf(Run("l'", bold = true), Run("*")), parseInline("**l'***"))
        assertEquals(listOf(Run("*Note: "), Run("la", bold = true)), parseInline("\\*Note: **la**"))
        assertEquals(listOf(Run("2 * 3")), parseInline("2 * 3"))
    }

    @Test
    fun blocksAreRecognised() {
        val blocks = parseMarkdown(
            """
            ## Level A1

            Some text
            carried on.

            * *el gat* ${'$'}\rightarrow${'$'} *els gats*
              * nested
            1. First

            | A | B |
            | :--- | :--- |
            | x<br>y | z |

            > **Note:** quoted
            > * item

            ---
            """.trimIndent(),
        )
        assertEquals(Block.Heading(2, listOf(Run("Level A1"))), blocks[0])
        assertEquals(Block.Paragraph(listOf(Run("Some text carried on."))), blocks[1])
        assertEquals(
            Block.ListItem(0, "•", listOf(Run("el gat", italic = true), Run(" → "), Run("els gats", italic = true))),
            blocks[2],
        )
        assertEquals(Block.ListItem(1, "•", listOf(Run("nested"))), blocks[3])
        assertEquals(Block.ListItem(0, "1.", listOf(Run("First"))), blocks[4])
        assertEquals(
            Block.Table(listOf(listOf(Run("A")), listOf(Run("B"))), listOf(listOf(listOf(Run("x\ny")), listOf(Run("z"))))),
            blocks[5],
        )
        assertEquals(
            Block.Quote(
                listOf(
                    Block.Paragraph(listOf(Run("Note:", bold = true), Run(" quoted"))),
                    Block.ListItem(0, "•", listOf(Run("item"))),
                ),
            ),
            blocks[6],
        )
        assertEquals(Block.Rule, blocks[7])
        assertEquals(8, blocks.size)
    }
}
