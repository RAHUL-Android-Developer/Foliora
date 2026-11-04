package com.example.pdfreader.presentation.screen.addbook

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLDecoder
import javax.inject.Inject
import javax.inject.Singleton

data class DownloadedPdf(
    val file: File, val name: String
)


@Singleton
class PdfDownloader @Inject constructor(
    @ApplicationContext private val context: Context
) {

    suspend fun download(
        url: String, onProgress: (Float) -> Unit = {}
    ): DownloadedPdf = withContext(Dispatchers.IO) {

        var connection: HttpURLConnection? = null
        var target: File? = null

        try {
            connection = openFollowingRedirects(url.trim())

            val total = connection.contentLengthLong
            val fileName = resolveFileName(connection)

            val dir = File(context.filesDir, "pdfs").apply { mkdirs() }
            val file = uniqueFile(dir, fileName)
            target = file

            connection.inputStream.use { input ->
                file.outputStream().buffered().use { output ->
                    val buffer = ByteArray(16 * 1024)
                    var downloaded = 0L
                    var isFirstChunk = true

                    while (true) {
                        val read = input.read(buffer)
                        if (read == -1) break

                        ensureActive()

                        if (isFirstChunk) {
                            if (!looksLikePdf(buffer, read)) {
                                throw IOException("This link does not point to a PDF file")
                            }
                            isFirstChunk = false
                        }

                        output.write(buffer, 0, read)
                        downloaded += read

                        onProgress(
                            if (total > 0) (downloaded.toFloat() / total).coerceIn(0f, 1f) else -1f
                        )
                    }

                    if (isFirstChunk) throw IOException("The downloaded file is empty")
                }
            }

            DownloadedPdf(file = file, name = file.name)

        } catch (e: Throwable) {
            target?.delete()
            throw e
        } finally {
            connection?.disconnect()
        }
    }

    private fun openFollowingRedirects(startUrl: String): HttpURLConnection {
        var current = URL(startUrl)

        repeat(MAX_REDIRECTS) {
            require(current.protocol == "http" || current.protocol == "https") {
                "Only http and https links are supported"
            }

            val connection = (current.openConnection() as HttpURLConnection).apply {
                connectTimeout = 15_000
                readTimeout = 30_000
                instanceFollowRedirects = false
                setRequestProperty("User-Agent", "Mozilla/5.0 (Android) PdfReader")
                setRequestProperty("Accept", "application/pdf,*/*")
            }

            when (val code = connection.responseCode) {
                in 200..299 -> return connection

                301, 302, 303, 307, 308 -> {
                    val location = connection.getHeaderField("Location")
                    connection.disconnect()
                    if (location.isNullOrBlank()) throw IOException("Invalid redirect from server")
                    current = URL(current, location)
                }

                else -> {
                    connection.disconnect()
                    throw IOException("Server returned error $code")
                }
            }
        }

        throw IOException("Too many redirects")
    }

    private fun looksLikePdf(buffer: ByteArray, length: Int): Boolean {
        val head = String(buffer, 0, minOf(length, 1024), Charsets.ISO_8859_1)
        return head.contains("%PDF-")
    }

    private fun resolveFileName(connection: HttpURLConnection): String {
        val disposition = connection.getHeaderField("Content-Disposition")
        val fromHeader = disposition?.let {
            DISPOSITION_REGEX.find(it)?.groupValues?.get(1)
        }

        val fromPath = connection.url.path?.substringAfterLast('/')?.takeIf { it.isNotBlank() }

        val raw = (fromHeader ?: fromPath ?: "document").let {
            runCatching { URLDecoder.decode(it, "UTF-8") }.getOrDefault(it)
        }

        var name = raw.replace(Regex("[\\\\/:*?\"<>|]"), "_").trim()
        if (name.isBlank()) name = "document"
        if (!name.endsWith(".pdf", ignoreCase = true)) name += ".pdf"
        return name
    }

    private fun uniqueFile(dir: File, name: String): File {
        var file = File(dir, name)
        if (!file.exists()) return file

        val base = name.substringBeforeLast('.')
        val ext = name.substringAfterLast('.', "pdf")
        var index = 1
        while (file.exists()) {
            file = File(dir, "$base ($index).$ext")
            index++
        }
        return file
    }

    private companion object {
        const val MAX_REDIRECTS = 5
        val DISPOSITION_REGEX = Regex(
            """filename\*?=(?:UTF-8'')?"?([^";]+)"?""", RegexOption.IGNORE_CASE
        )
    }
}