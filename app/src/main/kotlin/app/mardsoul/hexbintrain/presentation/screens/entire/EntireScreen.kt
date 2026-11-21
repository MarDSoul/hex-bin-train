package app.mardsoul.hexbintrain.presentation.screens.entire

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import app.mardsoul.hexbintrain.navigation.Navigator
import app.mardsoul.hexbintrain.presentation.components.mockToast

@Composable
fun EntireScreen(
    navigator: Navigator,
    closeApp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    Column(
        modifier = modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Entire Screen")
        Button(
            onClick = { navigator.navigateToWarmUp() }
        ) {
            Text(text = "WarmUp")
        }
        Button(
            onClick = { navigator.navigateToLevel() }
        ) {
            Text(text = "Start")
        }
        Button(
            onClick = { context.mockToast() }
        ) {
            Text("Select Level")
        }
        Button(
            onClick = { navigator.navigateToStatistic() }
        ) {
            Text("Statistic")
        }
        Button(
            onClick = { navigator.navigateToAbout() }
        ) {
            Text("About")
        }
        Button(
            onClick = closeApp
        ) {
            Text("Exit")
        }
    }
}