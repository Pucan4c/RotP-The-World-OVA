package com.pucan4c.rotp_otw.action.stand;

import static org.junit.Assert.*;
import org.junit.Test;

public class KickBarrageRatesTest {
    @Test
    public void keepsNearRateAndFarIsSlightlyBelowHandBarrage() {
        assertEquals(34, KickBarrageRates.kickHitsPerSecond(100, 100, 1.0D));
        assertEquals(9, KickBarrageRates.kickHitsPerSecond(10, 100, 0.25D));
        assertEquals(14, KickBarrageRates.kickHitsPerSecond(15, 140, 0.25D));
        assertEquals(0, KickBarrageRates.kickHitsPerSecond(1, 100, 0.25D));
        assertEquals(0, KickBarrageRates.kickHitsPerSecond(0, 100, 0.25D));
    }

    @Test
    public void hitRateFallsWithRangeAndRespondsToStamina() {
        int near = KickBarrageRates.kickHitsPerSecond(100, 100, 1.0D);
        int middle = KickBarrageRates.kickHitsPerSecond(40, 100, 0.625D);
        int far = KickBarrageRates.kickHitsPerSecond(10, 100, 0.25D);
        assertTrue(near > middle && middle > far);
        assertTrue(KickBarrageRates.kickHitsPerSecond(4, 50, 0.25D) < far);
        assertEquals(0, KickBarrageRates.kickHitsPerSecond(0, 0, 1.0D));
        for (int hand = 1; hand <= 200; hand++) {
            assertTrue(KickBarrageRates.kickHitsPerSecond(hand, 300, 0.25D) < hand);
        }
    }
}
