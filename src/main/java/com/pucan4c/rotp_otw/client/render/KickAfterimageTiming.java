package com.pucan4c.rotp_otw.client.render;

/** Independent, staggered swings confined to the outgoing half of the kick loop. */
final class KickAfterimageTiming {
    static final int SAMPLE_COUNT = 6;
    private static final float FIRST_SPAWN = 0.03F;
    private static final float SPAWN_SPACING = 0.11F;

    private KickAfterimageTiming() {}

    static boolean isHitFrame(int frame, int frames) {
        return Math.floorMod(frame, frames) % 2 == 1;
    }

    /** Select fewer of the original six trails at range, retaining both sides of the spread. */
    static boolean enabledAtRange(int sampleIndex, double rangeEfficiency) {
        if (sampleIndex < 0 || sampleIndex >= SAMPLE_COUNT) {
            return false;
        }
        double near = Math.max(0.0D, Math.min(1.0D, (rangeEfficiency - 0.25D) / 0.75D));
        int count = 4 + (int) Math.round(near * 2.0D);
        // Indices 0, 1, 4 and 5 remain at any range; fill the middle in as range decreases.
        return sampleIndex != 2 && sampleIndex != 3
                || sampleIndex == 2 && count >= 5
                || sampleIndex == 3 && count >= 6;
    }

    /** Returns a position in the loop, or -1 when this sample must not be drawn. */
    static float sample(float loopPosition, int frames, int sampleIndex) {
        if (frames <= 0 || sampleIndex < 0 || sampleIndex >= SAMPLE_COUNT || !Float.isFinite(loopPosition)) {
            return -1.0F;
        }
        float fraction = loopPosition - (float) Math.floor(loopPosition);
        float position = fraction * frames;
        int segment = Math.min((int) position, frames - 1);
        if (!isHitFrame(segment + 1, frames)) {
            return -1.0F;
        }
        float age = position - segment - FIRST_SPAWN - SPAWN_SPACING * sampleIndex;
        if (age < 0.0F) {
            return -1.0F;
        }
        // Each trail plays its own outward swing, as hand barrage afterimages do.
        float swing = Math.min(age * (1.1F + 0.15F * (sampleIndex % 3)), 0.999F);
        return (segment + swing) / frames;
    }
}
