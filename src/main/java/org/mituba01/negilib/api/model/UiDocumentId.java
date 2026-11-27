package org.mituba01.negilib.api.model;

import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.Objects;

/**
 * Logical identity of a UI document, for example {@code easymenu:shop}.
 *
 * <p>The namespace identifies the producing plugin; NegiLib never interprets the path.
 */
public record UiDocumentId(@NotNull String namespace, @NotNull String path) {
    public UiDocumentId {
        namespace = requireToken(namespace, "namespace");
        path = requireToken(path, "path");
    }

    @NotNull
    public static UiDocumentId of(@NotNull String namespace, @NotNull String path) {
        return new UiDocumentId(namespace, path);
    }

    /** Parses {@code namespace:path}; a value without a colon is rejected. */
    @NotNull
    public static UiDocumentId parse(@NotNull String value) {
        Objects.requireNonNull(value, "value");
        int separator = value.indexOf(':');
        if (separator <= 0 || separator == value.length() - 1) {
            throw new IllegalArgumentException("UiDocumentId must be namespace:path but was '" + value + "'");
        }
        return new UiDocumentId(value.substring(0, separator), value.substring(separator + 1));
    }

    @NotNull
    public String value() {
        return namespace + ":" + path;
    }

    @Override
    public String toString() {
        return value();
    }

    private static String requireToken(String value, String field) {
        Objects.requireNonNull(value, field);
        String normalized = value.trim().toLowerCase(Locale.ROOT);
        if (normalized.isEmpty()) throw new IllegalArgumentException(field + " must not be blank");
        if (normalized.indexOf(':') >= 0) throw new IllegalArgumentException(field + " must not contain ':'");
        return normalized;
    }
}
