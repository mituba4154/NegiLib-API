package org.mituba01.negilib.api.appearance;

import java.util.List;

/** Immutable legacy and component-era custom model data. */
public record CustomModelDataSnapshot(
        Integer legacyNumber,
        List<Float> floats,
        List<Boolean> flags,
        List<String> strings,
        List<Integer> colors
) {
    public static final CustomModelDataSnapshot EMPTY =
            new CustomModelDataSnapshot(null, List.of(), List.of(), List.of(), List.of());

    public CustomModelDataSnapshot {
        floats = List.copyOf(floats == null ? List.of() : floats);
        flags = List.copyOf(flags == null ? List.of() : flags);
        strings = List.copyOf(strings == null ? List.of() : strings);
        colors = List.copyOf(colors == null ? List.of() : colors);
    }

    public boolean isEmpty() {
        return legacyNumber == null && floats.isEmpty() && flags.isEmpty() && strings.isEmpty() && colors.isEmpty();
    }
}
