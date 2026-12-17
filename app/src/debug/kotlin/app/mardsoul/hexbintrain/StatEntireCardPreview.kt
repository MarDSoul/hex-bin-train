package app.mardsoul.hexbintrain

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import app.mardsoul.hexbintrain.presentation.screens.entire.components.StatEntireCard
import kotlinx.datetime.LocalDate
import kotlin.random.Random

private val cardModifier = Modifier.size(520.dp, 260.dp)
private val statOne = listOf(
    LocalDate(2026, 12, 5) to 5.6f,
)
private val statMany = listOf(
    LocalDate(2026, 12, 5) to 10f,
    LocalDate(2026, 12, 6) to 3.8f,
    LocalDate(2026, 12, 10) to 4.6f,
    LocalDate(2026, 12, 22) to 7.8f,
)

private fun statMax30(): List<Pair<LocalDate, Float>> {
    val random = Random(42)
    val stat = mutableListOf<Pair<LocalDate, Float>>()
    for (i in 0..29) {
        var value = random.nextFloat() * 10
        value = (value * 100).toInt() / 100f
        stat.add(LocalDate(2026, 12, 1 + i) to value)
    }
    return stat
}

@Preview
@Composable
private fun DarkStatEntireCardPreviewEmpty() {
    PreviewTheme(true) {
        StatEntireCard(
            stat = emptyList(),
            secondsOnTask = 10,
            navigateToStat = {},
            modifier = cardModifier
        )
    }
}

@Preview
@Composable
private fun DarkStatEntireCardPreviewNonemptyMany() {
    PreviewTheme(true) {
        StatEntireCard(
            stat = statMany,
            secondsOnTask = 10,
            navigateToStat = {},
            modifier = cardModifier
        )
    }
}

@Preview
@Composable
private fun DarkStatEntireCardPreviewNonemptyOne() {
    PreviewTheme(true) {
        StatEntireCard(
            stat = statOne,
            secondsOnTask = 10,
            navigateToStat = {},
            modifier = cardModifier
        )
    }
}

@Preview
@Composable
private fun DarkStatEntireCardPreviewNonemptyMax() {
    PreviewTheme(true) {
        StatEntireCard(
            stat = statMax30(),
            secondsOnTask = 10,
            navigateToStat = {},
            modifier = cardModifier
        )
    }
}

@Preview
@Composable
private fun LightStatEntireCardPreviewEmpty() {
    PreviewTheme(false) {
        StatEntireCard(
            stat = emptyList(),
            secondsOnTask = 10,
            navigateToStat = {},
            modifier = cardModifier
        )
    }
}

@Preview
@Composable
private fun LightStatEntireCardPreviewNonemptyMany() {
    PreviewTheme(false) {
        StatEntireCard(
            stat = statMany,
            secondsOnTask = 10,
            navigateToStat = {},
            modifier = cardModifier
        )
    }
}

@Preview
@Composable
private fun LightStatEntireCardPreviewNonemptyOne() {
    PreviewTheme(false) {
        StatEntireCard(
            stat = statOne,
            secondsOnTask = 10,
            navigateToStat = {},
            modifier = cardModifier
        )
    }
}

@Preview
@Composable
private fun LightStatEntireCardPreviewNonemptyMax() {
    PreviewTheme(false) {
        StatEntireCard(
            stat = statMax30(),
            secondsOnTask = 10,
            navigateToStat = {},
            modifier = cardModifier
        )
    }
}
