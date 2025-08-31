package com.objectzen.web.json

import org.json.simple.JSONArray
import org.json.simple.JSONObject
import org.json.simple.JSONValue
import kotlin.collections.iterator

class JsonObject {
    internal var jsonObject: JSONObject

    constructor() {
        jsonObject = JSONObject()
    }

    constructor(obj: JSONObject) {
        jsonObject = obj
    }

    constructor(map: Map<String, Any?>) {
        jsonObject = JSONObject()
        for( (k, v) in map) {
            when(v) {
                is Number -> jsonObject.set(k, v)
                is String -> jsonObject.set(k, v)
                is Boolean -> jsonObject.set(k ,v)
                else -> jsonObject.set(k, v?.toString())
            }
        }
    }

    constructor(init: JsonObject.() -> Unit) {
        jsonObject = JSONObject()
        this.init()
    }

    operator fun set(key: String, value: String?) {
        jsonObject.put(key, value)
    }

    operator fun set(key: String, value: Long?) {
        jsonObject.put(key, value)
    }

    operator fun set(key: String, value: Double?) {
        jsonObject.put(key, value)
    }

    operator fun set(key: String, value: Boolean?) {
        jsonObject.put(key, value)
    }

    operator fun set(key: String, code: JsonCode) {
        jsonObject.put(key, code)
    }

    fun setNull(key: String) {
        jsonObject.put(key, null)
    }

    operator fun set(key: String, value: JsonObject?) {
        jsonObject.put(key, value?.jsonObject)
    }

    operator fun set(key: String, value: JsonArray?) {
        jsonObject.put(key, value?.jsonArray)
    }

    override fun toString(): String {
        return jsonObject.toString()
    }

    fun toJSONObject(): JSONObject {
        return jsonObject
    }

    fun getString(key: String): String? {
        return jsonObject.get(key)?.toString()
    }

    fun getLong(key: String): Long? {
        return when(val value = jsonObject.get(key)) {
            is Long -> value
            is Number -> value.toLong()
            is String -> value.toLongOrNull()
            is Any -> value.toString().toLongOrNull()
            else -> null
        }
    }

    fun getDouble(key: String): Double? {
        return when(val value = jsonObject.get(key)) {
            is Double -> value
            is Number -> value.toDouble()
            is String -> value.toDoubleOrNull()
            is Any -> value.toString().toDoubleOrNull()
            else -> null
        }
    }

    fun getBoolean(key: String): Boolean? {
        return when(val value = jsonObject.get(key)) {
            is Boolean -> value
            is String -> value.toBooleanStrictOrNull()
            is Any -> value.toString().toBooleanStrictOrNull()
            else -> null
        }
    }

    fun getObject(key: String): JsonObject? {
        return when(val value = jsonObject.get(key)) {
            is JSONObject -> JsonObject(value)
            else -> null
        }
    }

    fun getArray(key: String): JsonArray? {
        return when(val value = jsonObject.get(key)) {
            is JSONArray -> JsonArray(value)
            else -> null
        }
    }

    companion object {
        fun parse(message: String): JsonObject {
            val obj = JSONValue.parse(message) as JSONObject
            return JsonObject(obj)
        }
    }
}
