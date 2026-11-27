package org.mituba01.negilib.api.session

import java.util.UUID
import org.jetbrains.annotations.NotNull
import kotlin.jvm.JvmRecord

/** Identity of one open UI, independent of the host plugin's own session model. */
@JvmRecord
data class UiSessionId(@field:NotNull val value: UUID) {
    companion object {
        @JvmStatic
        fun random(): UiSessionId = UiSessionId(UUID.randomUUID())
    }

    override fun toString(): String = value.toString()
}
