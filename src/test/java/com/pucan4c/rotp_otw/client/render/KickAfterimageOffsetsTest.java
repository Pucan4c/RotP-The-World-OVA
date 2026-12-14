package com.pucan4c.rotp_otw.client.render;

import static org.junit.Assert.*;
import org.junit.Test;

public class KickAfterimageOffsetsTest {
    @Test
    public void independentStableOriginsStayNearTheKickingLeg() {
        double[] first = KickAfterimageOffsets.create(7, 8, 0, 16);
        for (int i = 0; i < KickAfterimageTiming.SAMPLE_COUNT; i++) {
            double[] offset = KickAfterimageOffsets.create(7, 8, i, 16);
            assertArrayEquals(offset, KickAfterimageOffsets.create(7, 8, i, 16), 0.0D);
            assertTrue(Math.abs(offset[0]) <= 0.3D);
            assertTrue(Math.abs(offset[1]) <= 0.3D);
            assertTrue(offset[2] >= 0 && offset[2] <= 0.05D);
            assertTrue(Math.abs(offset[3]) <= Math.PI * 0.2D);
            if (i > 0) assertFalse(java.util.Arrays.equals(first, offset));
            assertTrue(KickAfterimageOffsets.forward(offset[2], 0.5F) <= 0.11D);
        }
        assertFalse(java.util.Arrays.equals(first, KickAfterimageOffsets.create(7, 10, 0, 16)));
    }

    @Test
    public void forwardMotionUsesABoundedHandStyleEnvelope() {
        assertEquals(0.02D, KickAfterimageOffsets.forward(0.02D, 0.0F), 1e-9D);
        assertEquals(0.08D, KickAfterimageOffsets.forward(0.02D, 0.5F), 1e-9D);
        assertEquals(0.02D, KickAfterimageOffsets.forward(0.02D, 1.0F), 1e-9D);
    }
}
