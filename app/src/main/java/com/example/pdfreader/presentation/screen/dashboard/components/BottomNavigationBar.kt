package com.example.pdfreader.presentation.screen.dashboard.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ----------------------------------------------------
// COLORS
// ----------------------------------------------------

private val DarkBrown = Color(0xFF351706)
private val Brown = Color(0xFF704323)
private val LightCream = Color(0xFFF5EBDD)

// ----------------------------------------------------
// BOTTOM NAVIGATION TABS
// ----------------------------------------------------

enum class BottomTab(val title: String) {
    Home("Home"), Library("Library"), Bookstore("Bookstore"), Profile("Profile")
}

// ----------------------------------------------------
// CUSTOM CENTER BUMP SHAPE
// ----------------------------------------------------

private class CenterBumpShape : Shape {

    override fun createOutline(
        size: Size, layoutDirection: LayoutDirection, density: Density
    ): Outline {

        val width = size.width
        val height = size.height

        val corner = with(density) { 14.dp.toPx() }
        val bumpWidth = with(density) { 140.dp.toPx() }
        val bumpHeight = with(density) { 38.dp.toPx() }

        val center = width / 2f
        val bumpStart = center - bumpWidth / 2f
        val bumpEnd = center + bumpWidth / 2f
        val top = bumpHeight

        val path = Path().apply {

            // Start from top-left
            moveTo(corner, top)
            lineTo(bumpStart, top)

            // Left side of center curve
            cubicTo(
                bumpStart + bumpWidth * 0.18f, top, center - bumpWidth * 0.30f, 0f, center, 0f
            )

            // Right side of center curve
            cubicTo(
                center + bumpWidth * 0.30f, 0f, bumpEnd - bumpWidth * 0.18f, top, bumpEnd, top
            )

            lineTo(width - corner, top)

            // Top-right corner
            quadraticTo(
                width, top, width, top + corner
            )

            lineTo(width, height - corner)

            // Bottom-right corner
            quadraticTo(
                width, height, width - corner, height
            )

            lineTo(corner, height)

            // Bottom-left corner
            quadraticTo(
                0f, height, 0f, height - corner
            )

            lineTo(0f, top + corner)

            // Top-left corner
            quadraticTo(
                0f, top, corner, top
            )

            close()
        }

        return Outline.Generic(path)
    }
}

// ----------------------------------------------------
// BOTTOM NAVIGATION BAR
// ----------------------------------------------------

@Composable
fun BottomNavigationBar(
    selectedTab: BottomTab,
    onTabSelected: (BottomTab) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(110.dp)
    ) {

        // White navigation bar
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.BottomCenter),
            color = Color.White,
            shadowElevation = 10.dp,
            shape = CenterBumpShape()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        top = 38.dp, bottom = 8.dp
                    ), verticalAlignment = Alignment.CenterVertically
            ) {

                // HOME
                BottomTabItem(
                    icon = Icons.Default.Home,
                    title = BottomTab.Home.title,
                    selected = selectedTab == BottomTab.Home,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        onTabSelected(BottomTab.Home)
                    })

                // LIBRARY
                BottomTabItem(
                    icon = Icons.Default.LibraryBooks,
                    title = BottomTab.Library.title,
                    selected = selectedTab == BottomTab.Library,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        onTabSelected(BottomTab.Library)
                    })

                // CENTER BUTTON SPACE
                Spacer(
                    modifier = Modifier.weight(1f)
                )

                // BOOKMARKS
                BottomTabItem(
                    icon = Icons.Default.Bookmarks,
                    title = BottomTab.Bookstore.title,
                    selected = selectedTab == BottomTab.Bookstore,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        onTabSelected(BottomTab.Bookstore)
                    })

                // PROFILE
                BottomTabItem(
                    icon = Icons.Default.Person,
                    title = BottomTab.Profile.title,
                    selected = selectedTab == BottomTab.Profile,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        onTabSelected(BottomTab.Profile)
                    })
            }
        }

        // CENTER ADD PDF BUTTON
        FloatingActionButton(
            onClick = onAddClick,
            modifier = Modifier
                .padding(top = 12.dp)
                .size(70.dp)
                .align(Alignment.TopCenter),
            shape = CircleShape,
            containerColor = LightCream,
            contentColor = DarkBrown,
            elevation = FloatingActionButtonDefaults.elevation(
                defaultElevation = 0.dp, pressedElevation = 2.dp
            )
        ) {

            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Import PDF",
                modifier = Modifier.size(38.dp)
            )
        }
    }
}

// ----------------------------------------------------
// INDIVIDUAL NAVIGATION ITEM
// ----------------------------------------------------

@Composable
private fun BottomTabItem(
    icon: ImageVector,
    title: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Column(
        modifier = modifier
            .fillMaxHeight()
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Icon(
            imageVector = icon, contentDescription = title, tint = if (selected) {
                DarkBrown
            } else {
                Brown.copy(alpha = 0.45f)
            }, modifier = Modifier.size(25.dp)
        )

        Spacer(
            modifier = Modifier.height(2.dp)
        )

        Text(
            text = title, fontSize = 11.sp, fontWeight = if (selected) {
                FontWeight.SemiBold
            } else {
                FontWeight.Normal
            }, color = if (selected) {
                DarkBrown
            } else {
                Brown.copy(alpha = 0.75f)
            }
        )
    }
}

// ----------------------------------------------------
// PREVIEW
// ----------------------------------------------------

@Preview(
    showBackground = true, widthDp = 400, heightDp = 180
)
@Composable
private fun BottomNavigationBarInteractivePreview() {

    var selectedTab by remember {
        mutableStateOf(BottomTab.Home)
    }

    MaterialTheme {

        BottomNavigationBar(
            selectedTab = selectedTab,
            onTabSelected = { selectedTab = it },
            onAddClick = {})
    }
}
