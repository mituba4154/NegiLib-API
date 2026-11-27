package org.mituba01.negilib.api.renderer;

import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.Objects;

/** Identity of a renderer implementation, for example {@code negilib:inventory}. */
public record RendererId(@NotNull String value) {
    public RendererId {
        Objects.requireNonNull(value, "value");
        value = value.trim().toLowerCase(Locale.ROOT);
        if (value.isEmpty()) throw new IllegalArgumentException("renderer id must not be blank");
    }

    @NotNull
    public static RendererId of(@NotNull String value) {
        return new RendererId(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
