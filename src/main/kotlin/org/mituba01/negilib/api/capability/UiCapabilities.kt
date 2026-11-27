package org.mituba01.negilib.api.capability

import java.util.Collections
import java.util.EnumSet
import kotlin.jvm.JvmSuppressWildcards

/** Immutable capability snapshot. */
@JvmSuppressWildcards
class UiCapabilities private constructor(capabilities: Set<UiCapability>) {
    private val capabilities: Set<UiCapability> = Collections.unmodifiableSet(
        EnumSet.noneOf(UiCapability::class.java).apply { addAll(capabilities) },
    )

    fun has(capability: UiCapability): Boolean = capabilities.contains(capability)

    fun hasAll(vararg required: UiCapability): Boolean = required.all(capabilities::contains)

    fun all(): Set<UiCapability> = capabilities

    fun with(vararg additional: UiCapability): UiCapabilities =
        of(EnumSet.noneOf(UiCapability::class.java).apply {
            addAll(capabilities)
            addAll(additional)
        })

    override fun toString(): String = "UiCapabilities$capabilities"

    companion object {
        private val EMPTY = UiCapabilities(emptySet())

        @JvmStatic
        fun none(): UiCapabilities = EMPTY

        @JvmStatic
        fun of(capabilities: Set<UiCapability>): UiCapabilities =
            if (capabilities.isEmpty()) EMPTY else UiCapabilities(capabilities)

        @JvmStatic
        fun of(vararg capabilities: UiCapability): UiCapabilities =
            of(EnumSet.noneOf(UiCapability::class.java).apply { addAll(capabilities) })
    }
}
