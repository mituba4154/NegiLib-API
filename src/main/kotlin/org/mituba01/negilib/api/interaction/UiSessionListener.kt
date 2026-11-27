package org.mituba01.negilib.api.interaction

import org.mituba01.negilib.api.session.UiSessionId

/** Callback surface handed to NegiLib when a document is opened. */
interface UiSessionListener {
    /** Called on the player's scheduler thread with an already validated interaction. */
    fun onInteraction(interaction: UiInteraction)

    /** Called once per session when it stops being active. */
    fun onClose(sessionId: UiSessionId, reason: CloseReason) {}
}
