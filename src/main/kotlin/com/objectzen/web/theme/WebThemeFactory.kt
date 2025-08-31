package com.objectzen.web.theme

import io.javalin.Javalin
import io.javalin.http.HttpStatus

object WebThemeFactory {
    private val currentTheme = DefaultWebTheme()

    fun currentTheme(): WebTheme {
        return currentTheme
    }
}