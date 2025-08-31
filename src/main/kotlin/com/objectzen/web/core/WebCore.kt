package com.objectzen.web.core

import io.javalin.Javalin
import io.javalin.http.HttpStatus
import io.javalin.http.staticfiles.Location

object WebCore {
    fun initialize(port: Int, init: (Javalin) -> Unit) {
        val javalin = Javalin.create { config ->
            config.staticFiles.add { staticFileConfig ->
                staticFileConfig.location = Location.CLASSPATH
                staticFileConfig.directory = "/public_html"
            }
        }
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

        init(javalin)

        javalin.start(port)
    }
}