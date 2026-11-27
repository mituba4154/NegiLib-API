package org.mituba01.negilib.api.model;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Objects;

/** Javaのsealed interfaceの直接実装として保持するRecord。 */
public record UiNumberInput(
        @NotNull String id,
        @NotNull Component label,
        float min,
        float max,
        @Nullable Float step,
        @Nullable Float initial,
        @Nullable String labelFormat,
        @Nullable Integer width
) implements UiInputSpec {
    public UiNumberInput {
        id = Objects.requireNonNull(id, "id");
        label = Objects.requireNonNull(label, "label");
        if (min > max) throw new IllegalArgumentException("min must not exceed max");
    }
}
