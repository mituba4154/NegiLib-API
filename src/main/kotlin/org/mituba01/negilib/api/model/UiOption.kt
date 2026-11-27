package org.mituba01.negilib.api.model

import net.kyori.adventure.text.Component
import org.jetbrains.annotations.NotNull
import kotlin.jvm.JvmRecord

@JvmRecord
data class UiOption(
    @field:NotNull val id: String,
    @field:NotNull val display: Component,
    val initial: Boolean,
) {
    override fun toString(): String = "UiOption[id=$id, display=$display, initial=$initial]"
}
