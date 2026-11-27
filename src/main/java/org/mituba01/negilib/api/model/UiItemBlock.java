package org.mituba01.negilib.api.model;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Objects;

/** Javaのsealed interfaceの直接実装として保持するRecord。 */
public record UiItemBlock(
        @NotNull UiItemSpec item,
        @Nullable Component description,
        boolean showTooltip,
        boolean showDecorations
) implements UiBodyElement {
    public UiItemBlock {
        item = Objects.requireNonNull(item, "item");
    }

    @NotNull
    public static UiItemBlock of(@NotNull UiItemSpec item) {
        return new UiItemBlock(item, null, true, true);
    }
}
