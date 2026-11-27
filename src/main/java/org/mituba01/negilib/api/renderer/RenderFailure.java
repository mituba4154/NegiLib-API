package org.mituba01.negilib.api.renderer;

/** 描画要求を満たせなかった理由。 */
public enum RenderFailure {
    REQUIREMENT_NOT_SATISFIED, RENDERER_DECLINED, RENDERER_ERROR, PLAYER_OFFLINE, SHUTTING_DOWN, SUPERSEDED
}
