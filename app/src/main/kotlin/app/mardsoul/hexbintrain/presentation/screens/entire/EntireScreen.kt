package app.mardsoul.hexbintrain.presentation.screens.entire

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
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.navigation.Navigator
import app.mardsoul.hexbintrain.presentation.components.mockToast
import app.mardsoul.hexbintrain.presentation.screens.entire.components.GameEntireCard
import app.mardsoul.hexbintrain.presentation.screens.entire.components.LevelEntireCard
import app.mardsoul.hexbintrain.presentation.screens.entire.components.StatEntireCard
import app.mardsoul.hexbintrain.presentation.screens.entire.components.UnscoredEntireCard
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.isLandscape

@Composable
fun EntireScreen(
    navigator: Navigator,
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

        if (isLandscape) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
            ) {
                GameEntireCard(
                    navigator = navigator,
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxHeight()
                )

                Column(
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(appDimensions.dp_8)
                ) {
                    LevelEntireCard(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    )
                    UnscoredEntireCard(
                        navigator = navigator,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    )
                }

                StatEntireCard(
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxHeight()
                )
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
            ) {
                GameEntireCard(
                    navigator = navigator,
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxWidth()
                )

                Row(
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
                ) {
                    LevelEntireCard(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    )
                    UnscoredEntireCard(
                        navigator = navigator,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    )
                }

                StatEntireCard(
                    modifier = Modifier
                        .weight(3f)
                        .fillMaxWidth()
                )
            }
        }
    }
}