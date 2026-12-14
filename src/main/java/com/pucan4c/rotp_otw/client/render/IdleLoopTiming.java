package com.pucan4c.rotp_otw.client.render;

final class IdleLoopTiming {
    private IdleLoopTiming() {}

    static float blend(float ticks) {
        return (float) ((1.0D - Math.cos(Math.PI * ticks / 40.0D)) * 0.5D);
    }
}
