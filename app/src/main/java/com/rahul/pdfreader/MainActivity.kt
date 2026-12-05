package com.rahul.pdfreader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.rahul.pdfreader.presentation.navigation.AppNavGraph
import com.rahul.pdfreader.presentation.screen.pagecurl.screens.Example
import com.rahul.pdfreader.presentation.ui.theme.PdfReaderTheme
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
