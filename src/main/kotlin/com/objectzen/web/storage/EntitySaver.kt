package com.objectzen.web.storage

interface EntitySaver {
    fun setProperty(propertyName: String, value: Comparable<*>): Boolean
    fun deleteProperty(propertyName: String): Boolean
}