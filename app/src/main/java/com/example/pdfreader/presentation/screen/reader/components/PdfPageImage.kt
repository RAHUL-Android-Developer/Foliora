package com.example.pdfreader.presentation.screen.reader.components

import android.graphics.Bitmap
import android.graphics.Color as AndroidColor
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import android.util.LruCache
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

private object PdfBitmapCache {

    private val cache = object : LruCache<String, Bitmap>(
        (Runtime.getRuntime().maxMemory() / 3).toInt()
    ) {
        override fun sizeOf(key: String, value: Bitmap): Int = value.byteCount
    }

    fun get(key: String): Bitmap? = cache.get(key)

    fun put(key: String, bitmap: Bitmap) {
        cache.put(key, bitmap)
    }
}

private fun renderPdfPage(
    pdfPath: String,
    pageIndex: Int,
    targetWidth: Int
): Bitmap? {

    val key = "$pdfPath#$pageIndex#$targetWidth"

    PdfBitmapCache.get(key)?.let { return it }

    return try {
        val file = File(pdfPath)
        if (!file.exists()) return null

        val descriptor = ParcelFileDescriptor.open(
            file,
            ParcelFileDescriptor.MODE_READ_ONLY
        )

        PdfRenderer(descriptor).use { renderer ->

            if (pageIndex !in 0 until renderer.pageCount) return null

            renderer.openPage(pageIndex).use { page ->

                val scale = targetWidth.toFloat() / page.width

                val bitmap = Bitmap.createBitmap(
                    targetWidth,
                    (page.height * scale).toInt().coerceAtLeast(1),
                    Bitmap.Config.ARGB_8888
                )

                bitmap.eraseColor(AndroidColor.WHITE)

                page.render(
                    bitmap,
                    null,
                    null,
                    PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY
                )

                PdfBitmapCache.put(key, bitmap)
                bitmap
            }
        }
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

@Composable
fun PdfPageImage(
    pdfPath: String,
    pageIndex: Int,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    // Screen ki 2x width: 4x zoom tak letters kaafi sharp rehte hain
    val targetWidth = remember {
        (context.resources.displayMetrics.widthPixels * 2).coerceIn(1080, 2400)
    }

    val bitmap by produceState<Bitmap?>(
        initialValue = PdfBitmapCache.get("$pdfPath#$pageIndex#$targetWidth"),
        pdfPath, pageIndex, targetWidth
    ) {
        if (value == null) {
            value = withContext(Dispatchers.IO) {
                renderPdfPage(pdfPath, pageIndex, targetWidth)
            }
        }
    }

    Box(
        modifier = modifier.background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        val current = bitmap

        if (current != null) {
            Image(
                bitmap = current.asImageBitmap(),
                contentDescription = "PDF Page ${pageIndex + 1}",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Fit
            )
        } else {
            CircularProgressIndicator()
        }
    }
}