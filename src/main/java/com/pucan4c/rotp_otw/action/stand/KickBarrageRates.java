package com.pucan4c.rotp_otw.action.stand;

/** Calibrates the leg barrage hit rate against the hand barrage at the same range. */
final class KickBarrageRates {
    private static final float NEAR_SPEED = 0.85F;
    private static final float HAND_TO_LEG_DIVISOR = 2.5F;
    private static final double MIN_RANGE_EFFICIENCY = 0.25D;
    private static final float FAR_HAND_FACTOR = 0.90F;

    private KickBarrageRates() {}

    static int kickHitsPerSecond(int effectiveHandHits, int nearHandHits, double rangeEfficiency) {
        int hand = Math.max(0, effectiveHandHits);
        int near = Math.max(0, nearHandHits);
        int nearKick = Math.round(near / HAND_TO_LEG_DIVISOR * NEAR_SPEED);
        // At maximum range keep it just below the hand barrage, including small integer rates.
        int farKick = hand > 0 ? Math.min(hand - 1, Math.round(hand * FAR_HAND_FACTOR)) : 0;
        farKick = Math.min(nearKick, farKick);
        double distance = Math.max(0.0D, Math.min(1.0D,
                (1.0D - rangeEfficiency) / (1.0D - MIN_RANGE_EFFICIENCY)));
        return (int) Math.round(nearKick + (farKick - nearKick) * distance);
    }
}
