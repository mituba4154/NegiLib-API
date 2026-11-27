package org.mituba01.negilib.api.interaction;

/** 正規化した操作種別。クリック種別のないバックエンドはPRIMARYを返す。 */
public enum InteractionType {
    PRIMARY, SECONDARY, SHIFT_PRIMARY, SHIFT_SECONDARY, MIDDLE, UNKNOWN;

    public boolean isPrimary() { return this == PRIMARY || this == SHIFT_PRIMARY; }
    public boolean isSecondary() { return this == SECONDARY || this == SHIFT_SECONDARY; }
    public boolean isShift() { return this == SHIFT_PRIMARY || this == SHIFT_SECONDARY; }
}
