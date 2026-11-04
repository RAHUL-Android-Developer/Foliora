package com.example.pdfreader.presentation.screen.reader.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TableOfContentsSheet(
    pageCount: Int,
    currentPage: Int,
    onPageClick: (Int) -> Unit
) {
    val pages = (1..pageCount.coerceAtLeast(0)).toList()

    Column(Modifier.fillMaxWidth().padding(bottom = 24.dp)) {
        Text("Table of Contents", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.heightIn(max = 460.dp)) {
            items(pages) { page ->
                val selected = page == currentPage
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .clickable { onPageClick(page - 1) }
                        .background(
                            if (selected) Color(0xFF30383E) else Color.Transparent,
                            androidx.compose.foundation.shape.RoundedCornerShape(10.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "$page. Page $page",
                        color = if (selected) Color(0xFF65B5F6) else Color.White,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                    )
                    Text(
                        text = page.toString(),
                        color = if (selected) Color(0xFF65B5F6) else Color.LightGray,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}
