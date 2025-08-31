package com.objectzen.web.theme

import com.objectzen.html.BodyTag
import com.objectzen.html.HTML
import io.javalin.http.Context

interface WebTheme {
    fun renderPage(ctx: Context, init: (BodyTag.() -> Unit)): HTML
}