package com.pucan4c.rotp_otw.entity;

/** Per-stand visual clock, integrated so a change in speed does not jump between poses. */
final class KickBarrageClock {
    private double previous;
    private double current;

    // The legacy hand barrage loops every 4 ticks, including at maximum range.
    // This leg loop remains 20% slower at full stamina and maximum range.
    private static final double FAR_LOOP_TICKS = 4.8D;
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
            double distance = Math.max(0.0D, Math.min(1.0D,
                    (1.0D - rangeEfficiency) / (1.0D - MIN_RANGE_EFFICIENCY)));
            double loopTicks = baseLoopTicks + (FAR_LOOP_TICKS - baseLoopTicks) * distance;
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
