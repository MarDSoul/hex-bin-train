package app.mardsoul.hexbintrain.presentation.screens.entire.components

import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

@Composable
fun EntireCard(
    @StringRes titleResId: Int,
    titleStyle: TextStyle,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.extraLarge,
        shadowElevation = appDimensions.dp_1,
        border = BorderStroke(appDimensions.dp_1, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(appDimensions.dp_8)
        ) {
            Text(
                text = stringResource(titleResId),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = titleStyle
            )
            content()
        }
    }
}