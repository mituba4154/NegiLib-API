package org.mituba01.negilib.api.model;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import java.util.Objects;

/** Javaのsealed interfaceの直接実装として保持するRecord。 */
public record UiBooleanInput(
        @NotNull String id,
        @NotNull Component label,
        boolean initial,
        @NotNull String onTrue,
        @NotNull String onFalse
) implements UiInputSpec {
    public UiBooleanInput {
        id = Objects.requireNonNull(id, "id");
        label = Objects.requireNonNull(label, "label");
        onTrue = Objects.requireNonNull(onTrue, "onTrue");
        onFalse = Objects.requireNonNull(onFalse, "onFalse");
    }

    @NotNull
    public static UiBooleanInput of(@NotNull String id, @NotNull Component label) {
        return new UiBooleanInput(id, label, false, "true", "false");
    }
}
