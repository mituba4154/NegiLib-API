package org.mituba01.negilib.api.model;

import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * Stable identity of one interactive element inside a {@link UiDocument}.
 *
 * <p>Renderers report this identifier back on interaction; they never report backend coordinates
 * such as inventory slots or dialog button indexes.
 */
public record UiElementId(@NotNull String value) {
    public UiElementId {
        Objects.requireNonNull(value, "value");
        value = value.trim();
        if (value.isEmpty()) throw new IllegalArgumentException("element id must not be blank");
    }

    @NotNull
    public static UiElementId of(@NotNull String value) {
        return new UiElementId(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
