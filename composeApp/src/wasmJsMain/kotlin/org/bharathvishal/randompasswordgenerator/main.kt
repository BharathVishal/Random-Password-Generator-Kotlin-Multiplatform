package org.bharathvishal.randompasswordgenerator

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.window.ComposeViewport

fun main() {
    ComposeViewport {
        App(
            darkTheme = isSystemInDarkTheme(),
            dynamicColor = false,
        )
    }
}