package org.mituba01.negilib.api.appearance;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/** Backend-independent visual state captured from the real item stack. */
public record ItemAppearanceSnapshot(
        String material,
        int amount,
        String itemModel,
        CustomModelDataSnapshot customModelData,
        Map<String, String> visualComponents,
        PlayerHeadSnapshot playerHead,
        VisualDependency dependency,
        boolean glint,
        MaterialKind materialKind
) {
    /** Source compatibility constructor for NegiLib 1.1.1 callers. */
    public ItemAppearanceSnapshot(String material, int amount, String itemModel,
                                  CustomModelDataSnapshot customModelData,
                                  Map<String, String> visualComponents,
                                  PlayerHeadSnapshot playerHead, VisualDependency dependency,
                                  boolean glint) {
        this(material, amount, itemModel, customModelData, visualComponents, playerHead,
                dependency, glint, MaterialKind.UNKNOWN);
    }

    /** Binary/source compatibility constructor for NegiLib 1.1.0 callers. */
    public ItemAppearanceSnapshot(String material, int amount, String itemModel,
                                  CustomModelDataSnapshot customModelData,
                                  Map<String, String> visualComponents,
                                  PlayerHeadSnapshot playerHead, VisualDependency dependency) {
        this(material, amount, itemModel, customModelData, visualComponents, playerHead,
                dependency, false, MaterialKind.UNKNOWN);
    }

    public ItemAppearanceSnapshot {
        material = normalizeKey(Objects.requireNonNull(material, "material"));
        amount = Math.max(1, amount);
        itemModel = itemModel == null ? null : normalizeKey(itemModel);
        customModelData = customModelData == null ? CustomModelDataSnapshot.EMPTY : customModelData;
        visualComponents = Map.copyOf(new TreeMap<>(visualComponents == null ? Map.of() : visualComponents));
        dependency = dependency == null ? VisualDependency.STATIC : dependency;
        materialKind = materialKind == null ? MaterialKind.UNKNOWN : materialKind;
    }

    /** Cache identity includes every retained visual component and the active pack revision. */
    public String fingerprint(String packRevision) {
        try {
            var bytes = new java.io.ByteArrayOutputStream(256);
            var out = new java.io.DataOutputStream(bytes);
            // 世代・型・要素数・UTF-8 byte長を固定順で記録し、区切り文字の衝突を防ぐ。
            text(out, "negilib-appearance-v2");
            text(out, packRevision);
            text(out, material);
            text(out, materialKind.name());
            out.writeInt(amount);
            text(out, itemModel);
            out.writeBoolean(customModelData.legacyNumber() != null);
            if (customModelData.legacyNumber() != null) out.writeInt(customModelData.legacyNumber());
            out.writeInt(customModelData.floats().size());
            for (float value : customModelData.floats()) out.writeInt(Float.floatToIntBits(value));
            out.writeInt(customModelData.flags().size());
            for (boolean value : customModelData.flags()) out.writeBoolean(value);
            out.writeInt(customModelData.strings().size());
            for (String value : customModelData.strings()) text(out, value);
            out.writeInt(customModelData.colors().size());
            for (int value : customModelData.colors()) out.writeInt(value);
            stringMap(out, visualComponents);
            out.writeBoolean(playerHead != null);
            if (playerHead != null) {
                text(out, playerHead.uuid() == null ? null : playerHead.uuid().toString());
                text(out, playerHead.name());
                stringMap(out, playerHead.properties());
            }
            text(out, dependency.name());
            out.writeBoolean(glint);
            out.flush();
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes.toByteArray()));
        } catch (java.io.IOException | NoSuchAlgorithmException impossible) {
            throw new IllegalStateException("Cannot encode appearance identity", impossible);
        }
    }

    private static void text(java.io.DataOutputStream out, String value) throws java.io.IOException {
        if (value == null) {
            out.writeInt(-1);
        } else {
            byte[] encoded = value.getBytes(StandardCharsets.UTF_8);
            out.writeInt(encoded.length);
            out.write(encoded);
        }
    }

    private static void stringMap(java.io.DataOutputStream out, Map<String, String> values)
            throws java.io.IOException {
        out.writeInt(values.size());
        for (var entry : new TreeMap<>(values).entrySet()) {
            text(out, entry.getKey());
            text(out, entry.getValue());
        }
    }

    private static String normalizeKey(String key) {
        String normalized = key.trim().toLowerCase(java.util.Locale.ROOT);
        return normalized.indexOf(':') < 0 ? "minecraft:" + normalized : normalized;
    }
}
