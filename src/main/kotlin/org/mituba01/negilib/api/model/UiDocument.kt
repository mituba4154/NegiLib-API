package org.mituba01.negilib.api.model

import net.kyori.adventure.text.Component
import java.util.HashSet
import java.util.LinkedHashMap
import java.util.Optional
import kotlin.jvm.JvmSynthetic

/** Immutable, backend-neutral description of one screen. */
class UiDocument private constructor(builder: Builder) {
    private val id: UiDocumentId = requireNotNull(builder.id) { "id" }
    private val revision: Long = builder.revision
    private val title: Component = requireNotNull(builder.title) { "title" }
    private val body: List<UiBodyElement> = java.util.List.copyOf(builder.body)
    private val inputs: List<UiInputSpec> = java.util.List.copyOf(builder.inputs)
    private val actions: List<UiActionElement> = java.util.List.copyOf(builder.actions)
    private val layout: UiLayoutHints = builder.layout ?: UiLayoutHints.defaults()
    private val metadata: Map<String, String> = java.util.Map.copyOf(builder.metadata)

    init {
        validateUniqueIds()
    }

    private fun validateUniqueIds() {
        val elementIds = HashSet<String>()
        for (action in actions) {
            require(elementIds.add(action.id().value)) {
                "duplicate element id '${action.id()}' in document $id"
            }
        }
        val inputIds = HashSet<String>()
        for (input in inputs) {
            require(inputIds.add(input.id())) { "duplicate input id '${input.id()}' in document $id" }
        }
    }

    fun id(): UiDocumentId = id

    /** Monotonic revision of the producing definition; used to reject stale interactions. */
    fun revision(): Long = revision

    fun title(): Component = title

    fun body(): List<UiBodyElement> = body

    fun inputs(): List<UiInputSpec> = inputs

    fun actions(): List<UiActionElement> = actions

    fun layout(): UiLayoutHints = layout

    fun metadata(): Map<String, String> = metadata

    fun findAction(elementId: UiElementId): Optional<UiActionElement> =
        actions.stream().filter { action -> action.id() == elementId }.findFirst()

    override fun toString(): String = "UiDocument[$id@$revision, actions=${actions.size}]"

    class Builder private constructor(id: UiDocumentId, title: Component) {
        @get:JvmSynthetic internal val id: UiDocumentId = requireNotNull(id) { "id" }
        @get:JvmSynthetic @set:JvmSynthetic internal var title: Component = requireNotNull(title) { "title" }
        @get:JvmSynthetic @set:JvmSynthetic internal var revision: Long = 0
        @get:JvmSynthetic internal val body = ArrayList<UiBodyElement>()
        @get:JvmSynthetic internal val inputs = ArrayList<UiInputSpec>()
        @get:JvmSynthetic internal val actions = ArrayList<UiActionElement>()
        @get:JvmSynthetic @set:JvmSynthetic internal var layout: UiLayoutHints? = null
        @get:JvmSynthetic internal val metadata = LinkedHashMap<String, String>()

        fun title(value: Component): Builder {
            title = requireNotNull(value) { "title" }
            return this
        }

        fun revision(value: Long): Builder { revision = value; return this }

        fun addBody(element: UiBodyElement): Builder {
            body.add(requireNotNull(element) { "element" })
            return this
        }

        fun addInput(input: UiInputSpec): Builder {
            inputs.add(requireNotNull(input) { "input" })
            return this
        }

        fun addAction(action: UiActionElement): Builder {
            actions.add(requireNotNull(action) { "action" })
            return this
        }

        fun layout(value: UiLayoutHints?): Builder { layout = value; return this }

        fun metadata(key: String, value: String): Builder {
            metadata[requireNotNull(key) { "key" }] = requireNotNull(value) { "value" }
            return this
        }

        fun build(): UiDocument = UiDocument(this)

        companion object {
            @JvmStatic
            @JvmSynthetic
            internal fun create(id: UiDocumentId, title: Component): Builder = Builder(id, title)
        }
    }

    companion object {
        @JvmStatic
        fun builder(id: UiDocumentId, title: Component): Builder = Builder.create(id, title)
    }
}
