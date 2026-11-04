@file:OptIn(ExperimentalPageCurlApi::class)

package com.example.pdfreader.presentation.screen.pagecurl.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.pdfreader.presentation.screen.pagecurl.components.HowToPage
import com.example.pdfreader.presentation.screen.pagecurl.components.HowToPageData
import eu.wewox.pagecurl.ExperimentalPageCurlApi
import eu.wewox.pagecurl.page.PageCurl

/**
 * Simple Page Curl.
 * Basic PageCurl usage.
 */
@Composable
fun SimplePageCurlScreen() {
    Box(Modifier.fillMaxSize()) {
        val pages = remember { HowToPageData.simpleHowToPages }

        PageCurl(count = pages.size) { index ->
            HowToPage(index, pages[index])
        }
    }
}