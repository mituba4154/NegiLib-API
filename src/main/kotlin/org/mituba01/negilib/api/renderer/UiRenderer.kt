package org.mituba01.negilib.api.renderer

import org.bukkit.entity.Player
import org.mituba01.negilib.api.capability.UiCapabilities
import org.mituba01.negilib.api.session.UiSessionId

/** A backend that can present UI documents. */
interface UiRenderer {
    fun rendererId(): RendererId

    fun kind(): RendererKind

    /** Capabilities this renderer contributes when it is the selected backend. */
    fun capabilities(): UiCapabilities

    /** Cheap check; must not touch the player or open anything. */
    fun supports(context: RenderContext): Boolean

    /** Player-only capability probe used before a document exists. */
    fun supports(player: Player): Boolean = health() != RendererHealth.UNAVAILABLE

    /** Opens the UI on a thread that may touch the player. */
    @Throws(Exception::class)
    fun open(context: RenderContext, sessionId: UiSessionId, sink: UiInteractionSink): RendererSession

    fun health(): RendererHealth = RendererHealth.HEALTHY
}
