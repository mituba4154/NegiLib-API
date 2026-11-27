package org.mituba01.negilib.api.appearance

import java.util.Optional
import java.util.concurrent.CompletionStage

interface ItemAppearanceCompiler : AutoCloseable {
    fun compile(snapshot: ItemAppearanceSnapshot): CompletionStage<ResolvedItemAppearance>

    fun prewarm(snapshots: Collection<ItemAppearanceSnapshot>): CompletionStage<Void>

    fun cached(snapshot: ItemAppearanceSnapshot): Optional<ResolvedItemAppearance>

    /** Returns a cached result or representative without waiting or performing asset generation. */
    fun cachedOrRepresentative(snapshot: ItemAppearanceSnapshot): Optional<ResolvedItemAppearance> = cached(snapshot)

    fun packRevision(): String

    override fun close()
}
