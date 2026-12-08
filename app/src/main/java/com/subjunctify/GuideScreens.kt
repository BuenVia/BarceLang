package com.subjunctify

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.concurrent.ConcurrentHashMap

/** The card on the opening screen that leads to the Grammar Guide. */
@Composable
internal fun GrammarGuideCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        ),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Guía gramatical", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                Text(
                    text = "A1–B1",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(start = 12.dp),
                )
            }
            Text(
                "Sustantivos, pronombres, adjetivos, adverbios y verbos, con frases para practicar por nivel",
                style = MaterialTheme.typography.bodyMedium,
            )
            Text("${guides.size} guías", style = MaterialTheme.typography.labelMedium)
        }
    }
}

@Composable
internal fun GuideListScreen(onBack: () -> Unit, onOpen: (Int) -> Unit) {
    AppScaffold(title = "Guía gramatical", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                Text(
                    "Notas de referencia en inglés, del A1 al B1, con frases para practicar cada nivel.",
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
            itemsIndexed(guides) { index, guide ->
                Card(Modifier.fillMaxWidth().clickable { onOpen(index) }) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(guide.title, style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = "${guide.sentenceCount} frases",
                                style = MaterialTheme.typography.labelMedium,
                                modifier = Modifier.padding(top = 4.dp),
                            )
                        }
                        Text(
                            text = "A1–B1",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
            }
        }
    }
}

/** Guides already parsed, by file, so going back and forth doesn't read them again. */
private val parsedGuides = ConcurrentHashMap<String, List<Block>>()

/**
 * One guide: the practice panel at the top (a level, a concept, then one button per mode), then the
 * part of the guide on the chosen level and concept.
 */
@Composable
internal fun GuideScreen(
    guide: Guide,
    level: String,
    concept: Int,
    onLevel: (String) -> Unit,
    onConcept: (Int) -> Unit,
    onBack: () -> Unit,
    onPractise: (Mode) -> Unit,
) {
    val context = LocalContext.current
    val blocks by produceState(parsedGuides[guide.file], guide.file) {
        value = value ?: withContext(Dispatchers.IO) {
            val text = context.assets.open(guide.file).bufferedReader().use { it.readText() }
            parseMarkdown(text).also { parsedGuides[guide.file] = it }
        }
    }

    AppScaffold(title = guide.title, onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            item(key = "practice") { GuidePracticePanel(guide, level, concept, onLevel, onConcept, onPractise) }
            val loaded = blocks
            if (loaded == null) {
                item(key = "loading") {
                    CircularProgressIndicator(Modifier.padding(24.dp))
                }
            } else {
                items(selectedSection(guide, loaded, level, concept)) { MarkdownBlock(it) }
            }
        }
    }
}

/** The concept's index at [level], kept within the level's concepts, as the practice panel shows it. */
private fun selectedConcept(guide: Guide, level: String, concept: Int): Int =
    concept.coerceIn(0, (guide.practice[level].orEmpty().size - 1).coerceAtLeast(0))

/** Only the part of the guide on the level and concept chosen in the practice panel. */
private fun selectedSection(guide: Guide, blocks: List<Block>, level: String, concept: Int): List<Block> {
    val sets = guide.practice[level].orEmpty()
    val set = sets.getOrNull(selectedConcept(guide, level, concept)) ?: return emptyList()
    return guideSection(blocks, level, set.heading, sets.map { it.heading })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GuidePracticePanel(
    guide: Guide,
    level: String,
    concept: Int,
    onLevel: (String) -> Unit,
    onConcept: (Int) -> Unit,
    onPractise: (Mode) -> Unit,
) {
    val levels = GUIDE_LEVELS.filter { it in guide.practice }
    val sets = guide.practice[level].orEmpty()
    val selected = selectedConcept(guide, level, concept)
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        ),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Practicar", style = MaterialTheme.typography.titleMedium)
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                levels.forEachIndexed { index, l ->
                    SegmentedButton(
                        selected = l == level,
                        onClick = { onLevel(l) },
                        shape = SegmentedButtonDefaults.itemShape(index, levels.size),
                    ) { Text(l) }
                }
            }
            Text("Elige un tema", style = MaterialTheme.typography.labelLarge)
            Column(Modifier.selectableGroup()) {
                sets.forEachIndexed { index, set ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = index == selected,
                                onClick = { onConcept(index) },
                                role = Role.RadioButton,
                            )
                            .padding(vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(selected = index == selected, onClick = null)
                        Text(
                            text = set.concept,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f).padding(start = 8.dp),
                        )
                        Text(
                            text = "${set.exercises.size}",
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier.padding(start = 8.dp),
                        )
                    }
                }
            }
            sets.getOrNull(selected)?.let { set ->
                Text(
                    text = "${set.concept}: las ${set.exercises.size} frases",
                    style = MaterialTheme.typography.labelLarge,
                )
            }
            PractiseButtons(Language.CATALAN, promptLanguage = "español", onPractise)
        }
    }
}

@Composable
private fun MarkdownBlock(block: Block) {
    when (block) {
        is Block.Heading -> Text(
            text = styled(block.text),
            style = when (block.level) {
                1 -> MaterialTheme.typography.headlineSmall
                2 -> MaterialTheme.typography.titleLarge
                3 -> MaterialTheme.typography.titleMedium
                else -> MaterialTheme.typography.titleSmall
            },
            color = if (block.level == 2) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = if (block.level <= 2) 16.dp else 8.dp),
        )
        is Block.Paragraph -> Text(styled(block.text), style = MaterialTheme.typography.bodyMedium)
        is Block.ListItem -> Row(Modifier.padding(start = 4.dp + 16.dp * block.depth)) {
            Text(
                text = block.marker,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.width(if (block.marker == "•") 14.dp else 22.dp),
            )
            Text(styled(block.text), style = MaterialTheme.typography.bodyMedium)
        }
        is Block.Table -> MarkdownTable(block)
        is Block.Quote -> Surface(
            color = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                block.blocks.forEach { MarkdownBlock(it) }
            }
        }
        Block.Rule -> HorizontalDivider(Modifier.padding(vertical = 8.dp))
    }
}

/**
 * Each column is at least as wide as its longest word, so words never break, and any width left
 * over goes to the columns holding the most text. A table too wide for the screen scrolls sideways.
 */
@Composable
private fun MarkdownTable(table: Block.Table) {
    val rows = listOf(table.header) + table.rows
    val columns = rows.maxOf { it.size }
    val style = MaterialTheme.typography.bodySmall
    val measurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val cellPadding = 6.dp
    val minWidths = remember(table, style) {
        (0 until columns).map { column ->
            val widest = rows.maxOf { row ->
                val cell = row.getOrNull(column) ?: return@maxOf 0
                plainText(cell).split(' ', '\n').filter { it.isNotEmpty() }.maxOfOrNull { word ->
                    // Measured bold, the widest it can be shown.
                    measurer.measure(word, style.copy(fontWeight = FontWeight.Bold)).size.width
                } ?: 0
            }
            with(density) { widest.toDp() } + cellPadding * 2 + 1.dp
        }
    }
    val weights = (0 until columns).map { column ->
        rows.maxOf { row -> row.getOrNull(column)?.let { plainText(it).lines().maxOf(String::length) } ?: 0 }
            .coerceIn(1, 40).toFloat()
    }
    BoxWithConstraints(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        val needed = minWidths.fold(0.dp) { sum, width -> sum + width }
        val extra = (maxWidth - needed).coerceAtLeast(0.dp)
        val widths = minWidths.mapIndexed { i, width -> width + extra * (weights[i] / weights.sum()) }
        Column(
            Modifier
                .horizontalScroll(rememberScrollState())
                .width(max(maxWidth, needed)),
        ) {
            rows.forEachIndexed { index, row ->
                val header = index == 0
                Row(
                    Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min)
                        .then(if (header) Modifier.background(MaterialTheme.colorScheme.surfaceVariant) else Modifier),
                ) {
                    for (column in 0 until columns) {
                        Text(
                            text = styled(row.getOrNull(column).orEmpty(), bold = header),
                            style = style,
                            color = if (header) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.width(widths[column]).padding(horizontal = cellPadding, vertical = 6.dp),
                        )
                    }
                }
                HorizontalDivider()
            }
        }
    }
}

private fun plainText(cell: Inline): String = cell.joinToString("") { it.text }

private fun styled(text: Inline, bold: Boolean = false): AnnotatedString = buildAnnotatedString {
    for (run in text) {
        val style = SpanStyle(
            fontWeight = if (run.bold || bold) FontWeight.Bold else null,
            fontStyle = if (run.italic) FontStyle.Italic else null,
        )
        withStyle(style) { append(run.text) }
    }
}
