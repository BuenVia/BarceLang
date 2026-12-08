package com.subjunctify

// The Grammar Guide: reference notes on Catalan grammar, A1 to B1, one Markdown file per topic in
// assets/guides, each with practice sentences per CEFR level (GuidePractice.kt). Both are ported
// from the sibling web project (../catalan/src/guides). The guides are in English, as there; their
// practice sentences are prompted in Spanish, like the app's Catalan courses.

val GUIDE_LEVELS = listOf("A1", "A2", "B1")

/**
 * One concept's practice sentences at one level: a round asks all of them, so the set is always the
 * same. [heading] is how the heading of the guide's section on the concept starts (see [guideSection]).
 */
class GuidePracticeSet(val concept: String, val heading: String, val exercises: List<Exercise>)

class Guide(
    val id: String,
    val title: String,
    /** The guide's file in assets. */
    val file: String,
    practice: Map<String, List<GuideTopic>>,
) {
    /**
     * The practice sentences by level, then by concept (the section of the guide they practise). IDs
     * are numbered in order within each level, as in the web app: "guide-pronouns-A1-1". They aren't
     * in spaced repetition, so nothing saved uses the IDs.
     */
    val practice: Map<String, List<GuidePracticeSet>> = GUIDE_LEVELS.filter { it in practice }.associateWith { level ->
        var number = 0
        practice.getValue(level).map { topic ->
            GuidePracticeSet(
                topic.concept,
                topic.heading,
                topic.sentences.map { sentence ->
                    Exercise(
                        "guide-$id-$level-${++number}",
                        sentence.spanish,
                        sentence.pattern,
                        *sentence.alsoAccepted.toTypedArray(),
                        concept = topic.concept,
                    )
                },
            )
        }
    }

    val sentenceCount: Int get() = practice.values.sumOf { sets -> sets.sumOf { it.exercises.size } }
}

val guides: List<Guide> = listOf(
    Guide("nouns", "Sustantivos y artículos", "guides/nouns.md", nounsPractice),
    Guide("pronouns", "Pronombres", "guides/pronouns.md", pronounsPractice),
    Guide("adjectives", "Adjetivos", "guides/adjectives.md", adjectivesPractice),
    Guide("adverbs", "Adverbios", "guides/adverbs.md", adverbsPractice),
    Guide("verbs", "Verbos", "guides/verbs.md", verbsPractice),
)

/**
 * The part of a guide on one concept at one level, so only what is being practised is shown: the
 * level's heading, then the section whose heading starts with [heading]. A ### section leaves out any
 * #### part that is another concept's own section (in [others]); a #### part comes after its ###
 * section's heading and introduction, without the other parts. Empty if the level or heading isn't found.
 */
fun guideSection(blocks: List<Block>, level: String, heading: String, others: Collection<String> = emptyList()): List<Block> {
    fun headingAt(i: Int) = blocks[i] as? Block.Heading
    fun Block.Heading.startsWith(prefix: String) = text.joinToString("") { it.text }.startsWith(prefix)
    /** Where the section starting at [from] ends: at the next heading of [depth] or above. */
    fun end(from: Int, depth: Int) =
        (from + 1 until blocks.size).firstOrNull { headingAt(it)?.let { h -> h.level <= depth } == true } ?: blocks.size

    val levelStart = blocks.indices.firstOrNull { i ->
        headingAt(i)?.let { it.level == 2 && it.startsWith("Level $level") } == true
    } ?: return emptyList()
    val levelEnd = end(levelStart, 2)
    val start = (levelStart + 1 until levelEnd).firstOrNull { i ->
        headingAt(i)?.let { it.level >= 3 && it.startsWith(heading) } == true
    } ?: return emptyList()

    val section = mutableListOf(blocks[levelStart])
    val depth = headingAt(start)!!.level
    if (depth >= 4) {
        val parent = (start - 1 downTo levelStart).firstOrNull { (headingAt(it)?.level ?: Int.MAX_VALUE) < depth }
        if (parent != null && parent != levelStart) section += blocks.subList(parent, end(parent, depth))
        section += blocks.subList(start, end(start, depth))
    } else {
        val sectionEnd = end(start, depth)
        var i = start
        while (i < sectionEnd) {
            val part = headingAt(i)
            if (i > start && part != null && others.any { it != heading && part.startsWith(it) }) {
                i = end(i, part.level)
            } else {
                section += blocks[i++]
            }
        }
    }
    // The rule that closes a level belongs between levels, not under one section.
    return section.dropLastWhile { it == Block.Rule }
}

// ---------------------------------------------------------------------------------------------
// Markdown, as far as the guides use it: headings, paragraphs, bullet and numbered lists (nested
// by indenting), pipe tables (with <br> for a line break in a cell), block quotes, rules, and
// *italic*, **bold** and ***both***. The guides write arrows as LaTeX ("$\rightarrow$").

/** A stretch of text in one style. */
data class Run(val text: String, val bold: Boolean = false, val italic: Boolean = false)

typealias Inline = List<Run>

sealed interface Block {
    data class Heading(val level: Int, val text: Inline) : Block
    data class Paragraph(val text: Inline) : Block
    /** [marker] is "•" for a bullet, or the item's number, such as "2.". */
    data class ListItem(val depth: Int, val marker: String, val text: Inline) : Block
    data class Table(val header: List<Inline>, val rows: List<List<Inline>>) : Block
    data class Quote(val blocks: List<Block>) : Block
    data object Rule : Block
}

private val headingLine = Regex("""^(#{1,6})\s+(.*)$""")
private val listLine = Regex("""^(\s*)([*+-]|\d+\.)\s+(.*)$""")
private val ruleLine = Regex("""^\s*([-*_])(\s*\1){2,}\s*$""")
private val tableSeparator = Regex("""^[\s|:-]+$""")

fun parseMarkdown(markdown: String): List<Block> =
    parseBlocks(markdown.replace("\$\\rightarrow\$", "→").lines())

private fun parseBlocks(lines: List<String>): List<Block> {
    val blocks = mutableListOf<Block>()
    var i = 0
    fun startsBlock(line: String) = line.isBlank() || headingLine.matches(line) || ruleLine.matches(line) ||
        line.trimStart().startsWith("|") || line.startsWith(">") || listLine.matches(line)

    while (i < lines.size) {
        val line = lines[i]
        val heading = headingLine.matchEntire(line)
        val item = listLine.matchEntire(line)
        when {
            line.isBlank() -> i++
            heading != null -> {
                blocks += Block.Heading(heading.groupValues[1].length, parseInline(heading.groupValues[2].trim()))
                i++
            }
            ruleLine.matches(line) -> {
                blocks += Block.Rule
                i++
            }
            line.trimStart().startsWith("|") -> {
                val rows = mutableListOf<List<Inline>>()
                while (i < lines.size && lines[i].trimStart().startsWith("|")) {
                    if (!tableSeparator.matches(lines[i])) rows += tableCells(lines[i]).map(::parseInline)
                    i++
                }
                blocks += Block.Table(rows.first(), rows.drop(1))
            }
            line.startsWith(">") -> {
                val quoted = mutableListOf<String>()
                while (i < lines.size && lines[i].startsWith(">")) quoted += lines[i++].removePrefix(">").removePrefix(" ")
                blocks += Block.Quote(parseBlocks(quoted))
            }
            item != null -> {
                val indent = item.groupValues[1].replace("\t", "    ").length
                val marker = item.groupValues[2].let { if (it.last() == '.') it else "•" }
                var text = item.groupValues[3]
                i++
                // Indented lines that don't start anything else carry on the item.
                while (i < lines.size && lines[i].startsWith(" ") && !startsBlock(lines[i])) text += " " + lines[i++].trim()
                blocks += Block.ListItem(depth = (indent + 1) / 3, marker = marker, text = parseInline(text.trim()))
            }
            else -> {
                var text = line.trim()
                i++
                while (i < lines.size && !startsBlock(lines[i])) text += " " + lines[i++].trim()
                blocks += Block.Paragraph(parseInline(text))
            }
        }
    }
    return blocks
}

/** "| a | b |" is ["a", "b"]. A "<br>" is a line break within a cell. */
private fun tableCells(line: String): List<String> =
    line.trim().removePrefix("|").removeSuffix("|").split('|').map { it.trim().replace("<br>", "\n") }

/**
 * Asterisks open or close italic (one), bold (two) or both (three). A run of them closes a style
 * only when it follows text, and opens one only when text follows it; any left over are shown as
 * they are, as in "**l'***" for a bold "l'" with a footnote star. "\*" is always a literal star.
 */
fun parseInline(text: String): Inline {
    val runs = mutableListOf<Run>()
    val current = StringBuilder()
    var bold = false
    var italic = false
    fun flush() {
        if (current.isNotEmpty()) runs += Run(current.toString(), bold, italic)
        current.clear()
    }

    var i = 0
    while (i < text.length) {
        val c = text[i]
        if (c == '\\' && i + 1 < text.length && text[i + 1] == '*') {
            current.append('*')
            i += 2
            continue
        }
        if (c != '*') {
            current.append(c)
            i++
            continue
        }
        var end = i
        while (end < text.length && text[end] == '*') end++
        var count = end - i
        val canClose = i > 0 && !text[i - 1].isWhitespace()
        val canOpen = end < text.length && !text[end].isWhitespace()
        var closeBold = false
        var closeItalic = false
        if (canClose) {
            when {
                count >= 3 -> {
                    closeBold = bold
                    closeItalic = italic
                }
                count == 2 -> closeBold = bold
                else -> closeItalic = italic
            }
        }
        var openBold = false
        var openItalic = false
        count -= (if (closeBold) 2 else 0) + (if (closeItalic) 1 else 0)
        if (canOpen && !closeBold && !closeItalic) {
            when {
                count >= 3 -> {
                    openBold = !bold
                    openItalic = !italic
                }
                count == 2 -> openBold = !bold
                count == 1 -> openItalic = !italic
            }
            count -= (if (openBold) 2 else 0) + (if (openItalic) 1 else 0)
        }
        if (closeBold || closeItalic || openBold || openItalic) {
            flush()
            if (closeBold || openBold) bold = !bold
            if (closeItalic || openItalic) italic = !italic
        }
        repeat(count) { current.append('*') }
        i = end
    }
    flush()
    return runs
}
