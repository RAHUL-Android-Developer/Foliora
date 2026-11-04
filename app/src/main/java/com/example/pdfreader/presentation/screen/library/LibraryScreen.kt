package com.example.pdfreader.presentation.screen.library

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pdfreader.domain.model.PdfBook
import com.example.pdfreader.presentation.screen.addbook.LibraryFilter
import com.example.pdfreader.presentation.screen.dashboard.components.MyBooksGrid

private val DarkBrown = Color(0xFF351706)
private val Brown = Color(0xFF704323)
private val Cream = Color(0xFFFFF8EC)
private val LightCream = Color(0xFFF5EBDD)
private val DeleteRed = Color(0xFFC62828)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(
    modifier: Modifier = Modifier,
    pdfs: List<PdfBook> = emptyList(),
    onPdfClick: (PdfBook) -> Unit = {},
    onDeletePdf: (PdfBook) -> Unit = {}
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedFilter by rememberSaveable { mutableStateOf(LibraryFilter.ALL) }
    var showFilterSheet by rememberSaveable { mutableStateOf(false) }

    // plain remember: PdfBook is not Parcelable, so rememberSaveable would crash
    var selectedBook by remember { mutableStateOf<PdfBook?>(null) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    val searchedBooks = pdfs.filter {
        it.name.contains(searchQuery.trim(), ignoreCase = true)
    }

    val filteredBooks = when (selectedFilter) {
        LibraryFilter.ALL -> searchedBooks
        LibraryFilter.RECENT_10 -> searchedBooks.sortedByDescending { it.dateAdded }.take(10)
        LibraryFilter.NEWEST -> searchedBooks.sortedByDescending { it.dateAdded }
        LibraryFilter.OLDEST -> searchedBooks.sortedBy { it.dateAdded }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Cream)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // HEADER
            item {
                Column {
                    Text(
                        text = "My Library",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkBrown
                    )

                    Spacer(Modifier.height(5.dp))

                    Text(
                        text = "${pdfs.size} books in your collection",
                        fontSize = 14.sp,
                        color = Brown
                    )
                }
            }

            // SEARCH + FILTER BUTTON
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp),
                        placeholder = {
                            Text(
                                "Search your books...",
                                fontSize = 13.sp,
                                color = Brown.copy(alpha = 0.6f)
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search",
                                tint = Brown,
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Brown,
                            unfocusedBorderColor = LightCream,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            cursorColor = DarkBrown
                        )
                    )

                    Box {
                        IconButton(
                            onClick = { showFilterSheet = true },
                            modifier = Modifier
                                .size(50.dp)
                                .background(DarkBrown, RoundedCornerShape(14.dp))
                        ) {
                            Icon(
                                imageVector = Icons.Default.FilterList,
                                contentDescription = "Filter books",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        if (selectedFilter != LibraryFilter.ALL) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .size(10.dp)
                                    .background(Color(0xFFE6A23C), CircleShape)
                            )
                        }
                    }
                }
            }

            // BOOK SECTION HEADER
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Your Books",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkBrown
                        )

                        Text(
                            text = selectedFilter.title,
                            fontSize = 12.sp,
                            color = Brown
                        )
                    }

                    Text(
                        text = "${filteredBooks.size} books",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = Brown
                    )
                }
            }

            // BOOK GRID / EMPTY STATE
            if (filteredBooks.isNotEmpty()) {
                item {
                    MyBooksGrid(
                        pdfs = filteredBooks,
                        onPdfClick = onPdfClick,
                        onPdfLongClick = { book ->
                            selectedBook = book
                            showDeleteDialog = true
                        }
                    )
                }
            } else {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 55.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (searchQuery.isNotBlank()) "No books found" else "Your library is empty",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DarkBrown
                        )

                        Spacer(Modifier.height(7.dp))

                        Text(
                            text = if (searchQuery.isNotBlank()) {
                                "Try searching with another name."
                            } else {
                                "Import your first PDF to get started."
                            },
                            fontSize = 13.sp,
                            color = Brown
                        )
                    }
                }
            }
        }
    }

    // DELETE CONFIRMATION DIALOG
    val bookToDelete = selectedBook
    if (showDeleteDialog && bookToDelete != null) {
        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
                selectedBook = null
            },
            containerColor = Cream,
            title = {
                Text(
                    text = "Delete book?",
                    fontWeight = FontWeight.Bold,
                    color = DarkBrown
                )
            },
            text = {
                Text(
                    text = "\"${bookToDelete.name.removeSuffix(".pdf")}\" will be permanently removed from your library.",
                    color = Brown
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeletePdf(bookToDelete)
                        showDeleteDialog = false
                        selectedBook = null
                    }
                ) {
                    Text(
                        text = "Delete",
                        color = DeleteRed,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        selectedBook = null
                    }
                ) {
                    Text(text = "Cancel", color = DarkBrown)
                }
            }
        )
    }

    // FILTER BOTTOM SHEET
    if (showFilterSheet) {
        ModalBottomSheet(
            onDismissRequest = { showFilterSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = Cream,
            dragHandle = {
                BottomSheetDefaults.DragHandle(color = Brown.copy(alpha = 0.35f))
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp)
                    .padding(bottom = 30.dp)
            ) {
                // SHEET HEADER
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Filter Books",
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkBrown
                        )

                        Spacer(Modifier.height(4.dp))

                        Text(
                            text = "Choose how you want to sort your library",
                            fontSize = 13.sp,
                            color = Brown
                        )
                    }

                    IconButton(
                        onClick = { showFilterSheet = false },
                        modifier = Modifier
                            .size(38.dp)
                            .background(LightCream, CircleShape)
                    ) {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = "Close",
                            tint = DarkBrown
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                Text(
                    text = "SORT BY",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Brown,
                    letterSpacing = 1.sp
                )

                Spacer(Modifier.height(12.dp))

                LibraryFilter.entries.forEach { filter ->
                    val isSelected = selectedFilter == filter

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                            .background(
                                color = if (isSelected) DarkBrown.copy(alpha = 0.07f) else Color.White,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .clickable {
                                selectedFilter = filter
                                showFilterSheet = false
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = filter.title,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = DarkBrown
                            )

                            Spacer(Modifier.height(4.dp))

                            Text(
                                text = filter.description,
                                fontSize = 12.sp,
                                color = Brown
                            )
                        }

                        if (isSelected) {
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .background(DarkBrown, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Default.Check,
                                    contentDescription = "Selected",
                                    tint = Color.White,
                                    modifier = Modifier.size(17.dp)
                                )
                            }
                        } else {
                            RadioButton(
                                selected = false,
                                onClick = {
                                    selectedFilter = filter
                                    showFilterSheet = false
                                },
                                colors = RadioButtonDefaults.colors(
                                    unselectedColor = Brown,
                                    selectedColor = DarkBrown
                                )
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                // RESET FILTER
                TextButton(
                    onClick = {
                        selectedFilter = LibraryFilter.ALL
                        showFilterSheet = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Reset Filter",
                        color = DarkBrown,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}