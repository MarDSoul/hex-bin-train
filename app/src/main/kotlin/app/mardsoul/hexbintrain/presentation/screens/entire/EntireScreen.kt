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
import androidx.compose.ui.text.style.TextAlign
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.navigation.Navigator
import app.mardsoul.hexbintrain.presentation.components.mockToast
import app.mardsoul.hexbintrain.presentation.screens.entire.components.EntireCard
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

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

        EntireCard(
            titleResId = R.string.title_game,
            titleStyle = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .weight(3f)
                .fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = stringResource(R.string.txt_cur_lvl, "Level 1"),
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

        Row(
            modifier = Modifier
                .weight(3f)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
        ) {
            EntireCard(
                titleResId = R.string.title_level,
                titleStyle = MaterialTheme.typography.titleMedium,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Not realized yet.\nPlanned in 0.3.0",
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            EntireCard(
                titleResId = R.string.title_unscored,
                titleStyle = MaterialTheme.typography.titleMedium,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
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

        EntireCard(
            titleResId = R.string.title_stat,
            titleStyle = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .weight(3f)
                .fillMaxWidth(),
        ) {
            //TODO("place for statistic")
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Not realized yet.\nPlanned in 0.2.0",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}