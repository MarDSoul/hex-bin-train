package app.mardsoul.hexbintrain.presentation.screens.game.components

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import app.mardsoul.hexbintrain.R

@Composable
fun NextLevelButton(
    onClick: () -> Unit,
    isEnabled: Boolean
) {
    IconButton(
        onClick = onClick,
        colors = IconButtonColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
            disabledContainerColor = Color.Transparent,
            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                .copy(alpha = 0.38f)
        ),
        enabled = isEnabled,
        shapes = IconButtonShapes(
            shape = MaterialTheme.shapes.extraSmall,
            pressedShape = MaterialTheme.shapes.medium
        )
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_next_lvl_24),
            contentDescription = stringResource(R.string.btn_cd_next_lvl)
        )
    }
}