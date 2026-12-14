package com.pucan4c.rotp_otw.entity;

/** Per-stand animation clock: integrates the changing hit rate without phase discontinuities. */
final class KickBarrageClock {
    private double previous;
    private double current;

    void tick(boolean active, int currentHits, int fullHits, float baseLoopTicks) {
        if (!active) {
            previous = 0;
            current = 0;
            return;
        }
        previous = current;
        if (fullHits > 0 && baseLoopTicks > 0) {
            double rate = Math.max(0.0D, Math.min(1.0D, (double) currentHits / fullHits));
            current += rate / baseLoopTicks;
        }
    }

    boolean isMoving() {
        return current > previous;
    }

    float position(float partialTick) {
        float partial = Math.max(0.0F, Math.min(1.0F, partialTick));
        return (float) (previous + (current - previous) * partial);
    }
}
