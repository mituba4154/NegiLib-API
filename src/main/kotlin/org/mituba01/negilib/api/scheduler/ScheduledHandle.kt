package org.mituba01.negilib.api.scheduler

import kotlin.jvm.JvmField

/** Cancellable handle for a scheduled task. */
fun interface ScheduledHandle {
    fun cancel()

    companion object {
        @JvmField
        val NOOP: ScheduledHandle = ScheduledHandle { }
    }
}
