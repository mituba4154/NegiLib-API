package org.mituba01.negilib.api.renderer

import org.mituba01.negilib.api.interaction.CloseReason
import org.mituba01.negilib.api.interaction.InteractionType
import org.mituba01.negilib.api.model.UiElementId

/** The only channel a renderer has back into NegiLib. */
interface UiInteractionSink {
    /** Reports an interaction for session validation and dispatch. */
    fun submit(elementId: UiElementId, interactionType: InteractionType, inputValues: Map<String, String>)

    /** Reports that the backend closed the UI on its own. */
    fun backendClosed(reason: CloseReason)
}
