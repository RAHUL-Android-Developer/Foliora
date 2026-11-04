package com.example.pdfreader.presentation.screen.addbook

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.InsertDriveFile
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Scanner
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val DarkBrown = Color(0xFF351706)
val Brown = Color(0xFF704323)
val Cream = Color(0xFFFFF8EC)
val LightCream = Color(0xFFF5EBDD)

@Composable
fun AddBookScreen(
    onBackClick: () -> Unit,
    onImportPdf: () -> Unit,
    onBrowseDevice: () -> Unit,
    onAddFromUrl: (String) -> Unit,
    onScanDocument: () -> Unit,
    onExploreLibrary: () -> Unit,
    onCancelImport: () -> Unit = {},
    isImporting: Boolean = false,
    downloadProgress: Float = -1f,
    snackbarHostState: SnackbarHostState? = null
) {
    var showUrlDialog by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = Cream,
        snackbarHost = {
            snackbarHostState?.let { hostState ->
                SnackbarHost(hostState = hostState)
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp)
                .verticalScroll(rememberScrollState())
        ) {

            // Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = DarkBrown
                    )
                }

                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Add Book",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkBrown
                    )
                }

                Spacer(Modifier.size(48.dp))
            }

            Spacer(Modifier.height(12.dp))

            // Import PDF
            AddBookOption(
                icon = Icons.AutoMirrored.Filled.InsertDriveFile,
                title = "Import PDF",
                subtitle = "Choose a PDF from your device",
                iconBackground = Color(0xFFE4EFF7),
                iconTint = Color(0xFF2672C9),
                onClick = onImportPdf
            )

            Spacer(Modifier.height(14.dp))

            // Add from URL
            AddBookOption(
                icon = Icons.Default.Link,
                title = "Add from URL",
                subtitle = "Download a PDF from a web link",
                iconBackground = Color(0xFFE3F4E8),
                iconTint = Color(0xFF2E8B57),
                onClick = { showUrlDialog = true }
            )

            Spacer(Modifier.height(14.dp))

            // Browse Device
            AddBookOption(
                icon = Icons.Default.FolderOpen,
                title = "Browse Device",
                subtitle = "Open file manager",
                iconBackground = Color(0xFFFFEBD5),
                iconTint = Color(0xFFE78B32),
                onClick = onBrowseDevice
            )

            Spacer(Modifier.height(14.dp))

            // Scan Document
            AddBookOption(
                icon = Icons.Default.Scanner,
                title = "Scan Documents",
                subtitle = "Import from scanner",
                iconBackground = Color(0xFFE4EFF7),
                iconTint = Color(0xFF2672C9),
                onClick = onScanDocument
            )

            // OR Divider
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 26.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = LightCream
                )

                Text(
                    text = "OR",
                    modifier = Modifier.padding(horizontal = 18.dp),
                    color = Brown,
                    fontSize = 14.sp
                )

                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = LightCream
                )
            }

            // Explore Library
            AddBookOption(
                icon = Icons.Default.MenuBook,
                title = "Explore Our Library",
                subtitle = "Free books and categories",
                iconBackground = Color(0xFFFFEBD5),
                iconTint = Color(0xFFE78B32),
                onClick = onExploreLibrary
            )

            Spacer(Modifier.height(32.dp))

            Text(
                text = "Supported Formats",
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = Brown
            )

            Spacer(Modifier.height(14.dp))

            AddBookOption(
                icon = Icons.AutoMirrored.Filled.InsertDriveFile,
                title = "PDF",
                subtitle = "Portable Document Format",
                iconBackground = Color(0xFFFFE2DF),
                iconTint = Color(0xFFD94135),
                showArrow = false,
                onClick = {}
            )

            Spacer(Modifier.height(24.dp))
        }
    }

    // URL input dialog
    if (showUrlDialog) {
        UrlInputDialog(
            onDismiss = { showUrlDialog = false },
            onConfirm = { url ->
                showUrlDialog = false
                onAddFromUrl(url)
            }
        )
    }

    // Importing / downloading dialog
    if (isImporting) {
        AlertDialog(
            onDismissRequest = {},
            containerColor = Cream,
            title = {
                Text(
                    text = if (downloadProgress >= 0f) "Downloading PDF" else "Importing PDF",
                    color = DarkBrown,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                if (downloadProgress in 0f..1f) {
                    Column {
                        LinearProgressIndicator(
                            progress = { downloadProgress },
                            modifier = Modifier.fillMaxWidth(),
                            color = DarkBrown,
                            trackColor = LightCream
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            text = "${(downloadProgress * 100).toInt()}%",
                            color = Brown,
                            fontSize = 13.sp
                        )
                    }
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(25.dp),
                            color = DarkBrown,
                            strokeWidth = 3.dp
                        )

                        Spacer(Modifier.width(16.dp))

                        Text(
                            text = "Please wait...",
                            color = Brown
                        )
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = onCancelImport) {
                    Text("Cancel", color = DarkBrown)
                }
            }
        )
    }
}

@Composable
private fun UrlInputDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var url by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    fun submit() {
        val trimmed = url.trim()
        if (trimmed.startsWith("http://", ignoreCase = true) ||
            trimmed.startsWith("https://", ignoreCase = true)
        ) {
            onConfirm(trimmed)
        } else {
            showError = true
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Cream,
        title = {
            Text(
                text = "Add from URL",
                color = DarkBrown,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column {
                Text(
                    text = "Paste a direct link to a PDF. It will be downloaded first, then added to your library.",
                    color = Brown,
                    fontSize = 13.sp
                )

                Spacer(Modifier.height(14.dp))

                OutlinedTextField(
                    value = url,
                    onValueChange = {
                        url = it
                        showError = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(
                            text = "https://example.com/book.pdf",
                            fontSize = 13.sp,
                            color = Brown.copy(alpha = 0.6f)
                        )
                    },
                    singleLine = true,
                    isError = showError,
                    supportingText = {
                        if (showError) {
                            Text("Enter a valid link starting with http:// or https://")
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Uri,
                        imeAction = ImeAction.Done
                    ),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Brown,
                        unfocusedBorderColor = LightCream,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        cursorColor = DarkBrown
                    )
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { submit() }) {
                Text(
                    text = "Download",
                    color = DarkBrown,
                    fontWeight = FontWeight.SemiBold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = Brown)
            }
        }
    )
}

@Composable
private fun AddBookOption(
    icon: ImageVector,
    title: String,
    subtitle: String,
    iconBackground: Color,
    iconTint: Color,
    showArrow: Boolean = true,
    onClick: () -> Unit
) {

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        color = Color.White
    ) {

        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(iconBackground, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(29.dp)
                )
            }

            Spacer(Modifier.width(18.dp))

            Column(modifier = Modifier.weight(1f)) {

                Text(
                    text = title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkBrown
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = subtitle,
                    fontSize = 14.sp,
                    color = Brown.copy(alpha = 0.8f)
                )
            }

            if (showArrow) {
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = Brown,
                    modifier = Modifier.size(25.dp)
                )
            }
        }
    }
}