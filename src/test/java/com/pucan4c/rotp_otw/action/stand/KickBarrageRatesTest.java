package com.pucan4c.rotp_otw.action.stand;

import static org.junit.Assert.*;
import org.junit.Test;

public class KickBarrageRatesTest {
    @Test
    public void nearIsSlightlySlowerAndFarDoesNotBecomeNearlyStationary() {
        // At default speed, 0.5.25 used 40 hits/s near and 4 hits/s at maximum range.
        assertEquals(34, KickBarrageRates.kickHitsPerSecond(100, 100));
        assertEquals(19, KickBarrageRates.kickHitsPerSecond(10, 100));
        assertEquals(27, KickBarrageRates.kickHitsPerSecond(80, 100));
    }

    @Test
    public void referenceSpeedStillAccountsForExhaustionAndZero() {
        assertEquals(0, KickBarrageRates.kickHitsPerSecond(0, 0));
        assertTrue(KickBarrageRates.kickHitsPerSecond(0, 50)
                < KickBarrageRates.kickHitsPerSecond(0, 100));
    }
}
