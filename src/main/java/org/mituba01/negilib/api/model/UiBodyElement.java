package org.mituba01.negilib.api.model;

/** 旧APIのPermittedSubclassesを維持するJava互換境界。 */
public sealed interface UiBodyElement permits UiTextBlock, UiItemBlock, UiGroup {
}
