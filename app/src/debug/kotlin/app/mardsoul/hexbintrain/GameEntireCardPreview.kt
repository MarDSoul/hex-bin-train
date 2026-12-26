package app.mardsoul.hexbintrain

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import app.mardsoul.hexbintrain.domain.model.GameLevel
import app.mardsoul.hexbintrain.presentation.screens.entire.EntireUiState
import app.mardsoul.hexbintrain.presentation.screens.entire.components.GameEntireCard
import app.mardsoul.hexbintrain.presentation.utils.getNameRes

private val cardModifier = Modifier.size(520.dp, 260.dp)
private val gameLowScore = EntireUiState.GameCard(
    levelName = GameLevel.LEVEL_1.getNameRes(),
    curScore = 567,
    scoreNextLevel = 1000,
    secondsOnTask = 10,
)

private val gameHighScore = EntireUiState.GameCard(
    levelName = GameLevel.LEVEL_1.getNameRes(),
    curScore = 51567,
    scoreNextLevel = 1000,
    secondsOnTask = 10,
)

@Preview
@Composable
private fun DarkGameEntireCardPreview() {
    PreviewTheme(true) {
        GameEntireCard(
            gameCard = gameLowScore,
            navigateToGame = {},
            navigateToLevel = {},
            modifier = cardModifier
        )
    }
}

@Preview
@Composable
private fun LightGameEntireCardPreview() {
    PreviewTheme(false) {
        GameEntireCard(
            gameCard = gameHighScore,
            navigateToGame = {},
            navigateToLevel = {},
            modifier = cardModifier
        )
    }
}
