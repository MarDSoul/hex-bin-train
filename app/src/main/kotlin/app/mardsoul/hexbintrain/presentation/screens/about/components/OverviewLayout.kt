package app.mardsoul.hexbintrain.presentation.screens.about.components

import androidx.compose.foundation.background
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import app.mardsoul.hexbintrain.BuildConfig
import app.mardsoul.hexbintrain.R

@Composable
fun OverviewLayout() {
    Icon(
        imageVector = ImageVector.vectorResource(R.drawable.ic_launcher_foreground),
        contentDescription = null,
        modifier = Modifier
            .background(
                color = colorResource(R.color.ic_launcher_background),
                shape = MaterialTheme.shapes.extraLarge
            ),
        tint = Color.Unspecified
    )

    Text(
        text = stringResource(R.string.app_name),
        color = MaterialTheme.colorScheme.onBackground,
        style = MaterialTheme.typography.titleLarge
    )

    Text(
        text = stringResource(R.string.txt_version, BuildConfig.VERSION_NAME),
        color = MaterialTheme.colorScheme.onBackground,
        style = MaterialTheme.typography.bodyLarge
    )
}