package org.mituba01.negilib.api.appearance;

import java.util.List;

public record ResolvedItemAppearance(
        String identity,
        AppearanceSourceType sourceType,
        String modelKey,
        List<String> textureDependencies,
        List<Integer> tints,
        RenderedIcon renderedIcon,
        JavaVisual javaVisual,
        BedrockVisual bedrockVisual,
        List<String> diagnostics,
        boolean cacheHit,
        String modelNodeType,
        String definitionSource,
        String definitionKey,
        String specialType,
        int compositeChildCount,
        boolean glint,
        String basePackRevision,
        String fallbackReason
) {
    /** Compatibility constructor for the NegiLib 1.1.0 appearance shape. */
    public ResolvedItemAppearance(String identity, AppearanceSourceType sourceType, String modelKey,
                                  List<String> textureDependencies, List<Integer> tints,
                                  RenderedIcon renderedIcon, JavaVisual javaVisual,
                                  BedrockVisual bedrockVisual, List<String> diagnostics,
                                  boolean cacheHit) {
        this(identity, sourceType, modelKey, textureDependencies, tints, renderedIcon, javaVisual,
                bedrockVisual, diagnostics, cacheHit, "DIRECT", "LEGACY_MODEL", modelKey,
                null, 0, false, "unknown", null);
    }

    public ResolvedItemAppearance {
        textureDependencies = List.copyOf(textureDependencies == null ? List.of() : textureDependencies);
        tints = List.copyOf(tints == null ? List.of() : tints);
        diagnostics = List.copyOf(diagnostics == null ? List.of() : diagnostics);
        javaVisual = javaVisual == null ? JavaVisual.textOnly() : javaVisual;
        bedrockVisual = bedrockVisual == null ? BedrockVisual.textOnly() : bedrockVisual;
        modelNodeType = modelNodeType == null ? "UNRESOLVED" : modelNodeType;
        definitionSource = definitionSource == null ? "LEGACY_MODEL" : definitionSource;
        basePackRevision = basePackRevision == null ? "unknown" : basePackRevision;
    }
}
