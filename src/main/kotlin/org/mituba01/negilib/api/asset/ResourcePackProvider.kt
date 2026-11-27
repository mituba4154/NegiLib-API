package org.mituba01.negilib.api.asset

interface ResourcePackProvider {
    fun revision(): String

    fun sources(): List<ResourcePackSource>
}
