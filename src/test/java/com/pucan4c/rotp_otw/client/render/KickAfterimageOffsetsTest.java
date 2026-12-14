package com.pucan4c.rotp_otw.client.render;

import static org.junit.Assert.*;
import org.junit.Test;

public class KickAfterimageOffsetsTest {
    @Test
    public void swingsHaveStableDifferentOriginsWithoutFlyingAway() {
        double previous = Double.NEGATIVE_INFINITY;
        for (int i = 0; i < KickAfterimageTiming.FAR_SAMPLE_COUNT; i++) {
            double[] offset = KickAfterimageOffsets.create(7, 8, i, 16);
            assertArrayEquals(offset, KickAfterimageOffsets.create(7, 8, i, 16), 0.0D);
            assertTrue(offset[0] > previous);
            assertTrue(Math.abs(offset[0]) < 0.4D);
            assertTrue(Math.abs(offset[1]) < 0.325D);
            assertTrue(Math.abs(offset[2]) < 0.05D);
            previous = offset[0];
        }
        for (int i = KickAfterimageTiming.FAR_SAMPLE_COUNT; i < KickAfterimageTiming.SAMPLE_COUNT; i++) {
            double[] offset = KickAfterimageOffsets.create(7, 8, i, 16);
            assertTrue(Math.abs(offset[0]) < 0.4D);
            assertTrue(Math.abs(offset[1]) < 0.325D);
            assertTrue(Math.abs(offset[2]) < 0.05D);
        }
        assertFalse(java.util.Arrays.equals(KickAfterimageOffsets.create(7, 8, 0, 16),
                KickAfterimageOffsets.create(7, 10, 0, 16)));
    }
}
