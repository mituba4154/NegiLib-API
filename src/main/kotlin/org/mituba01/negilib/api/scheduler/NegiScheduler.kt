package org.mituba01.negilib.api.scheduler

import org.bukkit.Location
import org.bukkit.entity.Entity
import org.bukkit.entity.Player

/** Region-aware scheduler. */
interface NegiScheduler {
    /** Runs on the thread that owns the player. */
    fun runForPlayer(player: Player, task: Runnable)

    /** Returns true when the calling thread may already touch the player. */
    fun ownsCurrentThread(player: Player): Boolean

    /** Runs on the thread that owns the entity. */
    fun runForEntity(entity: Entity, task: Runnable)

    /** Runs on the thread that owns the region containing the location. */
    fun runAtLocation(location: Location, task: Runnable)

    /** Runs on the global region thread. */
    fun runGlobal(task: Runnable)

    /** Runs off the server threads. */
    fun runAsync(task: Runnable)

    fun runDelayedForPlayer(player: Player, delayTicks: Long, task: Runnable): ScheduledHandle

    fun runDelayedGlobal(delayTicks: Long, task: Runnable): ScheduledHandle

    fun repeatForPlayer(player: Player, delayTicks: Long, periodTicks: Long, task: Runnable): ScheduledHandle

    fun repeatGlobal(delayTicks: Long, periodTicks: Long, task: Runnable): ScheduledHandle
}
