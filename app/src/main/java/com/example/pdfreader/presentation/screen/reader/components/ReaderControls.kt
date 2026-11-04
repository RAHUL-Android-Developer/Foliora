package com.example.pdfreader.presentation.screen.reader.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ReaderControls(
    currentPage: Int,
    pageCount: Int,
    showPageNumber: Boolean,
    onPageChange: (Int) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onContentsClick: () -> Unit,
    onSettingsClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color(0xFF202326),
                CircleShape
            )
            .padding(
                horizontal = 50.dp,
                vertical = 12.dp
            )
    ) {

        if (showPageNumber && pageCount > 0) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Slider(
                    value = currentPage
                        .coerceIn(1, pageCount)
                        .toFloat(),
                    onValueChange = {
                        onPageChange(it.toInt().coerceIn(1, pageCount))
                    },
                    valueRange = 1f..pageCount.toFloat(),
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = Color.White,
                        activeTrackColor = Color.White,
                        inactiveTrackColor = Color.Gray
                    )
                )

                Text(
                    text = "$currentPage / $pageCount",
                    color = Color.White,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            MenuControl(
                Icons.Default.MenuBook,
                "Contents",
                onContentsClick
            )

            NavigationControl(
                Icons.Default.ChevronLeft,
                "Previous",
                currentPage > 1,
                onPrevious
            )

            NavigationControl(
                Icons.Default.ChevronRight,
                "Next",
                currentPage < pageCount,
                onNext
            )

            MenuControl(
                Icons.Default.Settings,
                "Settings",
                onSettingsClick
            )
        }
    }
}

@Composable
private fun NavigationControl(
    icon: ImageVector,
    label: String,
    enabled: Boolean,
    onClick: () -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(
                enabled = enabled,
                onClick = onClick
            )
            .padding(4.dp)
    ) {

        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (enabled) Color.White else Color.Gray,
            modifier = Modifier
                .size(38.dp)
                .background(
                    Color(0xFF292D30),
                    CircleShape
                )
                .padding(8.dp)
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = label,
            color = Color.White,
            fontSize = 10.sp
        )
    }
}

@Composable
private fun MenuControl(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(4.dp)
    ) {

        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = Color.White,
            modifier = Modifier
                .size(38.dp)
                .background(
                    Color(0xFF292D30),
                    CircleShape
                )
                .padding(9.dp)
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text = label,
            color = Color.White,
            fontSize = 10.sp
        )
    }
}