package org.mituba01.negilib.api.renderer

import org.bukkit.entity.Player
import org.jetbrains.annotations.NotNull
import org.mituba01.negilib.api.capability.UiCapabilities
import org.mituba01.negilib.api.model.UiDocument
import kotlin.jvm.JvmRecord

/** Everything a renderer needs to decide whether it can show a document. */
@JvmRecord
data class RenderContext(
    @field:NotNull val player: Player,
    @field:NotNull val document: UiDocument,
    @field:NotNull val mode: PresentationMode,
    @field:NotNull val capabilities: UiCapabilities,
) {
    override fun toString(): String =
        "RenderContext[player=$player, document=$document, mode=$mode, capabilities=$capabilities]"
}
