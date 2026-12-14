package com.pucan4c.rotp_otw.client.render;

import static org.junit.Assert.*;

import org.junit.Test;

public class KickAfterimageTimingTest {
    private static final int FRAMES = 4;

    @Test
    public void ghostsOnlyAppearDuringExtensionAndStayBehindTheLeg() {
        for (int step = 0; step < 8000; step++) {
            float position = step / 1000.0F;
            float scaled = (position - (float) Math.floor(position)) * FRAMES;
            int segment = (int) scaled;
            for (int sample = 0; sample < KickAfterimageTiming.SAMPLE_COUNT; sample++) {
                float ghost = KickAfterimageTiming.sample(position, FRAMES, sample);
                if (segment % 2 == 1) {
                    assertEquals(-1.0F, ghost, 0.0F);
                }
                else if (ghost >= 0) {
                    assertTrue(ghost >= (float) segment / FRAMES);
                    assertTrue(ghost < scaled / FRAMES);
                }
            }
        }
    }

    @Test
    public void bothKicksHaveVisibleSamplesAndRetractionHasNone() {
        assertTrue(KickAfterimageTiming.sample(0.125F, FRAMES, 0) >= 0.0F);
        assertTrue(KickAfterimageTiming.sample(0.625F, FRAMES, 2) >= 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.25F, FRAMES, 0), 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.75F, FRAMES, 0), 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(1.0F, FRAMES, 0), 0.0F);
    }

    @Test
    public void sixSamplesAreDistinctAndRemainInsideTheOutgoingKick() {
        assertEquals(6, KickAfterimageTiming.SAMPLE_COUNT);
        float prior = Float.POSITIVE_INFINITY;
        for (int i = 0; i < KickAfterimageTiming.SAMPLE_COUNT; i++) {
            float sample = KickAfterimageTiming.sample(0.20F, FRAMES, i);
            assertTrue(sample >= 0.0F);
            assertTrue(sample < prior);
            prior = sample;
        }
    }

    @Test
    public void rejectsInvalidInputs() {
        assertEquals(-1.0F, KickAfterimageTiming.sample(Float.NaN, FRAMES, 0), 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.1F, 0, 0), 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.1F, FRAMES, -1), 0.0F);
        assertEquals(-1.0F, KickAfterimageTiming.sample(0.1F, FRAMES, KickAfterimageTiming.SAMPLE_COUNT), 0.0F);
    }
}
