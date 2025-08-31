package com.objectzen.web.storage

import jetbrains.exodus.entitystore.Entity

class EntitySaverAdapter(val entity: Entity) : EntitySaver {
    override fun setProperty(propertyName: String, value: Comparable<*>): Boolean {
        return entity.setProperty(propertyName, value)
    }

    override fun deleteProperty(propertyName: String): Boolean {
        return entity.deleteProperty(propertyName)
    }
}