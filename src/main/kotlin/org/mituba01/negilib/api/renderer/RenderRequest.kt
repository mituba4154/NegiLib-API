package org.mituba01.negilib.api.renderer

import org.bukkit.entity.Player
import org.mituba01.negilib.api.interaction.UiSessionListener
import org.mituba01.negilib.api.model.UiDocument
import kotlin.jvm.JvmSynthetic

/** A request to show one document to one player. */
class RenderRequest private constructor(builder: Builder) {
    private val player: Player = requireNotNull(builder.player) { "player" }
    private val document: UiDocument = requireNotNull(builder.document) { "document" }
    private val mode: PresentationMode = builder.mode
    private val allowFallback: Boolean = builder.allowFallback
    private val preferredRenderer: RendererId? = builder.preferredRenderer
    private val listener: UiSessionListener = requireNotNull(builder.listener) { "listener" }

    fun player(): Player = player

    fun document(): UiDocument = document

    fun mode(): PresentationMode = mode

    fun allowFallback(): Boolean = allowFallback

    fun preferredRenderer(): RendererId? = preferredRenderer

    fun listener(): UiSessionListener = listener

    class Builder private constructor(
        player: Player,
        document: UiDocument,
        listener: UiSessionListener,
    ) {
        @get:JvmSynthetic internal val player: Player = player
        @get:JvmSynthetic internal val document: UiDocument = document
        @get:JvmSynthetic internal val listener: UiSessionListener = listener
        @get:JvmSynthetic @set:JvmSynthetic internal var mode: PresentationMode = PresentationMode.INVENTORY
        @get:JvmSynthetic @set:JvmSynthetic internal var allowFallback: Boolean = true
        @get:JvmSynthetic @set:JvmSynthetic internal var preferredRenderer: RendererId? = null

        fun mode(value: PresentationMode): Builder {
            mode = requireNotNull(value) { "mode" }
            return this
        }

        fun allowFallback(value: Boolean): Builder { allowFallback = value; return this }

        fun preferredRenderer(value: RendererId?): Builder { preferredRenderer = value; return this }

        fun build(): RenderRequest = RenderRequest(this)

        companion object {
            @JvmStatic
            @JvmSynthetic
            internal fun create(player: Player, document: UiDocument, listener: UiSessionListener): Builder =
                Builder(player, document, listener)
        }
    }

    companion object {
        @JvmStatic
        fun builder(player: Player, document: UiDocument, listener: UiSessionListener): Builder =
            Builder.create(player, document, listener)
    }
}
