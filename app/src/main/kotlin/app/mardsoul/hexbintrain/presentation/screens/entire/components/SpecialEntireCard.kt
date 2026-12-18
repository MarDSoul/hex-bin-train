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
fun SpecialEntireCard(
    modifier: Modifier = Modifier
) {
    EntireCard(
        titleResId = R.string.title_special,
        titleStyle = MaterialTheme.typography.titleMedium,
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Not realized yet.\nPlanned in 0.7.0",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}