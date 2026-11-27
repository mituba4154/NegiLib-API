package org.mituba01.negilib.api.model

import kotlin.jvm.JvmRecord

/** One-based logical grid position; backends are free to ignore it. */
@JvmRecord
data class UiPosition(val column: Int, val row: Int) {
    init {
        require(column >= 1) { "column must be at least 1" }
        require(row >= 1) { "row must be at least 1" }
    }

    override fun toString(): String = "UiPosition[column=$column, row=$row]"
}
