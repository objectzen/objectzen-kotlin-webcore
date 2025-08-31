package com.objectzen.web.theme

import com.objectzen.html.*
import io.javalin.http.Context

class DefaultWebTheme : WebTheme {
    override fun renderPage(
        ctx: Context,
        init: BodyTag.() -> Unit
    ): HTML {
        return html {
            head {
                meta(name = "viewport", content = "width=device-width, initial-scale=1")
                link(rel = "stylesheet", href = "/assets/vendor/bootstrap-icons/bootstrap-icons.css")
                link(rel = "stylesheet", href = "/assets/vendor/jquery-ui/themes/redmond/jquery-ui.min.css")
                link(rel = "stylesheet", href = "/assets/vendor/fontawesome/fontawesome.min.css")
                link(rel = "stylesheet", href = "/assets/vendor/datatables/media/css/jquery.dataTables.css")
                link(rel = "stylesheet", href = "/assets/vendor/dropzone/dist/dropzone.css")
                link(rel = "stylesheet", href = "/assets/vendor/toggle-switch/toggle-switch.css")
                link(rel = "stylesheet", href = "/assets/vendor/loading/loading.min.css")
                link(rel = "stylesheet", href = "/assets/css/lds-ellipsis.css")


                link(rel = "stylesheet", href = "/assets/vendor/appstack/css/light.css")
                link(rel = "stylesheet", href = "/css/app.css")

                script(src = "/assets/vendor/bootstrap5/js/bootstrap.bundle.min.js")
                script(src = "/assets/vendor/jquery/dist/jquery.min.js")
                script(src = "/assets/vendor/bootstrap5/js/bootstrap.bundle.min.js")
                script(src = "/assets/vendor/datatables/media/js/jquery.dataTables.min.js")
                script(src = "/assets/vendor/quill/dist/quill.js")
                link(rel = "stylesheet", href = "/assets/vendor/quill/quill.snow.css")

                //headElements?.invoke(this)
            }
            body {
                nav(cssClass = "navbar sticky-top navbar-expand-lg navbar-light bg-light") {
                    button(cssClass="navbar-toggler", type="button") {
                        attributes["data-bs-toggle"] = "collapse"
                        attributes["data-bs-target"] = "#navbarNav"
                        span(cssClass="navbar-toggler-icon") { }
                    }
/*
                    div(cssClass="collapse navbar-collapse", id="navbarNav") {
                        ul(cssClass="navbar-nav") {
                            for(menu in MenuManager.allMenus()) {
                                li(cssClass="nav-item dropdown") {
                                    a(cssClass="nav-link dropdown-toggle", href="#") {
                                        attributes.role = "button"
                                        attributes["data-bs-toggle"] = "dropdown"
                                        +menu.name
                                    }
                                    ul(cssClass = "dropdown-menu") {
                                        for(mi in menu.menuItems) {
                                            li {
                                                if (mi is MenuSeparator) {
                                                    hr(cssClass = "dropdown-divider")
                                                } else {
                                                    a(cssClass = "dropdown-item text-nowrap", href = "#") {
                                                        attributes["data-menu-uuid"] = mi.menuId
                                                        attributes.onClick = "browserFrame_menuClick(this)"
                                                        div(cssClass = "d-inline-block", style = "width: 1.2rem;") {
                                                            mi.menuIcon?.let { icon ->
                                                                i(cssClass = icon) { }
                                                            }
                                                        }
                                                        mi.keyStroke?.let { key ->
                                                            span(cssClass = "badge bg-light ms-2 mt-1 float-end") {
                                                                +key
                                                            }
                                                        }
                                                        +mi.name
                                                        mi.keyStroke?.let { key ->
                                                            span(cssClass = "px-5") { }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
*/
                }

                div(cssClass = "wrapper") {
                    div(cssClass = "main") {
                        main(id = "content", cssClass = "content") {
                            div(id = "rootContent", cssClass = "container-fluid") {
                                init.invoke(this)
                            }
                        }
                    }
                }

                div(cssClass = "position-fixed top-50 start-50 translate-middle pb-3", style = "z-index: 11000; margin-top: -40vh;") {
                    div(id = "confirmToast", cssClass = "toast border-success border-2 p-2 mb-1 d-none") {
                        attributes.role = "alert"
                        attributes["aria-atomic"] = "true"
                        attributes["aria-live"] = "assertive"
                        attributes["data-bs-delay"] = "2500"

                        div(cssClass = "toast-header") {
                            i(cssClass = "rounded me-2 fas fa-exclamation-circle") { }
                            strong(cssClass = "me-auto") {
                                +"Notification"
                            }
                            button(type = "button", cssClass = "btn-close") {
                                attributes["aria-label"] = "Close"
                                attributes["data-bs-dismiss"] = "toast"
                            }
                        }
                        div(cssClass = "toast-body mb-4") {
                            +"asd ewq eqw eqwe "
                        }
                        div(style = "margin-left: -25px; margin-right: 25px; margin-bottom: -25px;") {
                            div(cssClass = "round-time-bar", style = "--duration: 2.5;") {
                                attributes["data-color"] = "green"
                                attributes["data-style"] = "smooth"

                                div { }
                            }
                        }
                    }
                }

                script(src = "/assets/vendor/appstack/js/app.js")
                script("/assets/vendor/jquery/dist/jquery.min.js")
            }
        }

    }
}