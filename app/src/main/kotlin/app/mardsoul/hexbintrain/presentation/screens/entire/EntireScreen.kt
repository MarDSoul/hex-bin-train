package app.mardsoul.hexbintrain.presentation.screens.entire

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.navigation.Navigator
import app.mardsoul.hexbintrain.presentation.components.mockToast
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

@Composable
fun EntireScreen(
    navigator: Navigator,
    closeApp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                start = appDimensions.dp_12,
                end = appDimensions.dp_12,
                bottom = appDimensions.dp_12
            ),
        verticalArrangement = Arrangement.spacedBy(appDimensions.dp_12),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.app_name),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.headlineLarge
            )
            IconButton(
                onClick = { context.mockToast() },
                colors = IconButtonColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    disabledContainerColor = Color.Unspecified,
                    disabledContentColor = Color.Unspecified
                )
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_settings_24),
                    contentDescription = stringResource(R.string.btn_cd_settings)
                )
            }
        }
        Surface(
            modifier = Modifier
                .weight(3f)
                .fillMaxWidth(),
            shape = MaterialTheme.shapes.extraLarge,
            shadowElevation = appDimensions.dp_1,
            border = BorderStroke(appDimensions.dp_1, MaterialTheme.colorScheme.outline)
        ) {
            //TODO("place for start game session")
            Text(
                text = stringResource(R.string.title_game),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge
            )
        }
        Row(
            modifier = Modifier
                .weight(3f)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
        ) {
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
                shape = MaterialTheme.shapes.extraLarge,
                shadowElevation = appDimensions.dp_1,
                border = BorderStroke(appDimensions.dp_1, MaterialTheme.colorScheme.outline)
            ) {
                //TODO("place for choosing level")
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceAround,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(R.string.title_level),
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "Not realized yet.\nPlanned in 0.3.0",
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
                shape = MaterialTheme.shapes.extraLarge,
                shadowElevation = appDimensions.dp_1,
                border = BorderStroke(appDimensions.dp_1, MaterialTheme.colorScheme.outline)
            ) {
                Column(
                    modifier = Modifier
                ) {
                    Text(
                        text = stringResource(R.string.title_unscored),
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
        Surface(
            modifier = Modifier
                .weight(3f)
                .fillMaxWidth(),
            shape = MaterialTheme.shapes.extraLarge,
            shadowElevation = appDimensions.dp_1,
            border = BorderStroke(appDimensions.dp_1, MaterialTheme.colorScheme.outline)
        ) {
            //TODO("place for statistic")
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceAround,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.title_stat),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = "Not realized yet.\nPlanned in 0.2.0",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}