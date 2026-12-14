package com.pucan4c.rotp_otw.client.render;

/** Independent, staggered swings confined to the outgoing half of the kick loop. */
final class KickAfterimageTiming {
    static final int FAR_SAMPLE_COUNT = 6;
    static final int SAMPLE_COUNT = 8;
    private static final float FIRST_SPAWN = 0.03F;
    private static final float SPAWN_SPACING = 0.11F;

    private KickAfterimageTiming() {}

    static boolean isHitFrame(int frame, int frames) {
        return Math.floorMod(frame, frames) % 2 == 1;
    }

    /** Keep all six far-range trails from 0.5.28; add up to two nearby. */
    static int sampleCount(double rangeEfficiency) {
        double near = Math.max(0.0D, Math.min(1.0D, (rangeEfficiency - 0.25D) / 0.75D));
        return FAR_SAMPLE_COUNT + (int) Math.round(near * (SAMPLE_COUNT - FAR_SAMPLE_COUNT));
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
        // Extra nearby swings start between existing ones, without changing the six original trails.
        float spawn = sampleIndex < FAR_SAMPLE_COUNT
                ? FIRST_SPAWN + SPAWN_SPACING * sampleIndex
                : FIRST_SPAWN + SPAWN_SPACING * (0.5F + 2.0F * (sampleIndex - FAR_SAMPLE_COUNT));
        float age = position - segment - spawn;
        if (age < 0.0F) {
            return -1.0F;
        }
        // Each trail plays its own outward swing, as hand barrage afterimages do.
        float swing = Math.min(age * (1.1F + 0.15F * (sampleIndex % 3)), 0.999F);
        return (segment + swing) / frames;
    }
}
