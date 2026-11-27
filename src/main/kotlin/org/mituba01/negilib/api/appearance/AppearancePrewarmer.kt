package org.mituba01.negilib.api.appearance

import org.mituba01.negilib.api.model.UiDocument
import java.util.concurrent.CompletionStage

fun interface AppearancePrewarmer {
    fun prepare(document: UiDocument): CompletionStage<Void>
}
