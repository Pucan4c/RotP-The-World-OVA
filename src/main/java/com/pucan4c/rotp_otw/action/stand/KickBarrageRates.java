package com.pucan4c.rotp_otw.action.stand;

/** Calibrates the leg barrage hit rate against the hand barrage at the same range. */
final class KickBarrageRates {
    private static final float NEAR_SPEED = 0.85F;
    private static final float HAND_TO_LEG_DIVISOR = 2.5F;
    private static final double MIN_RANGE_EFFICIENCY = 0.25D;
    private static final double FAR_HAND_FACTOR = 0.88D;

    private KickBarrageRates() {}

    static double kickHitsPerSecond(int farHandHits, int nearHandHits, double rangeEfficiency) {
        int hand = Math.max(0, farHandHits);
        int near = Math.max(0, nearHandHits);
        int nearKick = Math.round(near / HAND_TO_LEG_DIVISOR * NEAR_SPEED);
        // At maximum range keep it just below the hand barrage, including small integer rates.
        double farKick = hand > 0 ? Math.min(hand - 1, hand * FAR_HAND_FACTOR) : 0.0D;
        farKick = Math.min(nearKick, farKick);
        double distance = Math.max(0.0D, Math.min(1.0D,
                (1.0D - rangeEfficiency) / (1.0D - MIN_RANGE_EFFICIENCY)));
        return nearKick + (farKick - nearKick) * distance;
    }

    /** Probability per tick for the fraction beyond the integer-rate scheduler. */
    static double fractionalHitProbability(double hitsPerSecond) {
        return (hitsPerSecond - Math.floor(hitsPerSecond)) / 20.0D;
    }
}
