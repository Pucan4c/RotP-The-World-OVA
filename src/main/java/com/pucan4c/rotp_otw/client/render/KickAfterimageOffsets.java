package com.pucan4c.rotp_otw.client.render;

import java.util.Random;

/** Independent, deterministic hand-barrage-style offsets for each kick afterimage. */
final class KickAfterimageOffsets {
    private KickAfterimageOffsets() {}

    static double[] create(int entityId, long segment, int sampleIndex, double precision) {
        long seed = segment * 0x9E3779B97F4A7C15L + sampleIndex * 0xBF58476D1CE4E5B9L + entityId;
        seed = (seed ^ (seed >>> 30)) * 0xBF58476D1CE4E5B9L;
        seed = (seed ^ (seed >>> 27)) * 0x94D049BB133111EBL;
        Random random = new Random(seed ^ (seed >>> 31));
        double precisionSpread = Math.max(0.35D, Math.min(1.0D, 1.0D - precision / 40.0D));
        // Keep the far-range trail in its original bin, but permute the other
        // samples each kick so near-range trails do not always spawn in the same order.
        int rotation = (int) Math.floorMod(Math.floorDiv(segment, 2L), (long) KickAfterimageTiming.SAMPLE_COUNT);
        int bin = Math.floorMod(rotation + (sampleIndex - rotation) * 5, KickAfterimageTiming.SAMPLE_COUNT);
        double side = ((bin + random.nextDouble()) / KickAfterimageTiming.SAMPLE_COUNT - 0.5D)
                * 0.8D * precisionSpread;
        double up = (random.nextDouble() - 0.5D) * 0.65D * precisionSpread;
        double front = (random.nextDouble() - 0.5D) * 0.10D;
        double turn = (random.nextFloat() - 0.5F) * 0.65F;
        return new double[] { side, up, front, turn };
    }
}
