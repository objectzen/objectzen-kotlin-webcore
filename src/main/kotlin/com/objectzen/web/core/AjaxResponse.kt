package com.objectzen.web.core

import com.objectzen.html.ViewSize
import com.objectzen.html.BodyBlockTag
import com.objectzen.web.json.JsonObject
import io.javalin.http.Context
import org.json.simple.JSONArray
import org.json.simple.JSONObject

class AjaxResponse private constructor(val success: Boolean) {
    private val response: JSONObject
    private val updateContentList: JSONArray = JSONArray()
    private val removeContentList: JSONArray = JSONArray()
    private val appendContentList: JSONArray = JSONArray()
    private val addClassesList: JSONArray = JSONArray()
    private val removeClassesList: JSONArray = JSONArray()
    private val showContentList: JSONArray = JSONArray()
    private val hideContentList: JSONArray = JSONArray()
    private val postMessageList: JSONArray = JSONArray()
    private val jsList: JSONArray = JSONArray()

    init {
        response = JSONObject()
        response.put("updateContents", updateContentList)
        response.put("removeContents", removeContentList)
        response.put("appendContents", appendContentList)
        response.put("addClasses", addClassesList)
        response.put("removeClasses", removeClassesList)
        response.put("hideContents", hideContentList)
        response.put("showContents", showContentList)
        response.put("postMessages", postMessageList)
        response.put("jsList", jsList)
    }

    fun redirectUrl(url: String?): AjaxResponse {
        response.put("redirectUrl", url)
        return this
    }

    fun redirectUrl(url: String?, delay: Int): AjaxResponse {
        response.put("redirectUrl", url)
        response.put("redirectUrlDelay", delay)
        return this
    }

    fun reloadPage(): AjaxResponse {
        response.put("reloadPage", true)
        return this
    }

    fun reloadPage(delay: Int): AjaxResponse {
        response.put("reloadPage", true)
        response.put("reloadPageDelay", delay)
        return this
    }

    fun reloadPage(reloadPage: Boolean): AjaxResponse {
        if (reloadPage) response.put("reloadPage", true)
        return this
    }

    fun reloadPage(reloadPage: Boolean, delay: Int): AjaxResponse {
        if (reloadPage) {
            response.put("reloadPage", true)
            response.put("reloadPageDelay", delay)
        }
        return this
    }

    fun browserHistoryBack(): AjaxResponse {
        response.put("browserHistoryBack", true)
        return this
    }

    fun removeRow(): AjaxResponse {
        response.put("removeRow", true)
        return this
    }

    fun closeModal(): AjaxResponse {
        response.put("closeModal", true)
        return this
    }

    fun openModal(
        modalTitle: String?,
        modalPath: String?,
        viewSize: ViewSize,
        viewData: String?,
        useFrame: Boolean?,
        params: Map<String, String?>?
    ): AjaxResponse {
        val obj = JSONObject()
        obj.put("modalTitle", modalTitle)
        obj.put("modalPath", modalPath)
        obj.put("viewSize", viewSize.sizeName)
        obj.put("viewData", viewData)
        obj.put("useFrame", useFrame ?: false)
        obj.put("params", params)
        response.put("openModal", obj)
        return this
    }

    fun updateContent(contentSelector: String?, content: String?): AjaxResponse {
        val obj = JSONObject()
        obj.put("contentSelector", contentSelector)
        obj.put("content", content)
        updateContentList.add(obj)
        return this
    }

    fun updateContent(contentSelector: String?, content: BodyBlockTag): AjaxResponse {
        return updateContent(contentSelector, content.toString())
//        val obj = JSONObject()
//        obj.put("contentSelector", contentSelector)
//        obj.put("content", content.toString())
//        updateContentList.add(obj)
//        return this
    }

    fun removeContent(contentSelector: String?): AjaxResponse {
        removeContentList.add(contentSelector)
        return this
    }

    fun appendContent(containerId: String?, content: String?, prepend: Boolean = false): AjaxResponse {
        val obj = JSONObject()
        obj.put("containerId", containerId)
        obj.put("content", content)
        if (prepend) obj.put("prepend", true)
        appendContentList.add(obj)
        return this
    }

    fun appendContent(containerId: String?, content: BodyBlockTag, prepend: Boolean = false): AjaxResponse {
        return appendContent(containerId, content.toString(), prepend)
    }

    fun scrollTo(contentSelector: String): AjaxResponse {
        response.put("scrollTo", contentSelector)
        return this
    }

    fun showContent(contentSelector: String?): AjaxResponse {
        showContentList.add(contentSelector)
        return this
    }

    fun hideContent(contentSelector: String?): AjaxResponse {
        hideContentList.add(contentSelector)
        return this
    }

    fun addClasses(contentSelector: String?, classes: String): AjaxResponse {
        val obj = JSONObject()
        obj.put("contentSelector", contentSelector)
        obj.put("classes", classes)
        addClassesList.add(obj)
        return this
    }

    fun removeClasses(contentSelector: String?, classes: String): AjaxResponse {
        val obj = JSONObject()
        obj.put("contentSelector", contentSelector)
        obj.put("classes", classes)
        removeClassesList.add(obj)
        return this
    }

    fun runJavascript(js: String?): AjaxResponse {
        jsList.add(js)
        return this
    }

    fun postMessage(json: JsonObject): AjaxResponse {
        postMessageList.add(json.toString())
        return this
    }

    fun postMessage(msg: String): AjaxResponse {
        postMessageList.add(msg)
        return this
    }

    override fun toString(): String {
        return response.toJSONString()
    }

    fun toJSONString(): String {
        return response.toJSONString()
    }

    @JvmOverloads
    fun reloadView(reload: Boolean = true): AjaxResponse {
        response.put("reloadView", reload)
        return this
    }

    fun reloadModal(reloadUrl: String?): AjaxResponse {
        response.put("reloadModal", reloadUrl)
        return this
    }

    fun reloadModal(): AjaxResponse {
        response.put("reloadModal", true)
        return this
    }

    fun resetForm(reset: Boolean = true): AjaxResponse {
        response.put("resetForm", reset)
        return this
    }

    fun showPane(paneId: String): AjaxResponse {
        return runJavascript("showPane('${paneId}')")
    }

    companion object {
        fun success(): AjaxResponse {
            val ajaxResponse = AjaxResponse(true)
            ajaxResponse.response.put("status", "success")
            return ajaxResponse
        }

        fun successWithMessage(message: String?): AjaxResponse {
            val ajaxResponse = AjaxResponse(true)
            ajaxResponse.response.put("status", "success")
            ajaxResponse.response.put("message", message)
            return ajaxResponse
        }

        fun error(message: String?): AjaxResponse {
            val ajaxResponse = AjaxResponse(false)
            ajaxResponse.response.put("status", "error")
            ajaxResponse.response.put("message", message)
            return ajaxResponse
        }
    }
}

fun Context.ajaxResponse(ajaxResponse: AjaxResponse) {
    json(ajaxResponse.toJSONString())
}