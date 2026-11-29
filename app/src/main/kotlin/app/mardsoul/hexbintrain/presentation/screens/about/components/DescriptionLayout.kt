package app.mardsoul.hexbintrain.presentation.screens.about.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

@Composable
fun DescriptionLayout(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(appDimensions.dp_8)
    ) {
        Text(
            text = stringResource(R.string.txt_about),
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = stringResource(R.string.txt_app_desc),
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}