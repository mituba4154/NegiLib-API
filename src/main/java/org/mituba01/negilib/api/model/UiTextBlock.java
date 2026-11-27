package org.mituba01.negilib.api.model;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Objects;

/** Javaのsealed interfaceの直接実装として保持するRecord。 */
public record UiTextBlock(@NotNull Component text, @Nullable Integer width) implements UiBodyElement {
    public UiTextBlock {
        text = Objects.requireNonNull(text, "text");
    }

    @NotNull
    public static UiTextBlock of(@NotNull Component text) {
        return new UiTextBlock(text, null);
    }
}
