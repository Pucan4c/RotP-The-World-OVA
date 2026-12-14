package com.pucan4c.rotp_otw.client.render;

import static org.junit.Assert.*;
import org.junit.Test;

public class IdleLoopTimingTest {
    @Test
    public void staysBetweenTheOriginalPoses() {
        for (int t = -80; t <= 240; t++) {
            float blend = IdleLoopTiming.blend(t);
            assertTrue(blend >= 0.0F && blend <= 1.0F);
        }
        assertEquals(0.0F, IdleLoopTiming.blend(0), 0.00001F);
        assertEquals(1.0F, IdleLoopTiming.blend(40), 0.00001F);
        assertEquals(0.0F, IdleLoopTiming.blend(80), 0.00001F);
    }
}
