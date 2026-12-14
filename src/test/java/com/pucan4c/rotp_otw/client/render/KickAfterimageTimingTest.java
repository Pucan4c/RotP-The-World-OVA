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
                float swing = KickAfterimageTiming.sample(position, FRAMES, i);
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
        assertEquals(8, KickAfterimageTiming.SAMPLE_COUNT);
        assertTrue(KickAfterimageTiming.sample(0.04F, FRAMES, 0) >= 0);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.04F, FRAMES, 2), 0.0F);
        float older = KickAfterimageTiming.sample(0.20F, FRAMES, 0);
        float newer = KickAfterimageTiming.sample(0.20F, FRAMES, 5);
        assertTrue(older > newer && newer >= 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.25F, FRAMES, 0), 0.0F);
        assertTrue(KickAfterimageTiming.sample(0.625F, FRAMES, 2) >= 0.0F);
    }

    @Test
    public void nearRangeAddsTrailsWithoutRemovingTheFarRangeTrails() {
        assertEquals(6, KickAfterimageTiming.sampleCount(0.25D));
        assertEquals(7, KickAfterimageTiming.sampleCount(0.625D));
        assertEquals(8, KickAfterimageTiming.sampleCount(1.0D));
        assertEquals(6, KickAfterimageTiming.sampleCount(-1.0D));
        assertEquals(8, KickAfterimageTiming.sampleCount(2.0D));
        assertTrue(KickAfterimageTiming.sample(0.15F, FRAMES, 6) >= 0);
        assertTrue(KickAfterimageTiming.sample(0.15F, FRAMES, 7) >= 0);
    }

    @Test
    public void rejectsInvalidInputs() {
        assertEquals(-1.0F, KickAfterimageTiming.sample(Float.NaN, FRAMES, 0), 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.1F, 0, 0), 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.1F, FRAMES, -1), 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.1F, FRAMES, KickAfterimageTiming.SAMPLE_COUNT), 0.0F);
    }
}
