package com.pucan4c.rotp_otw.client.render;

/** Blends the two lowered-arm idle poses, returning to the first pose every 80 ticks. */
final class IdleLoopTiming {
    private IdleLoopTiming() {}

    static float blend(float ticks) {
        return (float) ((1.0D - Math.cos(Math.PI * ticks / 40.0D)) * 0.5D);
    }
}
