package app.mardsoul.hexbintrain.presentation.screens.about.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.UriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

private const val KOFI_URL = "https://ko-fi.com/mardsoul"

@Composable
fun SupportButton(
    uriHandler: UriHandler,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = { uriHandler.openUri(KOFI_URL) },
        modifier = modifier,
        shape = MaterialTheme.shapes.small
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.logo_kofi_symbol),
            contentDescription = null,
            modifier = Modifier.size(appDimensions.dp_24),
            tint = Color.Unspecified
        )
        Spacer(Modifier.width(appDimensions.dp_24))
        Text(stringResource(R.string.btn_support))
    }
}