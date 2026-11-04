package com.example.pdfreader.presentation.screen.dashboard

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.pdfreader.domain.model.LastRead
import com.example.pdfreader.domain.model.PdfBook
import com.example.pdfreader.presentation.screen.dashboard.components.BottomNavigationBar
import com.example.pdfreader.presentation.screen.dashboard.components.BottomTab
import com.example.pdfreader.presentation.screen.dashboard.components.MyBooksGrid
import com.example.pdfreader.presentation.screen.library.LibraryScreen
import com.example.pdfreader.presentation.screen.profile.ProfileScreen
import com.example.pdfreader.presentation.screen.profile.ReadingStats
import java.io.File

private val DarkBrown = Color(0xFF351706)
private val Brown = Color(0xFF704323)
private val Cream = Color(0xFFFFF8EC)
private val LightCream = Color(0xFFF5EBDD)
private val Gold = Color(0xFFFFE8C4)

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    name: String? = null,
    email: String? = null,
    photoUrl: String? = null,
    isLoggingOut: Boolean = false,
    pdfs: List<PdfBook> = emptyList(),
    lastRead: LastRead? = null,
    stats: ReadingStats = ReadingStats(),
    onLogoutClick: () -> Unit = {},
    onAddPdf: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onSearchClick: () -> Unit = {},
    onPdfClick: (PdfBook) -> Unit = {},
    onDeletePdf: (PdfBook) -> Unit = {},
    onContinueReading: (String) -> Unit = {},
    onLibraryClick: () -> Unit = {},
    onBookstoreClick: () -> Unit = {}
) {
    var selectedTab by rememberSaveable {
        mutableStateOf(BottomTab.Home)
    }

    var selectedFilter by rememberSaveable {
        mutableStateOf("All Books")
    }

    val filters = listOf(
        "All Books", "Recent", "Favorites", "Downloads"
    )

    val validLastRead = remember(lastRead) {
        lastRead?.takeIf { File(it.path).exists() }
    }

    val lastReadTitle = remember(validLastRead, pdfs) {
        validLastRead?.let { last ->
            val raw = pdfs.firstOrNull { it.filePath == last.path }?.name
                ?: File(last.path).nameWithoutExtension
            raw.removeSuffix(".pdf").removeSuffix(".PDF").trim()
        }.orEmpty()
    }

    Scaffold(
        modifier = modifier.fillMaxSize(), containerColor = Cream, bottomBar = {
            BottomNavigationBar(
                selectedTab = selectedTab, onTabSelected = { tab ->
                    selectedTab = tab

                    when (tab) {
                        BottomTab.Home -> Unit
                        BottomTab.Library -> onLibraryClick()
                        BottomTab.Bookstore -> onBookstoreClick()
                        BottomTab.Profile -> onProfileClick()
                    }
                }, onAddClick = onAddPdf
            )
        }) { innerPadding ->

        when (selectedTab) {

            // Home
            BottomTab.Home -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(22.dp)
                ) {

                    // Header
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "BookReader",
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkBrown
                                )
                            }

                            Surface(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clickable {
                                        selectedTab = BottomTab.Profile
                                    }, shape = CircleShape, color = LightCream
                            ) {
                                if (!photoUrl.isNullOrBlank()) {
                                    AsyncImage(
                                        model = photoUrl,
                                        contentDescription = "Profile Photo",
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Crop
                                    )
                                } else {
                                    Box(
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Person,
                                            contentDescription = "Profile",
                                            tint = DarkBrown,
                                            modifier = Modifier.size(26.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Filters
                    item {
                        LazyRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(filters) { filter ->
                                val isSelected = selectedFilter == filter

                                FilterChip(
                                    selected = isSelected,
                                    onClick = {
                                        selectedFilter = filter
                                    },
                                    label = {
                                        Text(
                                            text = filter,
                                            fontSize = 14.sp,
                                            fontWeight = if (isSelected) {
                                                FontWeight.SemiBold
                                            } else {
                                                FontWeight.Normal
                                            }
                                        )
                                    },
                                    modifier = Modifier.height(38.dp),
                                    shape = RoundedCornerShape(15.dp),
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = DarkBrown,
                                        selectedLabelColor = Color.White,
                                        containerColor = Color.White,
                                        labelColor = Brown
                                    ),
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = isSelected,
                                        borderColor = LightCream,
                                        selectedBorderColor = DarkBrown
                                    )
                                )
                            }
                        }
                    }

                    // Continue reading
                    item {
                        SectionTitle("Continue Reading")

                        Spacer(Modifier.height(12.dp))

                        ContinueReadingCard(
                            title = lastReadTitle,
                            page = validLastRead?.page ?: 0,
                            pageCount = validLastRead?.pageCount ?: 0,
                            hasBook = validLastRead != null,
                            onClick = {
                                validLastRead?.let { onContinueReading(it.path) }
                            })
                    }

                    // My books
                    item {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = "My Books",
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkBrown
                            )

                            if (pdfs.size > 6) {
                                Text(
                                    text = "See More",
                                    modifier = Modifier
                                        .clickable {
                                            selectedTab = BottomTab.Library
                                            onLibraryClick()
                                        }
                                        .padding(8.dp),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Brown)
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        val recentBooks = pdfs.sortedByDescending { it.dateAdded }.take(6)

                        MyBooksGrid(
                            pdfs = recentBooks, onPdfClick = onPdfClick
                        )
                    }
                }
            }

            // Library
            BottomTab.Library -> {
                LibraryScreen(
                    modifier = Modifier.padding(innerPadding),
                    pdfs = pdfs,
                    onPdfClick = onPdfClick,
                    onDeletePdf = onDeletePdf
                )
            }

            // Bookmarks
            BottomTab.Bookstore -> {
                PlaceholderTab(
                    modifier = Modifier.padding(innerPadding),
                    title = "Bookmarks",
                    subtitle = "Your saved pages will appear here."
                )
            }

            // Profile
            BottomTab.Profile -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    ProfileScreen(
                        name = name,
                        email = email,
                        photoUrl = photoUrl,
                        stats = stats,
                        isLoggingOut = isLoggingOut,
                        onLogoutClick = onLogoutClick
                    )
                }
            }
        }
    }
}

@Composable
private fun ContinueReadingCard(
    title: String, page: Int, pageCount: Int, hasBook: Boolean, onClick: () -> Unit
) {
    val progress = if (pageCount > 0) (page + 1f) / pageCount else 0f
    val percent = (progress * 100).toInt()

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable(enabled = hasBook, onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        color = DarkBrown,
        shadowElevation = 6.dp
    ) {
        Box(
            modifier = Modifier.background(
                Brush.linearGradient(
                    listOf(Color(0xFF4A2410), Color(0xFF2A1105))
                )
            )
        ) {
            Row(
                modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically
            ) {
                // Cover placeholder
                Box(
                    modifier = Modifier
                        .width(72.dp)
                        .height(98.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0xFFFFEFD3), Color(0xFFE9C894))
                            )
                        ), contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoStories,
                        contentDescription = null,
                        tint = DarkBrown,
                        modifier = Modifier.size(34.dp)
                    )
                }

                Spacer(Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    if (!hasBook) {
                        Text(
                            text = "No book opened yet",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(Modifier.height(5.dp))
                        Text(
                            text = "Import a PDF to start reading",
                            fontSize = 13.sp,
                            color = Color(0xFFE8D7C3)
                        )
                    } else {
                        Text(
                            text = title,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(Modifier.height(4.dp))

                        Text(
                            text = "Page ${page + 1} of $pageCount",
                            fontSize = 12.sp,
                            color = Color(0xFFE8D7C3)
                        )

                        Spacer(Modifier.height(12.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = Gold,
                                trackColor = Color.White.copy(alpha = 0.18f)
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = "$percent%",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Gold
                            )
                        }
                    }
                }

                if (hasBook) {
                    Spacer(Modifier.width(12.dp))
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(Gold),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Continue reading",
                            tint = DarkBrown,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PlaceholderTab(
    modifier: Modifier = Modifier, title: String, subtitle: String
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = title, fontSize = 25.sp, fontWeight = FontWeight.Bold, color = DarkBrown
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = subtitle, color = Brown, fontSize = 14.sp
        )
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = DarkBrown
    )
}

@Preview(showBackground = true)
@Composable
private fun DashboardPreview() {
    MaterialTheme {
        DashboardScreen()
    }
}