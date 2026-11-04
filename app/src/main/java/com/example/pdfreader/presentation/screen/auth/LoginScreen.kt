package com.example.pdfreader.presentation.screen.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pdfreader.R

private val DarkBrown = Color(0xFF351706)
private val Brown = Color(0xFF704323)
private val Gold = Color(0xFFD2A36C)

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    onGoogleLogin: () -> Unit = {},
    onTermsClick: () -> Unit = {},
    onPrivacyClick: () -> Unit = {}
) {
    BoxWithConstraints(
        modifier = modifier.fillMaxSize()
    ) {
        val screenHeight = maxHeight

        // Background
        Image(
            painter = painterResource(R.drawable.login_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Background overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0x22FFF1D8), Color.Transparent, Color(0x44FFF0D9)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(
                modifier = Modifier.height(screenHeight * 0.28f)
            )

            // App Name
            Text(
                text = "BookReader",
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = DarkBrown,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = "Read PDFs Like Real Books",
                fontSize = 18.sp,
                fontWeight = FontWeight.W400,
                color = Brown,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Decorative Divider
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .width(85.dp)
                        .height(1.5.dp)
                        .background(Gold)
                )

                Icon(
                    imageVector = Icons.Default.MenuBook,
                    contentDescription = null,
                    tint = Gold,
                    modifier = Modifier
                        .padding(horizontal = 14.dp)
                        .size(34.dp)
                )

                Box(
                    modifier = Modifier
                        .width(85.dp)
                        .height(1.5.dp)
                        .background(Gold)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Your Personal Reading Companion\nAnywhere, Anytime",
                fontSize = 14.sp,
                lineHeight = 26.sp,
                color = Color(0xFF756252),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.weight(1f))

            // Google Login Button
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .shadow(
                        elevation = 8.dp, shape = RoundedCornerShape(50.dp)
                    )
                    .clickable(enabled = !isLoading) {
                        onGoogleLogin()
                    }, shape = RoundedCornerShape(50.dp), color = Color(0xFFFFFEFC)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 22.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp), strokeWidth = 2.dp, color = DarkBrown
                        )
                    } else {
                        Image(
                            painter = painterResource(R.drawable.google_img),
                            contentDescription = "Google",
                            modifier = Modifier.size(30.dp)
                        )

                        Spacer(Modifier.width(14.dp))

                        Text(
                            text = "Continue with Google",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )

                        Spacer(Modifier.width(14.dp))

                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = "Continue",
                            tint = Color.Black,
                            modifier = Modifier.size(23.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "By continuing, you agree to our",
                fontSize = 14.sp,
                color = Color(0xFF756252),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(2.dp))

            val legalText = buildAnnotatedString {

                append("Terms of Service")
                addLink(
                    LinkAnnotation.Clickable(
                        tag = "terms", linkInteractionListener = {
                            onTermsClick()
                        }), start = 0, end = length
                )

                append(" and ")

                val privacyStart = length
                append("Privacy Policy")

                addLink(
                    LinkAnnotation.Clickable(
                        tag = "privacy", linkInteractionListener = {
                            onPrivacyClick()
                        }), start = privacyStart, end = length
                )

                addStyle(
                    SpanStyle(
                        color = Color(0xFF78340F),
                        fontWeight = FontWeight.SemiBold,
                        textDecoration = TextDecoration.Underline
                    ), start = 0, end = "Terms of Service".length
                )

                addStyle(
                    SpanStyle(
                        color = Color(0xFF78340F),
                        fontWeight = FontWeight.SemiBold,
                        textDecoration = TextDecoration.Underline
                    ), start = privacyStart, end = length
                )
            }

            Text(
                text = legalText,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 32.dp)
            )

        }
    }
}

@Preview(
    name = "BookReader Login",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=393dp,height=852dp,dpi=440"
)
@Composable
fun LoginScreenPreview() {
    MaterialTheme {
        LoginScreen()
    }
}
