package app.mardsoul.hexbintrain

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.mardsoul.hexbintrain.domain.settings.ThemeRepo
import app.mardsoul.hexbintrain.navigation.AppNavHost
import app.mardsoul.hexbintrain.presentation.theme.AppTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var themeRepo: ThemeRepo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            val isDarkTheme by themeRepo.isDarkTheme.collectAsStateWithLifecycle(null)

            isDarkTheme?.let {
                AppTheme(
                    darkTheme = it
                ) {
                    AppNavHost(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.background)
                            .systemBarsPadding(),
                        themeRepo = themeRepo
                    )
                }
            }
        }
    }
}