package com.objectzen.web.storage

interface ServerStorageListener {
    fun objectUpdated(obj: Any)
}