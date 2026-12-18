package app.mardsoul.hexbintrain.presentation.screens.game.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import app.mardsoul.hexbintrain.R

@Composable
fun ButtonOk(
    submit: () -> Unit,
    isSubmitEnabled: Boolean,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = submit,
        modifier = modifier,
        enabled = isSubmitEnabled,
        shape = MaterialTheme.shapes.small
    ) {
        Column {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.ic_ok_24),
                contentDescription = null
            )
            Text(stringResource(R.string.btn_ok))
        }
    }
}

@Composable
fun ButtonCancel(
    cancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = cancel,
        modifier = modifier,
        shape = MaterialTheme.shapes.small
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_cancel_24),
            contentDescription = null
        )
    }
}