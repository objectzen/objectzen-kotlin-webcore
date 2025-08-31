package com.objectzen.web.storage

import org.json.simple.JSONObject

class EntitySaverJson(val obj: JSONObject) : EntitySaver {
    override fun setProperty(propertyName: String, value: Comparable<*>): Boolean {
        obj.set(propertyName, value)
        return true
    }

    override fun deleteProperty(propertyName: String): Boolean {
        obj.remove(propertyName)
        return true
    }
}