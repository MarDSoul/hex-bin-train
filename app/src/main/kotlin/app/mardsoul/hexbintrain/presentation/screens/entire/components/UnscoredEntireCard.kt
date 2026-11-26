package app.mardsoul.hexbintrain.presentation.screens.entire.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.navigation.Navigator

@Composable
fun UnscoredEntireCard(
    navigator: Navigator,
    modifier: Modifier = Modifier
) {
    EntireCard(
        titleResId = R.string.title_unscored,
        titleStyle = MaterialTheme.typography.titleMedium,
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            OutlinedButton(
                onClick = { navigator.navigateToWarmUp() },
                shape = MaterialTheme.shapes.small
            ) { Text(stringResource(R.string.btn_warmup)) }
        }
    }
}