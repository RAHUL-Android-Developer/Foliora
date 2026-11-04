package com.example.pdfreader.presentation.screen.profile

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

private val DarkBrown = Color(0xFF351706)
private val Brown = Color(0xFF704323)
private val Cream = Color(0xFFFFF8EC)
private val LightCream = Color(0xFFF5EBDD)

@Composable
fun ProfileScreen(
    name: String?,
    email: String?,
    photoUrl: String?,
    stats: ReadingStats = ReadingStats(),
    isLoggingOut: Boolean = false,
    onLogoutClick: () -> Unit,
    onSettingsClick: () -> Unit = {},
    onPersonalInfoClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onAppearanceClick: () -> Unit = {},
    onStorageClick: () -> Unit = {},
    onPrivacyClick: () -> Unit = {},
    onHelpClick: () -> Unit = {}
) {

    // Logout confirmation state
    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    Scaffold(
        containerColor = Cream
    ) { _ ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = "My Profile",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkBrown
                )

                IconButton(
                    onClick = onSettingsClick, modifier = Modifier.align(Alignment.CenterEnd)
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = DarkBrown
                    )
                }
            }

            // ----------------------------------------
            // USER PROFILE CARD
            // ----------------------------------------

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = Color.White
            ) {

                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(LightCream),
                        contentAlignment = Alignment.Center
                    ) {

                        if (!photoUrl.isNullOrBlank()) {

                            AsyncImage(
                                model = photoUrl,
                                contentDescription = "Profile photo",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                            )

                        } else {

                            Text(
                                text = name?.firstOrNull()?.uppercase() ?: "U",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkBrown
                            )
                        }
                    }

                    Spacer(Modifier.width(16.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = name ?: "Reader",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkBrown
                        )

                        Spacer(Modifier.height(4.dp))

                        Text(
                            text = email ?: "No email available", fontSize = 13.sp, color = Brown
                        )

                        Spacer(Modifier.height(7.dp))

                        Surface(
                            color = LightCream, shape = RoundedCornerShape(20.dp)
                        ) {

                            Text(
                                text = "Google Account", modifier = Modifier.padding(
                                    horizontal = 10.dp, vertical = 5.dp
                                ), fontSize = 11.sp, color = Brown, fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // ----------------------------------------
            // READING JOURNEY
            // ----------------------------------------

            Text(
                text = "Your Reading Journey",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = DarkBrown
            )

            Spacer(Modifier.height(14.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                StatCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.AccessTime,
                    value = formatReadingTime(stats.totalMinutes),
                    label = "Reading Time"
                )

                StatCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.MenuBook,
                    value = stats.booksCompleted.toString(),
                    label = "Books Completed"
                )
            }

            Spacer(Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                StatCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.LocalFireDepartment,
                    value = "${stats.currentStreak} days",
                    label = "Reading Streak"
                )

                StatCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.Bookmark,
                    value = stats.pagesRead.toString(),
                    label = "Pages Read"
                )
            }

            Spacer(Modifier.height(26.dp))

            // ----------------------------------------
            // READING ACTIVITY
            // ----------------------------------------

            Text(
                text = "Reading Activity",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = DarkBrown
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Your reading time over the last 7 days", fontSize = 13.sp, color = Brown
            )

            Spacer(Modifier.height(16.dp))

            WeeklyActivityChart(
                weeklyMinutes = stats.weeklyMinutes
            )

            Spacer(Modifier.height(28.dp))

            // ----------------------------------------
            // ACCOUNT & PREFERENCES
            // ----------------------------------------

            Text(
                text = "Account & Preferences",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = DarkBrown
            )

            Spacer(Modifier.height(12.dp))

            Surface(
                color = Color.White,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {

                Column {

                    ProfileMenuItem(
                        icon = Icons.Default.Person,
                        title = "Personal Information",
                        onClick = onPersonalInfoClick
                    )

                    ProfileMenuItem(
                        icon = Icons.Default.Notifications,
                        title = "Notifications",
                        onClick = onNotificationsClick
                    )

                    ProfileMenuItem(
                        icon = Icons.Default.Palette,
                        title = "Appearance",
                        onClick = onAppearanceClick
                    )

                    ProfileMenuItem(
                        icon = Icons.Default.Storage,
                        title = "Storage & Downloads",
                        onClick = onStorageClick
                    )

                    ProfileMenuItem(
                        icon = Icons.Default.Security,
                        title = "Privacy & Security",
                        onClick = onPrivacyClick
                    )

                    ProfileMenuItem(
                        icon = Icons.Default.HelpOutline,
                        title = "Help & Support",
                        onClick = onHelpClick
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // ----------------------------------------
            // LOGOUT BUTTON
            // ----------------------------------------

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        enabled = !isLoggingOut, onClick = {
                            showLogoutDialog = true
                        }), color = Color(0xFFFFE8E5), shape = RoundedCornerShape(16.dp)
            ) {

                Row(
                    modifier = Modifier.padding(17.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    if (isLoggingOut) {

                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = Color(0xFFB3261E),
                            strokeWidth = 2.dp
                        )

                    } else {

                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = null,
                            tint = Color(0xFFB3261E)
                        )
                    }

                    Spacer(Modifier.width(10.dp))

                    Text(
                        text = if (isLoggingOut) {
                            "Logging out..."
                        } else {
                            "Logout"
                        }, color = Color(0xFFB3261E), fontWeight = FontWeight.Bold, fontSize = 15.sp
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            // ----------------------------------------
            // APP VERSION
            // ----------------------------------------

            Text(
                text = "BookReader • Version 1.0.0",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                color = Brown.copy(alpha = 0.7f),
                fontSize = 12.sp
            )
        }
    }

    // ----------------------------------------
    // LOGOUT CONFIRMATION DIALOG
    // ----------------------------------------

    if (showLogoutDialog) {

        AlertDialog(
            onDismissRequest = {
                if (!isLoggingOut) showLogoutDialog = false
            },

            icon = {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = null,
                    tint = Color(0xFFB3261E),
                    modifier = Modifier.size(32.dp)
                )
            },

            title = {
                Text(
                    text = "Logout? / लॉगआउट करें?", fontWeight = FontWeight.Bold, color = DarkBrown
                )
            },

            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

                    Surface(
                        color = Color(0xFFFFE8E5), shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Warning: Your reading progress, stats and saved " + "settings on this device may be deleted if you logout. " + "Please think before you continue.",
                                color = Color(0xFF8C1D18),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "चेतावनी: लॉगआउट करने पर इस डिवाइस से आपकी रीडिंग " + "प्रोग्रेस, स्टैट्स और सेटिंग्स डिलीट हो सकती हैं। " + "आगे बढ़ने से पहले एक बार सोच लें।",
                                color = Color(0xFF8C1D18),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Text(
                        text = "Are you sure you want to logout?\nक्या आप सच में लॉगआउट करना चाहते हैं?",
                        color = Brown,
                        fontSize = 14.sp
                    )
                }
            },

            confirmButton = {
                TextButton(
                    enabled = !isLoggingOut, onClick = {
                        showLogoutDialog = false
                        onLogoutClick()
                    }) {
                    Text(
                        text = "Yes, Logout / हाँ, लॉगआउट",
                        color = Color(0xFFB3261E),
                        fontWeight = FontWeight.Bold
                    )
                }
            },

            dismissButton = {
                TextButton(
                    enabled = !isLoggingOut, onClick = { showLogoutDialog = false }) {
                    Text(text = "Cancel / रद्द करें", color = Brown)
                }
            },

            containerColor = Cream, shape = RoundedCornerShape(24.dp)
        )
    }
}

// ----------------------------------------------------
// STAT CARD
// ----------------------------------------------------

@Composable
private fun StatCard(
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String
) {

    Surface(
        modifier = modifier, shape = RoundedCornerShape(18.dp), color = Color.White
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Brown,
                modifier = Modifier.size(23.dp)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = value, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = DarkBrown
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = label, fontSize = 12.sp, color = Brown
            )
        }
    }
}

// ----------------------------------------------------
// WEEKLY ACTIVITY CHART
// ----------------------------------------------------

@Composable
private fun WeeklyActivityChart(
    weeklyMinutes: List<Int>
) {

    val days = listOf(
        "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"
    )

    val maxMinutes = (weeklyMinutes.maxOrNull() ?: 0).coerceAtLeast(60)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(135.dp)
            .background(
                Color.White, RoundedCornerShape(18.dp)
            )
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Bottom
    ) {

        days.forEachIndexed { index, day ->

            val minutes = weeklyMinutes.getOrElse(index) { 0 }.coerceAtLeast(0)

            val barHeight = (minutes.toFloat() / maxMinutes * 75f).coerceAtLeast(
                if (minutes > 0) 5f else 3f
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier.fillMaxHeight()
            ) {

                Box(
                    modifier = Modifier
                        .width(19.dp)
                        .height(barHeight.dp)
                        .background(
                            color = if (minutes > 0) {
                                Brown
                            } else {
                                LightCream
                            }, shape = RoundedCornerShape(
                                topStart = 6.dp, topEnd = 6.dp
                            )
                        )
                )

                Spacer(Modifier.height(7.dp))

                Text(
                    text = day, fontSize = 10.sp, color = Brown
                )
            }
        }
    }
}

// ----------------------------------------------------
// PROFILE MENU ITEM
// ----------------------------------------------------

@Composable
private fun ProfileMenuItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(
                horizontal = 16.dp, vertical = 17.dp
            ), verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Brown,
            modifier = Modifier.size(22.dp)
        )

        Spacer(Modifier.width(14.dp))

        Text(
            text = title, modifier = Modifier.weight(1f), fontSize = 14.sp, color = DarkBrown
        )

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = Brown.copy(alpha = 0.6f)
        )
    }
}

// ----------------------------------------------------
// FORMAT READING TIME
// ----------------------------------------------------

private fun formatReadingTime(minutes: Int): String {

    val safeMinutes = minutes.coerceAtLeast(0)
    val hours = safeMinutes / 60
    val remainingMinutes = safeMinutes % 60

    return if (hours > 0) {
        "${hours}h ${remainingMinutes}m"
    } else {
        "${remainingMinutes}m"
    }
}

// ----------------------------------------------------
// PREVIEW
// ----------------------------------------------------

@Preview(
    showBackground = true, showSystemUi = true
)
@Composable
private fun ProfileScreenPreview() {

    MaterialTheme {

        ProfileScreen(
            name = "Rahul Kumar",
            email = "rahul@example.com",
            photoUrl = null,
            stats = ReadingStats(
                totalMinutes = 325,
                booksCompleted = 8,
                currentStreak = 5,
                pagesRead = 1250,
                weeklyMinutes = listOf(
                    30, 45, 60, 25, 80, 50, 35
                )
            ),
            isLoggingOut = false,
            onLogoutClick = {})
    }
}
