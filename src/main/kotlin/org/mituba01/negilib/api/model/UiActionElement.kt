package org.mituba01.negilib.api.model

import net.kyori.adventure.text.Component
import kotlin.jvm.JvmSynthetic

/** One interactive element. This type deliberately carries no action behaviour. */
class UiActionElement private constructor(builder: Builder) {
    private val id: UiElementId = requireNotNull(builder.id) { "id" }
    private val label: Component = requireNotNull(builder.label) { "label" }
    private val description: Component? = builder.description
    private val tooltip: Component? = builder.tooltip
    private val item: UiItemSpec? = builder.item
    private val logicalOrder: Int = builder.logicalOrder
    private val logicalPosition: UiPosition? = builder.logicalPosition
    private val enabled: Boolean = builder.enabled
    private val layout: UiElementLayoutHints = builder.layout ?: UiElementLayoutHints.none()

    fun id(): UiElementId = id

    fun label(): Component = label

    fun description(): Component? = description

    /** Supplemental text shown on hover or focus when supported by the backend. */
    fun tooltip(): Component? = tooltip

    fun item(): UiItemSpec? = item

    fun logicalOrder(): Int = logicalOrder

    fun logicalPosition(): UiPosition? = logicalPosition

    fun enabled(): Boolean = enabled

    fun layout(): UiElementLayoutHints = layout

    override fun toString(): String = "UiActionElement[$id]"

    class Builder private constructor(id: UiElementId, label: Component) {
        @get:JvmSynthetic internal val id: UiElementId = requireNotNull(id) { "id" }
        @get:JvmSynthetic @set:JvmSynthetic internal var label: Component = requireNotNull(label) { "label" }
        @get:JvmSynthetic @set:JvmSynthetic internal var description: Component? = null
        @get:JvmSynthetic @set:JvmSynthetic internal var tooltip: Component? = null
        @get:JvmSynthetic @set:JvmSynthetic internal var item: UiItemSpec? = null
        @get:JvmSynthetic @set:JvmSynthetic internal var logicalOrder: Int = 0
        @get:JvmSynthetic @set:JvmSynthetic internal var logicalPosition: UiPosition? = null
        @get:JvmSynthetic @set:JvmSynthetic internal var enabled: Boolean = true
        @get:JvmSynthetic @set:JvmSynthetic internal var layout: UiElementLayoutHints? = null

        fun label(value: Component): Builder {
            label = requireNotNull(value) { "label" }
            return this
        }

        fun description(value: Component?): Builder { description = value; return this }
        fun tooltip(value: Component?): Builder { tooltip = value; return this }
        fun item(value: UiItemSpec?): Builder { item = value; return this }
        fun logicalOrder(value: Int): Builder { logicalOrder = value; return this }
        fun logicalPosition(value: UiPosition?): Builder { logicalPosition = value; return this }
        fun enabled(value: Boolean): Builder { enabled = value; return this }
        fun layout(value: UiElementLayoutHints?): Builder { layout = value; return this }

        fun build(): UiActionElement = UiActionElement(this)

        companion object {
            @JvmStatic
            @JvmSynthetic
            internal fun create(id: UiElementId, label: Component): Builder = Builder(id, label)
        }
    }

    companion object {
        @JvmStatic
        fun builder(id: UiElementId, label: Component): Builder = Builder.create(id, label)
    }
}
