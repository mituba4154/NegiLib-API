package org.mituba01.negilib.api.model

import org.jetbrains.annotations.Nullable
import kotlin.jvm.JvmRecord

/** Document level presentation hints shared by every backend. */
@JvmRecord
data class UiLayoutHints(
    @field:Nullable val inventorySize: Int?,
    @field:Nullable val inventoryBackground: UiItemSpec?,
    @field:Nullable val nativeColumns: Int?,
    @field:Nullable val nativeButtonWidth: Int?,
    val canCloseWithEscape: Boolean,
    val pause: Boolean,
) {
    fun toBuilder(): Builder = Builder.create()
        .inventorySize(inventorySize)
        .inventoryBackground(inventoryBackground)
        .nativeColumns(nativeColumns)
        .nativeButtonWidth(nativeButtonWidth)
        .canCloseWithEscape(canCloseWithEscape)
        .pause(pause)

    override fun toString(): String =
        "UiLayoutHints[inventorySize=$inventorySize, inventoryBackground=$inventoryBackground, nativeColumns=$nativeColumns, nativeButtonWidth=$nativeButtonWidth, canCloseWithEscape=$canCloseWithEscape, pause=$pause]"

    class Builder() {
        private var inventorySize: Int? = null
        private var inventoryBackground: UiItemSpec? = null
        private var nativeColumns: Int? = null
        private var nativeButtonWidth: Int? = null
        private var canCloseWithEscape: Boolean = true
        private var pause: Boolean = false

        fun inventorySize(value: Int?): Builder { inventorySize = value; return this }
        fun inventoryBackground(value: UiItemSpec?): Builder { inventoryBackground = value; return this }
        fun nativeColumns(value: Int?): Builder { nativeColumns = value; return this }
        fun nativeButtonWidth(value: Int?): Builder { nativeButtonWidth = value; return this }
        fun canCloseWithEscape(value: Boolean): Builder { canCloseWithEscape = value; return this }
        fun pause(value: Boolean): Builder { pause = value; return this }

        fun build(): UiLayoutHints = UiLayoutHints(
            inventorySize, inventoryBackground, nativeColumns, nativeButtonWidth, canCloseWithEscape, pause,
        )

        companion object {
            @JvmStatic
            @JvmSynthetic
            internal fun create(): Builder = Builder()
        }
    }

    companion object {
        private val DEFAULTS = UiLayoutHints(null, null, null, null, true, false)

        @JvmStatic
        fun defaults(): UiLayoutHints = DEFAULTS

        @JvmStatic
        fun builder(): Builder = Builder.create()
    }
}
