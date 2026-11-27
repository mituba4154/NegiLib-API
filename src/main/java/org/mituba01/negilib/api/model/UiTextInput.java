package org.mituba01.negilib.api.model;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public record UiTextInput(
        @NotNull String id,
        @NotNull Component label,
        @Nullable String initial,
        int maxLength,
        boolean labelVisible,
        @Nullable Integer width
) implements UiInputSpec {
    public UiTextInput {
        id = Objects.requireNonNull(id, "id");
        label = Objects.requireNonNull(label, "label");
        if (maxLength <= 0) maxLength = 128;
    }

    @NotNull
    public static UiTextInput of(@NotNull String id, @NotNull Component label) {
        return new UiTextInput(id, label, null, 128, true, null);
    }
}
