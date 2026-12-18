package app.mardsoul.hexbintrain.presentation.screens.entire.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.window.Dialog
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

@Composable
fun InfoDialog(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    Dialog(onDismissRequest = { onDismiss() }) {
        Card(modifier) {
            Column(
                modifier = Modifier.padding(appDimensions.dp_12),
                verticalArrangement = Arrangement.spacedBy(appDimensions.dp_8)
            ) {
                Text(
                    text = stringResource(R.string.info_title_score),
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = stringResource(R.string.info_text_score),
                    textAlign = TextAlign.Justify,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

