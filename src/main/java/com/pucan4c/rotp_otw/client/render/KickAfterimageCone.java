package com.pucan4c.rotp_otw.client.render;

/** Six directions within a shallow cone around the actual right-leg kick. */
final class KickAfterimageCone {
    private static final double[] HEIGHTS = { -0.65D, 0.55D, -0.15D, 0.85D, -0.8D, 0.25D };

    private KickAfterimageCone() {}

    private static double fan(int sample) {
        return (sample - (KickAfterimageTiming.SAMPLE_COUNT - 1) * 0.5D)
                / ((KickAfterimageTiming.SAMPLE_COUNT - 1) * 0.5D);
    }

    private static double progress(float extension) {
        return Math.max(0.0D, Math.min(1.0D, extension));
    }

    static double side(int sample, float extension) {
        return fan(sample) * (0.11D + 0.18D * progress(extension));
    }

    static double up(int sample, float extension) {
        return HEIGHTS[sample] * (0.06D + 0.10D * progress(extension));
    }

    static float turn(int sample) {
        return (float) (fan(sample) * 0.35D);
    }
}
