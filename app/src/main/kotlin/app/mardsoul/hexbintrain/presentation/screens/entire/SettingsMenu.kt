package app.mardsoul.hexbintrain.presentation.screens.entire

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import app.mardsoul.hexbintrain.R
import app.mardsoul.hexbintrain.presentation.theme.appDimensions

@Composable
fun SettingsMenu(
    navigateToAbout: () -> Unit,
    isDarkTheme: Boolean,
    switchTheme: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
    ) {
        IconButton(
            onClick = { expanded = !expanded },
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

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            ThemeSwitcher(isDarkTheme, switchTheme)
            DropdownMenuItem(
                text = {
                    Text(
                        text = stringResource(R.string.menu_about),
                        style = MaterialTheme.typography.bodyLarge
                    )
                },
                onClick = {
                    navigateToAbout()
                    expanded = false
                },
                contentPadding = PaddingValues(horizontal = appDimensions.dp_12)
            )
        }
    }
}

@Composable
private fun ThemeSwitcher(
    isDarkTheme: Boolean,
    switchTheme: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clickable(onClick = switchTheme)
            .padding(horizontal = appDimensions.dp_12),
        horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_64),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.menu_dark_theme),
            style = MaterialTheme.typography.bodyLarge
        )
        Switch(
            checked = isDarkTheme,
            onCheckedChange = { switchTheme() }
        )
    }
}