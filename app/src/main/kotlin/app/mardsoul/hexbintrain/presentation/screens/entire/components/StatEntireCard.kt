package app.mardsoul.hexbintrain.presentation.screens.entire.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import app.mardsoul.hexbintrain.R

@Composable
fun StatEntireCard(
    modifier: Modifier = Modifier
) {
    EntireCard(
        titleResId = R.string.title_stat,
        titleStyle = MaterialTheme.typography.titleLarge,
        modifier = modifier
    ) {
        //TODO: add statistic to this place
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Not realized yet.\nPlanned in 0.2.0",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}