package org.mituba01.negilib.api.interaction;

import org.jetbrains.annotations.NotNull;
import org.mituba01.negilib.api.model.UiDocumentId;
import org.mituba01.negilib.api.model.UiElementId;
import org.mituba01.negilib.api.session.UiSessionId;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * One validated interaction.
 *
 * <p>NegiLib only forwards interactions whose session is still active and whose document and
 * revision match the session, so a listener never has to defend against replayed callbacks.
 * Interactions are rejected while a newer open for the same player is pending, but a handler that
 * performs a non-idempotent action should still re-check permissions and state itself.
 *
 * <p>NegiLibは、セッションが有効で文書とrevisionが一致する操作だけを渡す。同じプレイヤーの次の
 * openが準備中の間は操作を受け付けない。ただし、権限・残高などの再評価と冪等性は利用側の責務。
 */
public record UiInteraction(
        @NotNull UiSessionId sessionId,
        @NotNull UUID playerId,
        @NotNull UiDocumentId documentId,
        long revision,
        @NotNull UiElementId elementId,
        @NotNull InteractionType interactionType,
        @NotNull Map<String, String> inputValues
) {
    public UiInteraction {
        sessionId = Objects.requireNonNull(sessionId, "sessionId");
        playerId = Objects.requireNonNull(playerId, "playerId");
        documentId = Objects.requireNonNull(documentId, "documentId");
        elementId = Objects.requireNonNull(elementId, "elementId");
        interactionType = Objects.requireNonNull(interactionType, "interactionType");
        inputValues = Map.copyOf(inputValues);
    }

    @NotNull
    public Optional<String> input(@NotNull String id) {
        return Optional.ofNullable(inputValues.get(id));
    }
}
