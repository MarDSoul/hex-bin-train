package app.mardsoul.hexbintrain

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import app.mardsoul.hexbintrain.presentation.screens.stat.StatUiState
import app.mardsoul.hexbintrain.presentation.screens.stat.components.StatGraph
import kotlinx.datetime.LocalDate
import kotlin.random.Random

private val surfaceModifier = Modifier
    .size(411.dp, 411.dp)
private val cardModifier = Modifier
    .fillMaxSize()
    .padding(8.dp)
private val statOne = listOf(
    StatUiState.Daily(
        date = LocalDate(2026, 12, 5),
        avgAnswerTime = 5.6f
    )
)
private val statMany = listOf(
    StatUiState.Daily(
        date = LocalDate(2026, 12, 5),
        avgAnswerTime = 5.6f
    ),
    StatUiState.Daily(
        date = LocalDate(2026, 12, 7),
        avgAnswerTime = 3.7f
    ),

    StatUiState.Daily(
        date = LocalDate(2026, 12, 10),
        avgAnswerTime = 10f
    ),
    StatUiState.Daily(
        date = LocalDate(2026, 12, 15),
        avgAnswerTime = 6.2f
    ),
    StatUiState.Daily(
        date = LocalDate(2026, 12, 22),
        avgAnswerTime = 7.7f
    ),
    StatUiState.Daily(
        date = LocalDate(2026, 12, 23),
        avgAnswerTime = 4.1f
    )
)

private fun statMax30(): List<StatUiState.Daily> {
    val random = Random(42)
    val stat = mutableListOf<StatUiState.Daily>()
    for (i in 0..29) {
        var value = random.nextFloat() * 10
        value = (value * 100).toInt() / 100f
        stat.add(
            StatUiState.Daily(
                date = LocalDate(2026, 12, 1 + i),
                avgAnswerTime = value
            )
        )
    }
    return stat
}

@Preview
@Composable
private fun DarkStatEntireCardPreviewEmpty() {
    PreviewTheme(true) {
        Surface(
            modifier = surfaceModifier,
            color = MaterialTheme.colorScheme.background
        ) {
            StatGraph(
                stat = emptyList(),
                secondsOnTask = 10,
                isLandscape = false,
                modifier = cardModifier
            )
        }
    }
}

@Preview
@Composable
private fun DarkStatEntireCardPreviewOne() {
    PreviewTheme(true) {
        Surface(
            modifier = surfaceModifier,
            color = MaterialTheme.colorScheme.background
        ) {
            StatGraph(
                stat = statOne,
                secondsOnTask = 10,
                isLandscape = false,
                modifier = cardModifier
            )
        }
    }
}

@Preview
@Composable
private fun DarkStatEntireCardPreviewMany() {
    PreviewTheme(true) {
        Surface(
            modifier = surfaceModifier,
            color = MaterialTheme.colorScheme.background
        ) {
            StatGraph(
                stat = statMany,
                secondsOnTask = 10,
                isLandscape = false,
                modifier = cardModifier
            )
        }
    }
}

@Preview
@Composable
private fun DarkStatEntireCardPreviewMax() {
    PreviewTheme(true) {
        Surface(
            modifier = surfaceModifier,
            color = MaterialTheme.colorScheme.background
        ) {
            StatGraph(
                stat = statMax30(),
                secondsOnTask = 10,
                isLandscape = false,
                modifier = cardModifier
            )
        }
    }
}

@Preview
@Composable
private fun LightStatEntireCardPreviewEmpty() {
    PreviewTheme(false) {
        Surface(
            modifier = surfaceModifier,
            color = MaterialTheme.colorScheme.background
        ) {
            StatGraph(
                stat = emptyList(),
                secondsOnTask = 10,
                isLandscape = false,
                modifier = cardModifier
            )
        }
    }
}

@Preview
@Composable
private fun LightStatEntireCardPreviewOne() {
    PreviewTheme(false) {
        Surface(
            modifier = surfaceModifier,
            color = MaterialTheme.colorScheme.background
        ) {
            StatGraph(
                stat = statOne,
                secondsOnTask = 10,
                isLandscape = false,
                modifier = cardModifier
            )
        }
    }
}

@Preview
@Composable
private fun LightStatEntireCardPreviewMany() {
    PreviewTheme(false) {
        Surface(
            modifier = surfaceModifier,
            color = MaterialTheme.colorScheme.background
        ) {
            StatGraph(
                stat = statMany,
                secondsOnTask = 10,
                isLandscape = false,
                modifier = cardModifier
            )
        }
    }
}

@Preview
@Composable
private fun LightStatEntireCardPreviewMax() {
    PreviewTheme(false) {
        Surface(
            modifier = surfaceModifier,
            color = MaterialTheme.colorScheme.background
        ) {
            StatGraph(
                stat = statMax30(),
                secondsOnTask = 10,
                isLandscape = false,
                modifier = cardModifier
            )
        }
    }
}
