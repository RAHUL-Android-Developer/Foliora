package com.example.pdfreader.presentation.screen.reader

import android.app.Activity
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import android.os.SystemClock
import android.view.WindowManager
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.example.pdfreader.presentation.screen.reader.components.PdfPageImage
import com.example.pdfreader.presentation.screen.reader.components.ReaderBottomSheet
import com.example.pdfreader.presentation.screen.reader.components.ReaderControls
import com.example.pdfreader.presentation.screen.reader.components.ReaderToolbar
import com.example.pdfreader.presentation.screen.reader.components.ReadingSettingsSheet
import com.example.pdfreader.presentation.screen.reader.components.TableOfContentsSheet
import com.example.pdfreader.presentation.screen.reader.components.ZoomablePage
import eu.wewox.pagecurl.ExperimentalPageCurlApi
import eu.wewox.pagecurl.config.PageCurlConfig
import eu.wewox.pagecurl.config.rememberPageCurlConfig
import eu.wewox.pagecurl.page.PageCurl
import eu.wewox.pagecurl.page.rememberPageCurlState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.time.Duration.Companion.milliseconds

private enum class ReaderSheet {
    CONTENTS, SETTINGS
}

@OptIn(
    ExperimentalMaterial3Api::class, ExperimentalPageCurlApi::class
)
@Composable
fun PdfReaderScreen(
    pdfPath: String, onBackClick: () -> Unit, viewModel: PdfReaderViewModel = hiltViewModel()
) {

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var activeSheet by remember { mutableStateOf<ReaderSheet?>(null) }
    var showReaderTools by remember { mutableStateOf(false) }

    // PageCurl State
    val pageCurlState = rememberPageCurlState()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    // PageCurl Configuration
    val pageCurlConfig = rememberPageCurlConfig(
        backPageColor = uiState.selectedTheme.background,
        backPageContentAlpha = 0.15f,
        shadowColor = Color.Black,
        shadowAlpha = 0.20f,
        shadowRadius = 12.dp,
        shadowOffset = DpOffset((-4).dp, 0.dp),
        dragInteraction = PageCurlConfig.GestureDragInteraction(
            pointerBehavior = PageCurlConfig.DragInteraction.PointerBehavior.PageEdge
        ),
        tapInteraction = PageCurlConfig.TargetTapInteraction()
    )

    // Current Page Observer
    LaunchedEffect(pageCurlState.current) {
        viewModel.setCurrentPage(pageCurlState.current)
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(uiState.pageCount) {
        if (uiState.pageCount > 0) {
            lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
                var last = SystemClock.elapsedRealtime()
                try {
                    while (true) {
                        delay(10_000.milliseconds)
                        val now = SystemClock.elapsedRealtime()
                        viewModel.addReadingSeconds(((now - last) / 1000).toInt())
                        last = now
                    }
                } finally {
                    val now = SystemClock.elapsedRealtime()
                    viewModel.addReadingSeconds(((now - last) / 1000).toInt())
                }
            }
        }
    }

    // Keep Screen Awake
    DisposableEffect(uiState.keepScreenAwake) {
        val window = (context as? Activity)?.window

        if (uiState.keepScreenAwake) {
            window?.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        } else {
            window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }

        onDispose {
            window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
    }

    LaunchedEffect(pdfPath) {
        try {
            viewModel.openDocument(pdfPath)

            val pageCount = withContext(Dispatchers.IO) {
                val file = File(pdfPath)
                require(file.exists()) { "PDF file not found" }

                val descriptor = ParcelFileDescriptor.open(
                    file, ParcelFileDescriptor.MODE_READ_ONLY
                )

                PdfRenderer(descriptor).use { renderer -> renderer.pageCount }
            }
            viewModel.setDocumentLoaded(pageCount)

        } catch (e: Exception) {
            viewModel.setLoadingError(e.message ?: "Unable to open PDF")
        }
    }

    // Sync ViewModel Page with PageCurl
    LaunchedEffect(uiState.currentPage, uiState.pageCount) {
        if (uiState.pageCount > 0 && pageCurlState.current != uiState.currentPage) {
            pageCurlState.snapTo(
                uiState.currentPage.coerceIn(0, uiState.pageCount - 1)
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(uiState.selectedTheme.background)
    ) {

        // Toolbar
        ReaderToolbar(
            subtitle = if (uiState.pageCount > 0) {
                "Page ${pageCurlState.current + 1} of ${uiState.pageCount}"
            } else "",
            onBackClick = onBackClick,
            onContentsClick = { activeSheet = ReaderSheet.CONTENTS },
            onSettingsClick = { activeSheet = ReaderSheet.SETTINGS },
            iconColor = uiState.selectedTheme.textColor,
            textColor = uiState.selectedTheme.textColor
        )

        // PDF Area
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {

            when {

                uiState.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = uiState.selectedTheme.textColor
                    )
                }

                uiState.error != null -> {
                    Text(
                        text = uiState.error ?: "Unable to load PDF",
                        modifier = Modifier.align(Alignment.Center),
                        color = uiState.selectedTheme.textColor
                    )
                }

                uiState.pageCount > 0 -> {

                    // PDF Page Curl + Pinch Zoom
                    PageCurl(
                        count = uiState.pageCount,
                        state = pageCurlState,
                        config = pageCurlConfig,
                        key = { it }) { page ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(uiState.selectedTheme.background),
                            contentAlignment = Alignment.Center
                        ) {
                            ZoomablePage(
                                scale = uiState.zoomScale,
                                onScaleChange = viewModel::setZoomScale,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                PdfPageImage(
                                    pdfPath = pdfPath,
                                    pageIndex = page,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                    }

                    // Page Number Overlay
                    if (uiState.showPageNumber) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(bottom = 14.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color(0xCC202326))
                                .padding(horizontal = 16.dp, vertical = 7.dp)
                        ) {
                            Text(
                                text = "${pageCurlState.current + 1} / ${uiState.pageCount}",
                                color = Color.White,
                                fontSize = 12.sp
                            )
                        }
                    }

                    // Zoom indicator (tap karke 100% par reset)
                    if (uiState.zoomScale > 1.01f) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(start = 16.dp, bottom = 20.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color(0xCC202326))
                                .clickable { viewModel.setZoomScale(1f) }
                                .padding(horizontal = 14.dp, vertical = 8.dp)) {
                            Text(
                                text = "${(uiState.zoomScale * 100).toInt()}% · Reset",
                                color = Color.White,
                                fontSize = 12.sp
                            )
                        }
                    }

                    // Floating Reader Tools
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(end = 16.dp, bottom = 20.dp),
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        AnimatedVisibility(
                            visible = showReaderTools,
                            enter = fadeIn() + slideInVertically { it / 2 },
                            exit = fadeOut() + slideOutVertically { it / 2 }) {

                            Box(modifier = Modifier.width(320.dp)) {

                                ReaderControls(
                                    currentPage = pageCurlState.current + 1,
                                    pageCount = uiState.pageCount,
                                    showPageNumber = uiState.showPageNumber,

                                    onPageChange = { page ->
                                        scope.launch {
                                            pageCurlState.snapTo(
                                                (page - 1).coerceIn(0, uiState.pageCount - 1)
                                            )
                                        }
                                    },

                                    onPrevious = {
                                        scope.launch {
                                            if (pageCurlState.current > 0) {
                                                pageCurlState.prev()
                                            }
                                        }
                                    },

                                    onNext = {
                                        scope.launch {
                                            if (pageCurlState.current < uiState.pageCount - 1) {
                                                pageCurlState.next()
                                            }
                                        }
                                    },

                                    onContentsClick = {
                                        showReaderTools = false
                                        activeSheet = ReaderSheet.CONTENTS
                                    },

                                    onSettingsClick = {
                                        showReaderTools = false
                                        activeSheet = ReaderSheet.SETTINGS
                                    })
                            }
                        }

                        FloatingActionButton(
                            onClick = { showReaderTools = !showReaderTools },
                            containerColor = Color(0xFF252525),
                            contentColor = Color.White,
                            shape = CircleShape
                        ) {
                            Icon(
                                imageVector = if (showReaderTools) {
                                    Icons.Default.Close
                                } else {
                                    Icons.Default.Tune
                                }, contentDescription = "Reader Tools"
                            )
                        }
                    }
                }
            }
        }
    }

    // Bottom Sheets
    if (activeSheet != null) {

        ReaderBottomSheet(
            onDismiss = {
                scope.launch {
                    sheetState.hide()
                    activeSheet = null
                }
            }, sheetState = sheetState
        ) {

            when (activeSheet) {

                ReaderSheet.CONTENTS -> {
                    TableOfContentsSheet(
                        pageCount = uiState.pageCount,
                        currentPage = pageCurlState.current + 1,
                        onPageClick = { page ->
                            scope.launch {
                                pageCurlState.snapTo(
                                    page.coerceIn(0, uiState.pageCount - 1)
                                )
                                sheetState.hide()
                                activeSheet = null
                            }
                        })
                }

                ReaderSheet.SETTINGS -> {
                    ReadingSettingsSheet(
                        selectedTheme = uiState.selectedTheme,
                        onThemeChange = viewModel::setTheme,

                        selectedEffect = uiState.selectedEffect,
                        onEffectChange = viewModel::setPageTurnEffect,

                        zoomScale = uiState.zoomScale,
                        onZoomChange = viewModel::setZoomScale,

                        showPageNumber = uiState.showPageNumber,
                        onShowPageNumberChange = viewModel::setShowPageNumber,

                        keepScreenAwake = uiState.keepScreenAwake,
                        onKeepScreenAwakeChange = viewModel::setKeepScreenAwake,

                        onReset = viewModel::resetReadingSettings
                    )
                }

                null -> Unit
            }
        }
    }
}