package com.pucan4c.rotp_otw.action.stand;

import static org.junit.Assert.*;
import org.junit.Test;

public class KickBarrageRatesTest {
    @Test
    public void keepsNearRateAndFarIsSlightlyBelowHandBarrage() {
        assertEquals(34.0D, KickBarrageRates.kickHitsPerSecond(100, 100, 1.0D), 1e-6D);
        assertEquals(8.8D, KickBarrageRates.kickHitsPerSecond(10, 100, 0.25D), 1e-6D);
        assertEquals(13.2D, KickBarrageRates.kickHitsPerSecond(15, 140, 0.25D), 1e-6D);
        assertEquals(0.0D, KickBarrageRates.kickHitsPerSecond(1, 100, 0.25D), 1e-6D);
        assertEquals(0.0D, KickBarrageRates.kickHitsPerSecond(0, 100, 0.25D), 1e-6D);
    }

    @Test
    public void fractionalRateIsRetainedInsteadOfRoundingItAway() {
        assertEquals(0.0D, KickBarrageRates.fractionalHitProbability(34.0D), 1e-9D);
        assertEquals(0.04D, KickBarrageRates.fractionalHitProbability(8.8D), 1e-9D);
        assertEquals(0.01D, KickBarrageRates.fractionalHitProbability(13.2D), 1e-9D);
    }

    @Test
    public void hitRateFallsWithRangeAndRespondsToStamina() {
        double near = KickBarrageRates.kickHitsPerSecond(100, 100, 1.0D);
        double middle = KickBarrageRates.kickHitsPerSecond(10, 100, 0.625D);
        double far = KickBarrageRates.kickHitsPerSecond(10, 100, 0.25D);
        assertTrue(near > middle && middle > far);
        assertTrue(KickBarrageRates.kickHitsPerSecond(4, 50, 0.25D) < far);
        assertEquals(0.0D, KickBarrageRates.kickHitsPerSecond(0, 0, 1.0D), 1e-6D);
        for (int hand = 1; hand <= 200; hand++) {
            assertTrue(KickBarrageRates.kickHitsPerSecond(hand, 300, 0.25D) < hand);
        }
    }
}
