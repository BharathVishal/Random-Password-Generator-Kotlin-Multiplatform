package com.bharathvishal.biometricauthentication.theme

import androidx.compose.runtime.Composable

@Composable
actual fun AppTheme(
    darkTheme: Boolean,
    dynamicColor: Boolean,
    content: @Composable () -> Unit
) {
    ExpressiveAppTheme(
        colorScheme = if(darkTheme) DarkColorScheme else LightColorScheme,
        content = content
    )
}