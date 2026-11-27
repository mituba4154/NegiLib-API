package org.mituba01.negilib.api.model;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

/** 旧APIのPermittedSubclassesを維持するJava互換境界。 */
public sealed interface UiInputSpec
        permits UiTextInput, UiBooleanInput, UiNumberInput, UiSingleOptionInput {
    @NotNull String id();
    @NotNull Component label();
}
