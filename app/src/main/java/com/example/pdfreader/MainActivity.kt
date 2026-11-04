package com.example.pdfreader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.pdfreader.presentation.navigation.AppNavGraph
import com.example.pdfreader.presentation.screen.pagecurl.screens.BackPagePageCurlScreen
import com.example.pdfreader.presentation.screen.pagecurl.screens.Example
import com.example.pdfreader.presentation.screen.pagecurl.screens.InteractionConfigInPageCurlScreen
import com.example.pdfreader.presentation.screen.pagecurl.screens.PagingPageCurlScreen
import com.example.pdfreader.presentation.screen.pagecurl.screens.RootScreen
import com.example.pdfreader.presentation.screen.pagecurl.screens.SettingsPageCurlScreen
import com.example.pdfreader.presentation.screen.pagecurl.screens.ShadowInPageCurlScreen
import com.example.pdfreader.presentation.screen.pagecurl.screens.SimplePageCurlScreen
import com.example.pdfreader.presentation.screen.pagecurl.screens.StateInPageCurlScreen
import com.example.pdfreader.presentation.screen.splash.SplashViewModel
import com.example.pdfreader.presentation.ui.theme.PdfReaderTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                Color.Transparent.toArgb(),
                Color.Transparent.toArgb()
            ),
            navigationBarStyle = SystemBarStyle.light(
                Color.Transparent.toArgb(),
                Color.Transparent.toArgb()
            )
        )

        setContent {
            PdfReaderTheme {
                var example by rememberSaveable { mutableStateOf<Example?>(null) }

                AppNavGraph()

//                Surface(color = MaterialTheme.colorScheme.background) {
//                    Crossfade(
//                        targetState = example,
//                        Modifier.safeDrawingPadding(),
//                        label = "Crossfade"
//                    ) { selected ->
//                        when (selected) {
//                            null -> RootScreen(onExampleClick = { example = it })
//                            Example.SimplePageCurl -> SimplePageCurlScreen()
//                            Example.PagingPageCurl -> PagingPageCurlScreen()
//                            Example.SettingsPageCurl -> SettingsPageCurlScreen()
//                            Example.StateInPageCurl -> StateInPageCurlScreen()
//                            Example.InteractionConfigInPageCurl -> InteractionConfigInPageCurlScreen()
//                            Example.ShadowPageCurl -> ShadowInPageCurlScreen()
//                            Example.BackPagePageCurl -> BackPagePageCurlScreen()
//                        }
//                    }
//                }
            }

        }
    }
}
