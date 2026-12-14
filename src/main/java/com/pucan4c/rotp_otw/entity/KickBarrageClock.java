package com.pucan4c.rotp_otw.entity;

/** Per-stand visual clock, integrated so speed changes do not jump between poses. */
final class KickBarrageClock {
    private double previous;
    private double current;

    // The base two-handed barrage's animation loop is 4 ticks. At the edge of range,
    // the kick loop takes 4.5 ticks at full stamina, just a little slower than the hands.
    private static final double FAR_LOOP_TICKS = 4.5D;
    private static final double MIN_RANGE_EFFICIENCY = 0.25D;

    void tick(boolean active, int nearHits, int fullHits, double rangeEfficiency, float baseLoopTicks) {
        if (!active) {
            previous = 0;
            current = 0;
            return;
        }
        previous = current;
        if (fullHits > 0 && baseLoopTicks > 0) {
            double staminaRate = Math.max(0.0D, Math.min(1.0D, (double) nearHits / fullHits));
            double distanceFactor = Math.max(0.0D, Math.min(1.0D,
                    (1.0D - rangeEfficiency) / (1.0D - MIN_RANGE_EFFICIENCY)));
            double loopTicks = baseLoopTicks + (FAR_LOOP_TICKS - baseLoopTicks) * distanceFactor;
            current += staminaRate / loopTicks;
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
