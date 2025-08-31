package com.objectzen.web.theme

import io.javalin.Javalin
import io.javalin.http.HttpStatus

object WebThemeFactory {
    private val currentTheme = DefaultWebTheme()

    fun currentTheme(): WebTheme {
        return currentTheme
    }

    fun init(javalin: Javalin) {
        javalin.before { ctx ->
            if (ctx.path().startsWith("/assets/")) {
                val resourcePath = "/public_html${ctx.path()}"
                val resourceStream = javaClass.getResourceAsStream(resourcePath)
                if (resourceStream != null) {
                    ctx.result(resourceStream)
                    if (resourcePath.endsWith(".css")) {
                        ctx.contentType("text/css")
                    } else if (resourcePath.endsWith(".js")) {
                        ctx.contentType("text/javascript")
                    } else if (resourcePath.endsWith(".png")) {
                        ctx.contentType("image/png")
                    } else if (resourcePath.endsWith(".jpg")) {
                        ctx.contentType("image/jpeg")
                    }
                    ctx.status(HttpStatus.OK)
                    ctx.skipRemainingHandlers()
                }
            }
        }
    }
}