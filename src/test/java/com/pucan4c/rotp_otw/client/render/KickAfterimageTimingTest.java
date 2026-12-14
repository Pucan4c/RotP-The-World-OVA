package com.pucan4c.rotp_otw.client.render;

import static org.junit.Assert.*;
import org.junit.Test;

public class KickAfterimageTimingTest {
    private static final int FRAMES = 4;

    @Test
    public void afterimagesAreOnlyInTheOutgoingSegment() {
        for (int step = 0; step < 8000; step++) {
            float position = step / 1000.0F;
            float scaled = (position - (float) Math.floor(position)) * FRAMES;
            int segment = (int) scaled;
            for (int i = 0; i < KickAfterimageTiming.SAMPLE_COUNT; i++) {
                float swing = KickAfterimageTiming.sample(position, FRAMES, i, 7, (long) Math.floor(position * FRAMES));
                if (segment % 2 == 1) {
                    assertEquals(-1.0F, swing, 0.0F);
                }
                else if (swing >= 0) {
                    assertTrue(swing >= (float) segment / FRAMES);
                    assertTrue(swing < (float) (segment + 1) / FRAMES);
                }
            }
        }
    }

    @Test
    public void swingsSpawnAtDifferentTimesAndAdvanceIndependently() {
        assertEquals(6, KickAfterimageTiming.SAMPLE_COUNT);
        assertTrue(KickAfterimageTiming.sample(0.04F, FRAMES, 0, 7, 0) >= 0);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.04F, FRAMES, 2, 7, 0), 0.0F);
        assertEquals(KickAfterimageTiming.sample(0.20F, FRAMES, 0, 7, 0),
                KickAfterimageTiming.sample(0.20F, FRAMES, 0, 7, 0), 0.0F);
        assertNotEquals(KickAfterimageTiming.sample(0.20F, FRAMES, 0, 7, 0),
                KickAfterimageTiming.sample(0.20F, FRAMES, 0, 7, 2), 0.000001F);
        float older = KickAfterimageTiming.sample(0.20F, FRAMES, 0, 7, 0);
        float newer = KickAfterimageTiming.sample(0.20F, FRAMES, 5, 7, 0);
        assertTrue(older > newer && newer >= 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.25F, FRAMES, 0, 7, 1), 0.0F);
        assertTrue(KickAfterimageTiming.sample(0.625F, FRAMES, 2, 7, 2) >= 0.0F);
    }

    @Test
    public void rangeReducesTrailsToOneAndRotatesItsOrigin() {
        int near = 0, middle = 0, far = 0;
        for (int i = 0; i < KickAfterimageTiming.SAMPLE_COUNT; i++) {
            if (KickAfterimageTiming.enabledAtRange(i, 1.0D, 0)) near++;
            if (KickAfterimageTiming.enabledAtRange(i, 0.625D, 0)) middle++;
            if (KickAfterimageTiming.enabledAtRange(i, 0.25D, 0)) {
                far++;
                assertTrue(KickAfterimageTiming.enabledAtRange(i, 0.625D, 0));
            }
        }
        assertEquals(6, near);
        assertEquals(4, middle);
        assertEquals(1, far);
        assertTrue(KickAfterimageTiming.enabledAtRange(0, 0.25D, 0));
        assertFalse(KickAfterimageTiming.enabledAtRange(0, 0.25D, 2));
        assertTrue(KickAfterimageTiming.enabledAtRange(1, 0.25D, 2));
        assertFalse(KickAfterimageTiming.enabledAtRange(-1, 1.0D, 0));
        assertFalse(KickAfterimageTiming.enabledAtRange(6, 1.0D, 0));
    }

    @Test
    public void rejectsInvalidInputs() {
        assertEquals(-1.0F, KickAfterimageTiming.sample(Float.NaN, FRAMES, 0, 7, 0), 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.1F, 0, 0, 7, 0), 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.1F, FRAMES, -1, 7, 0), 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.1F, FRAMES, KickAfterimageTiming.SAMPLE_COUNT, 7, 0), 0.0F);
    }
}
