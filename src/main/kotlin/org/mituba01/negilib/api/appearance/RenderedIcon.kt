package org.mituba01.negilib.api.appearance

import java.nio.file.Path
import kotlin.jvm.JvmRecord

@JvmRecord
data class RenderedIcon(val assetId: String?, val png: Path?, val width: Int, val height: Int, val contentHash: String?) {
    override fun toString(): String =
        "RenderedIcon[assetId=$assetId, png=$png, width=$width, height=$height, contentHash=$contentHash]"
}
