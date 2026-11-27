package org.mituba01.negilib.api.model

import net.kyori.adventure.text.Component
import kotlin.jvm.JvmSynthetic

/** Backend-neutral description of one Minecraft item. */
class UiItemSpec private constructor(builder: Builder) {
    private val materialKey: String = requireNotNull(builder.materialKey) { "materialKey" }
    private val amount: Int = builder.amount
    private val name: Component? = builder.name
    private val lore: List<Component> = java.util.List.copyOf(builder.lore)
    private val customModelData: Int? = builder.customModelData
    private val base64Head: String? = builder.base64Head
    private val glint: Boolean? = builder.glint
    private val components: UiItemComponents = builder.components ?: UiItemComponents.empty()

    /** Namespaced or plain material key, for example minecraft:diamond or DIAMOND. */
    fun materialKey(): String = materialKey

    fun amount(): Int = amount

    fun name(): Component? = name

    fun lore(): List<Component> = lore

    fun customModelData(): Int? = customModelData

    fun base64Head(): String? = base64Head

    fun glint(): Boolean? = glint

    fun components(): UiItemComponents = components

    fun toBuilder(): Builder = Builder.create(materialKey)
        .amount(amount)
        .name(name)
        .lore(lore)
        .customModelData(customModelData)
        .base64Head(base64Head)
        .glint(glint)
        .components(components)

    override fun toString(): String = "UiItemSpec[$materialKey x$amount]"

    class Builder private constructor(materialKey: String) {
        @get:JvmSynthetic @set:JvmSynthetic internal var materialKey: String = requireNotNull(materialKey) { "materialKey" }
        @get:JvmSynthetic @set:JvmSynthetic internal var amount: Int = 1
        @get:JvmSynthetic @set:JvmSynthetic internal var name: Component? = null
        @get:JvmSynthetic @set:JvmSynthetic internal var lore: MutableList<Component> = ArrayList()
        @get:JvmSynthetic @set:JvmSynthetic internal var customModelData: Int? = null
        @get:JvmSynthetic @set:JvmSynthetic internal var base64Head: String? = null
        @get:JvmSynthetic @set:JvmSynthetic internal var glint: Boolean? = null
        @get:JvmSynthetic @set:JvmSynthetic internal var components: UiItemComponents? = null

        fun materialKey(value: String): Builder {
            materialKey = requireNotNull(value) { "materialKey" }
            return this
        }

        fun amount(value: Int): Builder { amount = maxOf(1, value); return this }

        fun name(value: Component?): Builder { name = value; return this }

        @kotlin.jvm.JvmSuppressWildcards
        fun lore(value: List<Component>?): Builder {
            lore = if (value == null) ArrayList() else ArrayList(value)
            return this
        }

        fun addLore(line: Component): Builder {
            lore.add(requireNotNull(line) { "line" })
            return this
        }

        fun customModelData(value: Int?): Builder { customModelData = value; return this }
        fun base64Head(value: String?): Builder { base64Head = value; return this }
        fun glint(value: Boolean?): Builder { glint = value; return this }
        fun components(value: UiItemComponents?): Builder { components = value; return this }

        fun build(): UiItemSpec = UiItemSpec(this)

        companion object {
            @JvmStatic
            @JvmSynthetic
            internal fun create(materialKey: String): Builder = Builder(materialKey)
        }
    }

    companion object {
        @JvmStatic
        fun builder(materialKey: String): Builder = Builder.create(materialKey)
    }
}
