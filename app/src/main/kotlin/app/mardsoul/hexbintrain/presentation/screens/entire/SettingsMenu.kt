package app.mardsoul.hexbintrain.presentation.screens.entire

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    openInfoDialog: () -> Unit,
    openClearDialog: () -> Unit,
    isDarkTheme: Boolean,
    switchTheme: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier) {
        IconButton(
            onClick = { expanded = !expanded },
            colors = IconButtonColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface,
                disabledContainerColor = Color.Unspecified,
                disabledContentColor = Color.Unspecified
            ),
            shapes = IconButtonShapes(
                shape = MaterialTheme.shapes.extraSmall,
                pressedShape = MaterialTheme.shapes.medium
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

            val itemPadding = PaddingValues(horizontal = appDimensions.dp_12)
            DropdownMenuItem(
                text = {
                    Text(
                        text = stringResource(R.string.menu_info),
                        style = MaterialTheme.typography.bodyLarge
                    )
                },
                onClick = {
                    openInfoDialog()
                    expanded = false
                },
                contentPadding = itemPadding
            )

            DropdownMenuItem(
                text = {
                    Text(
                        text = stringResource(R.string.menu_clear_data),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyLarge
                    )
                },
                onClick = {
                    openClearDialog()
                    expanded = false
                },
                contentPadding = itemPadding
            )

            DropdownMenuItem(
                text = {
                    Text(
                        text = stringResource(R.string.txt_about),
                        style = MaterialTheme.typography.bodyLarge
                    )
                },
                onClick = {
                    navigateToAbout()
                    expanded = false
                },
                contentPadding = itemPadding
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