package com.pucan4c.rotp_otw.client.render;

import static org.junit.Assert.*;
import org.junit.Test;

public class KickAfterimageOffsetsTest {
    @Test
    public void swingsHaveStableDifferentOriginsWithoutFlyingAway() {
        boolean[] usedBins = new boolean[KickAfterimageTiming.SAMPLE_COUNT];
        for (int i = 0; i < KickAfterimageTiming.SAMPLE_COUNT; i++) {
            double[] offset = KickAfterimageOffsets.create(7, 8, i, 16);
            assertArrayEquals(offset, KickAfterimageOffsets.create(7, 8, i, 16), 0.0D);
            int bin = (int) Math.floor((offset[0] / (0.8D * 0.6D) + 0.5D)
                    * KickAfterimageTiming.SAMPLE_COUNT);
            assertFalse(usedBins[bin]);
            usedBins[bin] = true;
            assertTrue(Math.abs(offset[0]) < 0.4D);
            assertTrue(Math.abs(offset[1]) < 0.325D);
            assertTrue(Math.abs(offset[2]) < 0.05D);

        }
        // The same early sample comes from another part of the spread on the next kick.
        double sideA = KickAfterimageOffsets.create(7, 8, 0, 16)[0];
        double sideB = KickAfterimageOffsets.create(7, 10, 0, 16)[0];
        assertTrue(Math.abs(sideA - sideB) > 0.08D);
        assertFalse(java.util.Arrays.equals(KickAfterimageOffsets.create(7, 8, 0, 16),
                KickAfterimageOffsets.create(7, 10, 0, 16)));
    }
}
