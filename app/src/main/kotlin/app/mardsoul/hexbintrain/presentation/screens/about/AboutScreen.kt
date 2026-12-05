package app.mardsoul.hexbintrain.presentation.screens.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import app.mardsoul.hexbintrain.presentation.screens.about.components.ButtonsLayout
import app.mardsoul.hexbintrain.presentation.screens.about.components.DescriptionLayout
import app.mardsoul.hexbintrain.presentation.screens.about.components.OverviewLayout
import app.mardsoul.hexbintrain.presentation.screens.about.components.SupportButton
import app.mardsoul.hexbintrain.presentation.theme.appDimensions
import app.mardsoul.hexbintrain.presentation.theme.isLandscape

@Composable
fun AboutScreen(
    modifier: Modifier = Modifier
) {
    val uriHandler = LocalUriHandler.current

    if (isLandscape) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(appDimensions.dp_12),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(appDimensions.dp_12)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.SpaceAround,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    OverviewLayout()
                }

                VerticalDivider(
                    thickness = appDimensions.dp_1,
                    color = MaterialTheme.colorScheme.outline
                )

                Column(
                    modifier = Modifier
                        .weight(2f)
                        .fillMaxHeight()
                ) {
                    DescriptionLayout(Modifier.fillMaxWidth())
                    ButtonsLayout(
                        uriHandler = uriHandler,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            SupportButton(
                uriHandler = uriHandler,
                modifier = Modifier.fillMaxWidth(0.5f)
            )
        }
    } else {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(appDimensions.dp_12),
            verticalArrangement = Arrangement.spacedBy(appDimensions.dp_12),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OverviewLayout()

            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(0.8f),
                thickness = appDimensions.dp_1,
                color = MaterialTheme.colorScheme.outline
            )

            DescriptionLayout(Modifier.fillMaxWidth())

            ButtonsLayout(
                uriHandler = uriHandler,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.weight(1f))

            SupportButton(
                uriHandler = uriHandler,
                modifier = Modifier.fillMaxWidth(0.8f)
            )
        }
    }
}