package org.mituba01.negilib.api.renderer

import org.bukkit.plugin.Plugin
import java.util.Optional

/** Registry of available renderers. */
interface RendererRegistry {
    /** @throws IllegalStateException when a renderer with the same id is already registered */
    fun register(owner: Plugin, renderer: UiRenderer)

    /** Returns true when a renderer was removed. */
    fun unregister(rendererId: RendererId): Boolean

    /** Removes every renderer owned by the plugin. */
    fun unregisterAll(owner: Plugin)

    fun find(rendererId: RendererId): Optional<UiRenderer>

    fun renderers(): Collection<UiRenderer>

    fun renderers(kind: RendererKind): Collection<UiRenderer>
}
