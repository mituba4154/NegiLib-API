package org.mituba01.negilib.api.appearance;

// ネストした公開enumとRecordのJVM境界をJavaのまま保持する。
public record BedrockVisual(Kind kind, String texturePath) {
    public enum Kind { CUSTOM_TEXTURE, VANILLA_ITEM, FALLBACK, TEXT_ONLY }

    public static BedrockVisual textOnly() {
        return new BedrockVisual(Kind.TEXT_ONLY, null);
    }
}
