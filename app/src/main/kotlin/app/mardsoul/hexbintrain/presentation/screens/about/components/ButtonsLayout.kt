package app.mardsoul.hexbintrain.presentation.screens.about.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.UriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.isDarkTheme

private const val REPOSITORY_URL = "https://github.com/MarDSoul/hex-bin-train"
private const val LICENSE_URL = "https://github.com/MarDSoul/hex-bin-train/blob/master/LICENSE"

@Composable
fun ButtonsLayout(
    uriHandler: UriHandler,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        TextButton(
            onClick = { uriHandler.openUri(REPOSITORY_URL) },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.small
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.logo_github_invertocat),
                contentDescription = null,
                modifier = Modifier.size(appDimensions.dp_24),
                tint = if (isDarkTheme) Color.White else Color.Black
            )
            Spacer(Modifier.width(appDimensions.dp_12))
            Text(
                text = stringResource(R.string.txt_github),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        TextButton(
            onClick = { uriHandler.openUri(LICENSE_URL) },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.small
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.ic_balance_24),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.width(appDimensions.dp_12))
            Text(
                text = stringResource(R.string.txt_license),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}