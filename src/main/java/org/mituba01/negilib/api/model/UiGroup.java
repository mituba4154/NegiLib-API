package org.mituba01.negilib.api.model;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/** A logically grouped run of body elements. */
public record UiGroup(@Nullable Component label, @NotNull List<UiBodyElement> children) implements UiBodyElement {
    public UiGroup {
        children = List.copyOf(children);
    }
}
