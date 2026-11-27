package org.mituba01.negilib.api.appearance;

import java.util.Map;
import java.util.UUID;

/** Profile information is retained without contacting the session server. */
public record PlayerHeadSnapshot(UUID uuid, String name, Map<String, String> properties) {
    public PlayerHeadSnapshot {
        properties = Map.copyOf(properties == null ? Map.of() : properties);
    }

    public String texturesProperty() {
        return properties.get("textures");
    }
}
