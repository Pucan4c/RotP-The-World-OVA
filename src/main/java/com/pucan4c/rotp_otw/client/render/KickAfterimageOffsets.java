package com.pucan4c.rotp_otw.client.render;

import java.util.Random;

/** Stable per-swing random offsets, adapted from RotP's hand barrage. */
final class KickAfterimageOffsets {
    private KickAfterimageOffsets() {}

    static Random random(int entityId, long segment, int sampleIndex, long salt) {
        long seed = segment * 0x9E3779B97F4A7C15L + sampleIndex * 0xBF58476D1CE4E5B9L + entityId + salt;
        seed = (seed ^ (seed >>> 30)) * 0xBF58476D1CE4E5B9L;
        seed = (seed ^ (seed >>> 27)) * 0x94D049BB133111EBL;
        return new Random(seed ^ (seed >>> 31));
    }

    static double[] create(int entityId, long segment, int sampleIndex, double precision) {
        Random random = random(entityId, segment, sampleIndex, 0L);
        // The hand barrage chooses independent vertical and lateral offsets per swing.
        double maxOffset = Math.max(0.0D, Math.min(1.0D, 1.0D - precision / 40.0D));
        double up = (random.nextDouble() - 0.5D) * maxOffset;
        double side = (random.nextDouble() - 0.5D) * maxOffset;
        // The hand effect travels forward too; keep the leg's reach much shorter.
        double front = random.nextDouble() * 0.05D;
        double angle = Math.PI / 2.0D - Math.atan2(up, side);
        angle = Math.atan2(Math.sin(angle), Math.cos(angle));
        // A full arm rotation would fan the single kicking leg too far out.
        double turn = maxOffset == 0.0D ? 0.0D : angle * 0.20D;
        return new double[] { side, up, front, turn };
    }

    static double forward(double initial, float extension) {
        double progress = Math.max(0.0D, Math.min(1.0D, extension));
        return initial + 0.06D * (1.0D - Math.abs(1.0D - 2.0D * progress));
    }
}
