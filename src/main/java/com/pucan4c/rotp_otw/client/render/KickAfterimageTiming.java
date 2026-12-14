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

    /** At maximum range only one original trail remains; rotate it between kicks. */
    static boolean enabledAtRange(int sampleIndex, double rangeEfficiency, long segment) {
        if (sampleIndex < 0 || sampleIndex >= SAMPLE_COUNT) {
            return false;
        }
        double near = Math.max(0.0D, Math.min(1.0D, (rangeEfficiency - 0.25D) / 0.75D));
        int count = 1 + (int) Math.round(near * (SAMPLE_COUNT - 1));
        // Outgoing segments are every other segment of the loop.
        int rotation = (int) Math.floorMod(Math.floorDiv(segment, 2L), (long) SAMPLE_COUNT);
        int rank = Math.floorMod(sampleIndex - rotation, SAMPLE_COUNT);
        return rank < count;
    }

    /** Returns a position in the loop, or -1 when this sample must not be drawn. */
    static float sample(float loopPosition, int frames, int sampleIndex, int entityId, long absoluteSegment) {
        if (frames <= 0 || sampleIndex < 0 || sampleIndex >= SAMPLE_COUNT || !Float.isFinite(loopPosition)) {
            return -1.0F;
        }
        float fraction = loopPosition - (float) Math.floor(loopPosition);
        float position = fraction * frames;
        int segment = Math.min((int) position, frames - 1);
        if (!isHitFrame(segment + 1, frames)) {
            return -1.0F;
        }
        // As with hand swings, every trail has its own slightly randomized start and speed.
        java.util.Random random = KickAfterimageOffsets.random(entityId, absoluteSegment, sampleIndex, 0x51ED270BL);
        float start = FIRST_SPAWN + SPAWN_SPACING * (sampleIndex + (random.nextFloat() - 0.5F) * 0.4F);
        float age = position - segment - start;
        if (age < 0.0F) {
            return -1.0F;
        }
        // Each trail plays its own outward swing, as hand barrage afterimages do.
        float swing = Math.min(age * (1.1F + 0.30F * random.nextFloat()), 0.999F);
        return (segment + swing) / frames;
    }
}
