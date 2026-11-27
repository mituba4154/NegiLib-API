package org.mituba01.negilib.api.renderer

import org.mituba01.negilib.api.session.UiSessionId
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable
import kotlin.jvm.JvmRecord

/** Outcome of a render request. Failures are reported, never thrown. */
@JvmRecord
data class RenderResult(
    val success: Boolean,
    @field:Nullable val sessionId: UiSessionId?,
    @field:Nullable val rendererId: RendererId?,
    @field:Nullable val failure: RenderFailure?,
    @field:NotNull val detail: String,
) {
    override fun toString(): String =
        "RenderResult[success=$success, sessionId=$sessionId, rendererId=$rendererId, failure=$failure, detail=$detail]"

    companion object {
        @JvmStatic
        fun success(sessionId: UiSessionId, rendererId: RendererId): RenderResult =
            RenderResult(true, sessionId, rendererId, null, "")

        @JvmStatic
        fun failure(failure: RenderFailure, detail: String): RenderResult =
            RenderResult(false, null, null, failure, detail)
    }
}
