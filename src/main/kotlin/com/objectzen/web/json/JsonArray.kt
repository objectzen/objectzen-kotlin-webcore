package com.objectzen.web.json

import org.json.simple.JSONArray
import org.json.simple.JSONObject

class JsonArray {
    var jsonArray: JSONArray

    constructor() {
        jsonArray = JSONArray()
    }

    constructor(array: JSONArray) {
        jsonArray = array
    }

    constructor(init: JsonArray.() -> Unit) {
        jsonArray = JSONArray()
        this.init()
    }

    fun addAll(array: JsonArray) {
        jsonArray.addAll(array.jsonArray)
    }

    fun addAll(array: JSONArray) {
        jsonArray.addAll(array)
    }

    fun add(value: String?) {
        jsonArray.add(value)
    }

    fun add(value: Long?) {
        jsonArray.add(value)
    }

    fun add(value: Double?) {
        jsonArray.add(value)
    }

    fun add(value: Boolean?) {
        jsonArray.add(value)
    }

    fun add(value: JsonObject?) {
        jsonArray.add(value?.jsonObject)
    }

    fun add(value: JsonArray?) {
        jsonArray.add(value?.jsonArray)
    }

    fun obj(init: JsonObject.() -> Unit) {
        val obj = JsonObject()
        obj.init()
        add(obj)
    }

    fun array(init: JsonArray.() -> Unit) {
        val arr = JsonArray()
        arr.init()
        add(arr)
    }

    fun size(): Int {
        return jsonArray.size
    }

    fun getString(idx: Int): String? {
        if (idx < jsonArray.size) {
            return jsonArray.get(idx)?.toString()
        }
        return null
    }

    fun getLong(idx: Int): Long? {
        if (idx < jsonArray.size) {
            val value = jsonArray.get(idx)
            return when(value) {
                is Long -> value
                is Number -> value.toLong()
                is Any -> value.toString().toLongOrNull()
                else -> null
            }
        }
        return null
    }

    fun getDouble(idx: Int): Double? {
        if (idx < jsonArray.size) {
            val value = jsonArray.get(idx)
            return when(value) {
                is Double -> value
                is Number -> value.toDouble()
                is Any -> value.toString().toDoubleOrNull()
                else -> null
            }
        }
        return null
    }

    fun getBoolean(idx: Int): Boolean? {
        if (idx < jsonArray.size) {
            val value = jsonArray.get(idx)
            return when(value) {
                is Boolean -> value
                is Any -> value.toString().toBooleanStrictOrNull()
                else -> null
            }
        }
        return null
    }

    fun getObject(idx: Int): JsonObject? {
        if (idx < jsonArray.size) {
            val value = jsonArray.get(idx)
            return when(value) {
                is JSONObject -> JsonObject(value)
                else -> null
            }
        }
        return null
    }

    fun getArray(idx: Int): JsonArray? {
        if (idx < jsonArray.size) {
            val value = jsonArray.get(idx)
            return when(value) {
                is JSONArray -> JsonArray(value)
                else -> null
            }
        }
        return null
    }

    fun range(): IntRange {
        return 0 until size()
    }

    override fun toString(): String {
        return jsonArray.toString()
    }

}