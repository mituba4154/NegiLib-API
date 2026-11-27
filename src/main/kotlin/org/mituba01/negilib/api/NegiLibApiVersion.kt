package org.mituba01.negilib.api

/** Semantic version of the NegiLib API contract. */
class NegiLibApiVersion private constructor() {
    companion object {
        const val MAJOR: Int = 1
        const val MINOR: Int = 0

        @JvmStatic
        fun isCompatible(requiredMajor: Int, requiredMinor: Int): Boolean =
            MAJOR == requiredMajor && MINOR >= requiredMinor
    }
}
