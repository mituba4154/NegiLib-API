package org.mituba01.negilib.api.appearance;

// ネストした公開enumとRecordのJVM境界をJavaのまま保持する。
public record JavaVisual(Kind kind, String atlas, String sprite, PlayerHeadSnapshot head) {
    public enum Kind { VANILLA_SPRITE, CUSTOM_SPRITE, PLAYER_HEAD, TEXT_ONLY }

    public static JavaVisual textOnly() {
        return new JavaVisual(Kind.TEXT_ONLY, null, null, null);
    }
}
