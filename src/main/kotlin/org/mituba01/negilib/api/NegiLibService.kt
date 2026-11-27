package org.mituba01.negilib.api

import org.bukkit.entity.Player
import org.mituba01.negilib.api.appearance.ItemAppearanceCompiler
import org.mituba01.negilib.api.capability.UiCapabilities
import org.mituba01.negilib.api.interaction.CloseReason
import org.mituba01.negilib.api.model.UiDocument
import org.mituba01.negilib.api.model.UiDocumentId
import org.mituba01.negilib.api.renderer.RenderRequest
import org.mituba01.negilib.api.renderer.RenderResult
import org.mituba01.negilib.api.renderer.RendererRegistry
import org.mituba01.negilib.api.scheduler.NegiScheduler
import org.mituba01.negilib.api.session.UiSession
import org.mituba01.negilib.api.session.UiSessionId
import java.util.Optional
import java.util.UUID
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionStage

/** The service NegiLib publishes through the Bukkit ServicesManager. */
interface NegiLibService {
    fun apiMajorVersion(): Int

    fun apiMinorVersion(): Int

    fun implementationVersion(): String

    /** Capabilities of the server as a whole. */
    fun serverCapabilities(): UiCapabilities

    /** Capabilities available for one player. */
    fun capabilities(player: Player): UiCapabilities

    fun rendererRegistry(): RendererRegistry

    fun scheduler(): NegiScheduler

    /** Shared appearance compiler, when the asset pipeline is active. */
    fun appearanceCompiler(): Optional<ItemAppearanceCompiler> = Optional.empty()

    /** Schedules appearance preparation without blocking the player/entity thread. */
    fun prepare(document: UiDocument): CompletionStage<Void> = CompletableFuture.completedFuture(null)

    /** Opens a document. Render problems are reported through [RenderResult.failure]. */
    fun open(request: RenderRequest): CompletionStage<RenderResult>

    /** Cancels an appearance-preparing open without closing the player's currently active UI. */
    fun cancelPendingOpen(playerId: UUID) {}

    /** Closes a session if it is still active. Safe to call for unknown or stale ids. */
    fun close(sessionId: UiSessionId, reason: CloseReason)

    /** Closes whatever the player currently has open, if anything. */
    fun closeForPlayer(playerId: UUID, reason: CloseReason)

    /**
     * Closes every active session that shows [documentId], for example after permissions changed.
     * Returns the number of sessions closed. Older implementations may not support this and return 0.
     */
    fun closeForDocument(documentId: UiDocumentId, reason: CloseReason): Int = 0

    fun session(sessionId: UiSessionId): Optional<UiSession>

    fun activeSession(playerId: UUID): Optional<UiSession>
}
