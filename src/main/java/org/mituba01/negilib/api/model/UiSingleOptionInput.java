package org.mituba01.negilib.api.model;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public record UiSingleOptionInput(
        @NotNull String id,
        @NotNull Component label,
        @NotNull List<UiOption> options,
        boolean labelVisible,
        @Nullable Integer width
) implements UiInputSpec {
    public UiSingleOptionInput {
        id = Objects.requireNonNull(id, "id");
        label = Objects.requireNonNull(label, "label");
        options = List.copyOf(options);
        if (options.isEmpty()) throw new IllegalArgumentException("single option input requires options");
    }
}
