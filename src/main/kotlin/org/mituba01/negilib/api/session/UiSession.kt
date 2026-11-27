package org.mituba01.negilib.api.session

import org.mituba01.negilib.api.model.UiDocumentId
import org.mituba01.negilib.api.renderer.RendererId
import java.time.Instant
import java.util.UUID

/** Read-only view of an open UI. */
interface UiSession {
    fun sessionId(): UiSessionId

    fun playerId(): UUID

    fun documentId(): UiDocumentId

    fun revision(): Long

    fun rendererId(): RendererId

    fun createdAt(): Instant

    /** A session stops being active as soon as it is replaced, closed or invalidated. */
    fun active(): Boolean
}
