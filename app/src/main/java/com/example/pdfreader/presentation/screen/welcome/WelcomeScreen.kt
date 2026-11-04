package com.example.pdfreader.presentation.screen.welcome

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pdfreader.R
import kotlinx.coroutines.launch

private val Cream = Color(0xFFFFF4E2)
private val DarkBrown = Color(0xFF2B1A12)
private val MutedBrown = Color(0xFF79675A)
private val Gold = Color(0xFFD9B77A)

@Composable
fun WelcomeScreen(
    onGetStarted: () -> Unit, modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState(
        initialPage = 0, pageCount = { 3 })
    val scope = rememberCoroutineScope()

    HorizontalPager(
        state = pagerState, modifier = modifier.fillMaxSize()
    ) { page ->
        when (page) {
            0 -> LibraryPage(
                onSkip = onGetStarted, onNext = {
                    scope.launch {
                        pagerState.animateScrollToPage(1)
                    }
                })

            1 -> ImportPdfPage(
                onSkip = onGetStarted, onNext = {
                    scope.launch {
                        pagerState.animateScrollToPage(2)
                    }
                })

            2 -> AiReaderPage(
                onSkip = onGetStarted, onGetStarted = onGetStarted
            )
        }
    }
}

@Composable
private fun SkipButton(
    onClick: () -> Unit, dark: Boolean
) {
    Text(
        text = "Skip", color = if (dark) DarkBrown else Cream, modifier = Modifier
            .clickable(
                role = Role.Button, onClick = onClick
            )
            .padding(8.dp)
    )
}

@Composable
private fun LibraryPage(
    onSkip: () -> Unit, onNext: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Background image
        Image(
            painter = painterResource(R.drawable.onboarding_library),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = 24.dp, vertical = 16.dp
                ), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                horizontalArrangement = Arrangement.End,

                ) {
                SkipButton(onClick = onSkip, dark = true)
            }

            Text(
                text = "Welcome to",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = DarkBrown
            )

            Text(
                text = "BookReader",
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = DarkBrown
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Read, Learn and Explore with a\nBeautiful Reading Experience",
                fontSize = 15.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center,
                color = MutedBrown
            )

            Spacer(Modifier.weight(1f))

            Text(
                text = "Your Personal Library",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = DarkBrown,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Read PDFs from your device or explore our collection, all in one place.",
                fontSize = 15.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center,
                color = DarkBrown
            )

            Spacer(Modifier.height(20.dp))

            PageIndicators(selectedPage = 0, dark = true)

            Spacer(Modifier.height(24.dp))

            PrimaryButton(
                text = "Next", onClick = onNext, dark = true
            )

            Spacer(Modifier.height(12.dp))
        }
    }
}


@Composable
private fun ImportPdfPage(
    onSkip: () -> Unit, onNext: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Background image
        Image(
            painter = painterResource(R.drawable.onboarding_import_pdf),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = 24.dp, vertical = 16.dp
                ), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                horizontalArrangement = Arrangement.End,

                ) {
                SkipButton(onClick = onSkip, dark = true)
            }

            Spacer(Modifier.weight(1f))

            Text(
                text = "Import Your PDF",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = DarkBrown,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Choose any PDF from your device and read it like a real book with smooth page turns.",
                fontSize = 15.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center,
                color = DarkBrown
            )

            Spacer(Modifier.height(20.dp))

            PageIndicators(selectedPage = 1, dark = true)

            Spacer(Modifier.height(24.dp))

            PrimaryButton(
                text = "Next", onClick = onNext, dark = true
            )

            Spacer(Modifier.height(12.dp))
        }
    }
}


@Composable
private fun AiReaderPage(
    onSkip: () -> Unit, onGetStarted: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Background image
        Image(
            painter = painterResource(R.drawable.onboarding_ai),
            contentDescription = "Vintage books and a glowing light bulb",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = 24.dp, vertical = 16.dp
                ), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                horizontalArrangement = Arrangement.End,

                ) {
                SkipButton(onClick = onSkip, dark = false)
            }

            Spacer(Modifier.weight(1f))

            Text(
                text = "Learn with AI",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = DarkBrown,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Get explanations, summaries and answers from your PDF with our integrated AI reader.",
                fontSize = 15.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center,
                color = DarkBrown
            )

            Spacer(Modifier.height(20.dp))

            PageIndicators(selectedPage = 2, dark = true)

            Spacer(Modifier.height(24.dp))

            PrimaryButton(
                text = "Get Started", onClick = onGetStarted, dark = true
            )

            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun PageIndicators(
    selectedPage: Int, dark: Boolean
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(3) { index ->
            Box(
                modifier = Modifier
                    .width(
                        if (index == selectedPage) 24.dp else 9.dp
                    )
                    .height(9.dp)
                    .background(
                        color = when {
                            index == selectedPage && dark -> DarkBrown
                            index == selectedPage -> Gold
                            dark -> Color(0xFFC6B8A7)
                            else -> Color(0xFF78675B)
                        }, shape = CircleShape
                    )
            )
        }
    }
}

@Composable
private fun PrimaryButton(
    text: String, onClick: () -> Unit, dark: Boolean
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(30.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (dark) DarkBrown else Cream,
            contentColor = if (dark) Cream else DarkBrown
        )
    ) {
        Text(
            text = text, fontSize = 17.sp, fontWeight = FontWeight.Medium
        )

        Spacer(Modifier.width(12.dp))

        Text(text = "→", fontSize = 23.sp)
    }
}

@Preview(
    name = "BookReader Welcome", showBackground = true, showSystemUi = true
)
@Composable
private fun WelcomeScreenPreview() {
    MaterialTheme {
        WelcomeScreen(onGetStarted = {})
    }
}
