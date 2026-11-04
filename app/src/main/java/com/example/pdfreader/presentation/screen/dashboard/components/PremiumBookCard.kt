package com.example.pdfreader.presentation.screen.dashboard.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pdfreader.domain.model.PdfBook

private val coverColors = listOf(
    listOf(Color(0xFF344E41), Color(0xFF588157)),
    listOf(Color(0xFF493548), Color(0xFF80627A)),
    listOf(Color(0xFF774936), Color(0xFFB07D62)),
    listOf(Color(0xFF355070), Color(0xFF6D91B5)),
    listOf(Color(0xFF6D597A), Color(0xFFB56576)),
    listOf(Color(0xFF606C38), Color(0xFF8A9A5B))
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PremiumBookCard(
    pdf: PdfBook,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    onLongClick: () -> Unit = {}
) {
    val colors = coverColors[
        (pdf.id % coverColors.size).toInt()
    ]

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(15.dp))
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick
            )
            .padding(6.dp)
    ) {

        // Book cover
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(145.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Brush.verticalGradient(colors))
        ) {

            // Book spine
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(7.dp)
                    .background(Color.Black.copy(alpha = 0.15f))
            )

            // Book title
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 10.dp, vertical = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.9f),
                    modifier = Modifier.size(40.dp)
                )

                Spacer(Modifier.height(10.dp))

                Text(
                    text = pdf.name.removeSuffix(".pdf"),
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    lineHeight = 14.sp,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(6.dp))

                Box(
                    modifier = Modifier
                        .width(35.dp)
                        .height(2.dp)
                        .background(Color.White.copy(alpha = 0.7f))
                )
            }
        }

        Spacer(Modifier.height(9.dp))

        // One-line book name
        Text(
            text = pdf.name.removeSuffix(".pdf"),
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF351706),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = formatPdfSize(pdf.fileSize),
            fontSize = 10.sp,
            color = Color(0xFF947D6B),
            maxLines = 1
        )
    }
}