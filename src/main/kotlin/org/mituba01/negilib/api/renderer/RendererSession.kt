package org.mituba01.negilib.api.renderer

import org.mituba01.negilib.api.interaction.CloseReason
import org.mituba01.negilib.api.session.UiSessionId

/** Handle to one open UI owned by a renderer. */
interface RendererSession {
    fun sessionId(): UiSessionId

    fun rendererId(): RendererId

    /** Closes the backend UI at most once on a thread that may touch the player. */
    fun close(reason: CloseReason)
}
