package org.mituba01.negilib.api.renderer;

public enum PresentationMode {
    INVENTORY, NATIVE_PREFERRED, NATIVE_REQUIRED, RICH_PREFERRED, RICH_REQUIRED, AUTO;

    public boolean isRequired() { return this == NATIVE_REQUIRED || this == RICH_REQUIRED; }
}
