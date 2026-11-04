package com.example.pdfreader.presentation.screen.splash

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.pdfreader.R


@Composable
fun SplashScreen(
    viewModel: SplashViewModel,
    onNavigateToWelcome: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState) {
        when (uiState) {
            SplashUiState.NavigateToWelcome -> {
                onNavigateToWelcome()
            }

            SplashUiState.NavigateToHome -> {
                onNavigateToHome()
            }

            SplashUiState.NavigateToLogin -> {
                onNavigateToLogin()
            }

            SplashUiState.Loading,
            is SplashUiState.Error -> Unit
        }
    }

    SplashScreenContent(
        uiState = uiState,
        modifier = modifier
    )
}


@Composable
private fun SplashScreenContent(
    uiState: SplashUiState, modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(
        label = "splash_animation"
    )

    val scale by infiniteTransition.animateFloat(
        initialValue = 0.9f, targetValue = 1.1f, animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1000, easing = FastOutSlowInEasing
            ), repeatMode = RepeatMode.Reverse
        ), label = "logo_scale"
    )

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Background image
        Image(
            painter = painterResource(id = R.drawable.screen_splash),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Splash content
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Book Reader",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                fontFamily = FontFamily.Serif
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Read PDFs Like Real Books",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.LightGray,
                fontFamily = FontFamily.Serif
            )

            Spacer(modifier = Modifier.height(16.dp))

            Image(
                painter = painterResource(id = R.drawable.img),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth(),
                contentScale = ContentScale.Fit,
                colorFilter = ColorFilter.tint(Color.White)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "DISCOVER  ·  READ  ·  LEARN  ·  ENJOY",
                style = MaterialTheme.typography.labelMedium,
                color = Color.LightGray,
                fontFamily = FontFamily.Serif
            )

            Spacer(modifier = Modifier.height(24.dp))

            when (uiState) {
                SplashUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.size(28.dp),
                        color = Color.White,
                        strokeWidth = 3.dp
                    )
                }

                is SplashUiState.Error -> {
                    Text(
                        text = uiState.message,
                        color = Color.White,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                else -> Unit
            }
        }
    }
}

@Preview(
    name = "PDF Reader Splash", showBackground = true, showSystemUi = true
)
@Composable
private fun SplashScreenPreview() {
    MaterialTheme {
        SplashScreenContent(
            uiState = SplashUiState.Loading
        )
    }
}
