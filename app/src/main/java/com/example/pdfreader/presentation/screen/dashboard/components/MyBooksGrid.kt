package com.example.pdfreader.presentation.screen.dashboard.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pdfreader.domain.model.PdfBook

@Composable
fun MyBooksGrid(
    pdfs: List<PdfBook>,
    onPdfClick: (PdfBook) -> Unit,
    modifier: Modifier = Modifier,
    onPdfLongClick: (PdfBook) -> Unit = {}
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (pdfs.isEmpty()) {
            EmptyBooksView()
        } else {
            pdfs.chunked(3).forEach { rowBooks ->

                Row(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    rowBooks.forEach { pdf ->
                        PremiumBookCard(
                            pdf = pdf,
                            modifier = Modifier.weight(1f),
                            onClick = { onPdfClick(pdf) },
                            onLongClick = { onPdfLongClick(pdf) }
                        )
                    }

                    repeat(3 - rowBooks.size) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}