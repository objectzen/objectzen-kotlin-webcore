package com.objectzen.web.storage

import jetbrains.exodus.entitystore.PersistentEntityStore
import jetbrains.exodus.entitystore.PersistentEntityStores
import jetbrains.exodus.entitystore.StoreTransaction
import java.io.File

object ServerStorage {
    private val storeName = System.getProperty("datastore.name") ?: "server.store"
    private val store: PersistentEntityStore = PersistentEntityStores.newInstance(System.getProperty("user.dir") + File.separator + storeName)
    private val storageListeners = mutableSetOf<ServerStorageListener>()

    init {
        Runtime.getRuntime().addShutdownHook(Thread {
            store.close()
        })
    }

    fun addListener(listener: ServerStorageListener) {
        storageListeners.add(listener)
    }

    fun removeListener(listener: ServerStorageListener) {
        storageListeners.remove(listener)
    }

    fun callUpdateListeners(obj: Any) {
        storageListeners.forEach {
            runCatching { it.objectUpdated(obj) }.onFailure { it.printStackTrace() }
        }
    }

    fun callDeleteListeners(obj: Any) {
        storageListeners.forEach {
            runCatching { it.objectDeleted(obj) }.onFailure { it.printStackTrace() }
        }
    }

    fun <T> computeInTransaction(init: (StoreTransaction) -> T): T {
        return store.computeInTransaction { txn -> init(txn) }
    }

}