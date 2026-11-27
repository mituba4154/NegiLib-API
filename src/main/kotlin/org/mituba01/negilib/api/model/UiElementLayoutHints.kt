package org.mituba01.negilib.api.model

import org.jetbrains.annotations.Nullable
import kotlin.jvm.JvmRecord

/** Optional presentation hints for one element. */
@JvmRecord
data class UiElementLayoutHints(
    @field:Nullable val inventorySlot: Int?,
    @field:Nullable val width: Int?,
) {
    override fun toString(): String = "UiElementLayoutHints[inventorySlot=$inventorySlot, width=$width]"

    companion object {
        private val NONE = UiElementLayoutHints(null, null)

        @JvmStatic
        fun none(): UiElementLayoutHints = NONE

        @JvmStatic
        fun inventorySlot(slot: Int): UiElementLayoutHints = UiElementLayoutHints(slot, null)
    }
}
