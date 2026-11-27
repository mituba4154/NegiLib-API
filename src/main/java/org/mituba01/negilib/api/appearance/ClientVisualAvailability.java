package org.mituba01.negilib.api.appearance;

import java.util.UUID;

/** Separates a server-resolved appearance from assets actually available to one client. */
public interface ClientVisualAvailability {
    enum Status { NOT_CONFIGURED, UNKNOWN, DOWNLOADING, APPLIED, DECLINED, FAILED }

    record PackState(Status status, String expectedRevision, String appliedRevision) {
        public PackState {
            status = status == null ? Status.UNKNOWN : status;
        }

        public boolean hasRevision(String requiredRevision) {
            return status == Status.APPLIED && requiredRevision != null
                    && requiredRevision.equals(expectedRevision)
                    && requiredRevision.equals(appliedRevision);
        }
    }

    JavaVisual javaVisual(UUID playerId, ResolvedItemAppearance appearance);

    PackState packState(UUID playerId);

    String generatedPackRevision();

    ClientVisualAvailability NONE = new ClientVisualAvailability() {
        @Override public JavaVisual javaVisual(UUID playerId, ResolvedItemAppearance appearance) {
            return appearance.javaVisual().kind() == JavaVisual.Kind.CUSTOM_SPRITE
                    ? JavaVisual.textOnly() : appearance.javaVisual();
        }
        @Override public PackState packState(UUID playerId) {
            return new PackState(Status.NOT_CONFIGURED, null, null);
        }
        @Override public String generatedPackRevision() { return null; }
    };
}
