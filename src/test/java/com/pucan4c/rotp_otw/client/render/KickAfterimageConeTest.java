package com.pucan4c.rotp_otw.client.render;

import static org.junit.Assert.*;
import org.junit.Test;

public class KickAfterimageConeTest {
    @Test
    public void originsAreSeparatedAndTheFanWidensDuringExtension() {
        double previous = Double.NEGATIVE_INFINITY;
        for (int i = 0; i < KickAfterimageTiming.SAMPLE_COUNT; i++) {
            double side = KickAfterimageCone.side(i, 0.0F);
            assertTrue(side > previous);
            assertTrue(Math.abs(KickAfterimageCone.side(i, 1.0F)) > Math.abs(side));
            assertTrue(Math.abs(KickAfterimageCone.up(i, 1.0F)) < 0.17D);
            previous = side;
        }
        assertEquals(-0.29D, KickAfterimageCone.side(0, 1.0F), 0.00001D);
        assertEquals(0.29D, KickAfterimageCone.side(5, 1.0F), 0.00001D);
    }
}
