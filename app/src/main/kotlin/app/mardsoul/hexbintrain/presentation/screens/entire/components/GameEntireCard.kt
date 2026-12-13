package app.mardsoul.hexbintrain.presentation.screens.entire.components

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.navigation.Navigator

@Composable
fun GameEntireCard(
    navigator: Navigator,
    @StringRes levelName: Int,
    modifier: Modifier = Modifier
) {
    EntireCard(
        titleResId = R.string.title_game,
        titleStyle = MaterialTheme.typography.titleLarge,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = stringResource(levelName),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium
            )
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Spacer(Modifier.weight(1f))
                Button(
                    onClick = { navigator.navigateToLevel() },
                    modifier = Modifier.weight(4f),
                    shape = MaterialTheme.shapes.small
                ) { Text(stringResource(R.string.btn_start)) }
                Spacer(Modifier.weight(1f))
            }
        }
    }
}