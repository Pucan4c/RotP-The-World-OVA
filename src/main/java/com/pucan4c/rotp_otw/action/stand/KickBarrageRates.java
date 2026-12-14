package com.pucan4c.rotp_otw.action.stand;

/** Shared calibration of the leg barrage's damage and visual timing. */
final class KickBarrageRates {
    static final float NEAR_SPEED = 0.85F;
    private static final float HAND_TO_LEG_DIVISOR = 2.5F;
    private static final float MIN_RANGE_FACTOR = 0.55F;

    private KickBarrageRates() {}

    static int kickHitsPerSecond(int effectiveHandHits, int nearHandHits) {
        float effective = Math.max(0, effectiveHandHits);
        float near = Math.max(0, nearHandHits);
        // Keep a distance effect, but do not let range make the barrage nearly stationary.
        float handEquivalent = Math.max(effective, near * MIN_RANGE_FACTOR);
        return Math.round(handEquivalent / HAND_TO_LEG_DIVISOR * NEAR_SPEED);
    }
}
