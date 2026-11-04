
package com.example.pdfreader.data.local

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

data class StoredPdf(
    val name: String,
    val file: File
)

@Singleton
class PdfStorageManager @Inject constructor(
    @ApplicationContext private val context: Context
) {

    suspend fun copyPdf(uri: Uri): StoredPdf =
        withContext(Dispatchers.IO) {

            val originalName = getFileName(uri)
            val safeName = originalName
                .substringAfterLast("/")
                .ifBlank { "document.pdf" }

            val directory = File(context.filesDir, "pdfs")

            if (!directory.exists() && !directory.mkdirs()) {
                throw IllegalStateException("Unable to create PDF directory")
            }

            val uniqueName = "${UUID.randomUUID()}_$safeName"
            val destination = File(directory, uniqueName)

            try {
                val inputStream = context.contentResolver
                    .openInputStream(uri)
                    ?: throw IllegalStateException("Unable to open selected PDF")

                inputStream.use { input ->
                    destination.outputStream().use { output ->
                        input.copyTo(output)
                    }
                }

                StoredPdf(
                    name = safeName,
                    file = destination
                )

            } catch (e: Exception) {
                destination.delete()
                throw e
            }
        }

    private fun getFileName(uri: Uri): String {
        var name = "document.pdf"

        context.contentResolver.query(
            uri,
            arrayOf(OpenableColumns.DISPLAY_NAME),
            null,
            null,
            null
        )?.use { cursor ->
            if (cursor.moveToFirst()) {
                val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)

                if (index >= 0) {
                    name = cursor.getString(index) ?: name
                }
            }
        }

        return name
    }
}
