package org.mituba01.negilib.api.model

import org.jetbrains.annotations.Nullable
import kotlin.jvm.JvmField
import kotlin.jvm.JvmRecord

/** Modern item component values that may or may not exist on the running server. */
@JvmRecord
data class UiItemComponents(
    @field:Nullable val unbreakable: Boolean?,
    @field:Nullable val maxStackSize: Int?,
    @field:Nullable val damage: Int?,
    @field:Nullable val maxDamage: Int?,
    @field:Nullable val repairCost: Int?,
    @field:Nullable val rarity: String?,
    @field:Nullable val itemModel: String?,
    @field:Nullable val hideTooltip: Boolean?,
    @field:Nullable val enchantmentGlintOverride: Boolean?,
) {
    fun isEmpty(): Boolean = this == EMPTY

    fun toBuilder(): Builder = Builder.create()
        .unbreakable(unbreakable)
        .maxStackSize(maxStackSize)
        .damage(damage)
        .maxDamage(maxDamage)
        .repairCost(repairCost)
        .rarity(rarity)
        .itemModel(itemModel)
        .hideTooltip(hideTooltip)
        .enchantmentGlintOverride(enchantmentGlintOverride)

    override fun toString(): String =
        "UiItemComponents[unbreakable=$unbreakable, maxStackSize=$maxStackSize, damage=$damage, maxDamage=$maxDamage, repairCost=$repairCost, rarity=$rarity, itemModel=$itemModel, hideTooltip=$hideTooltip, enchantmentGlintOverride=$enchantmentGlintOverride]"

    class Builder() {
        private var unbreakable: Boolean? = null
        private var maxStackSize: Int? = null
        private var damage: Int? = null
        private var maxDamage: Int? = null
        private var repairCost: Int? = null
        private var rarity: String? = null
        private var itemModel: String? = null
        private var hideTooltip: Boolean? = null
        private var enchantmentGlintOverride: Boolean? = null

        fun unbreakable(value: Boolean?): Builder { this.unbreakable = value; return this }
        fun maxStackSize(value: Int?): Builder { this.maxStackSize = value; return this }
        fun damage(value: Int?): Builder { this.damage = value; return this }
        fun maxDamage(value: Int?): Builder { this.maxDamage = value; return this }
        fun repairCost(value: Int?): Builder { this.repairCost = value; return this }
        fun rarity(value: String?): Builder { this.rarity = value; return this }
        fun itemModel(value: String?): Builder { this.itemModel = value; return this }
        fun hideTooltip(value: Boolean?): Builder { this.hideTooltip = value; return this }
        fun enchantmentGlintOverride(value: Boolean?): Builder {
            this.enchantmentGlintOverride = value
            return this
        }

        fun build(): UiItemComponents = UiItemComponents(
            unbreakable, maxStackSize, damage, maxDamage, repairCost,
            rarity, itemModel, hideTooltip, enchantmentGlintOverride,
        )

        companion object {
            @JvmStatic
            @JvmSynthetic
            internal fun create(): Builder = Builder()
        }
    }

    companion object {
        private val EMPTY = UiItemComponents(null, null, null, null, null, null, null, null, null)

        @JvmStatic
        fun empty(): UiItemComponents = EMPTY

        @JvmStatic
        fun builder(): Builder = Builder.create()
    }
}
