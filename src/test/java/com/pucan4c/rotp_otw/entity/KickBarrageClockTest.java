package com.pucan4c.rotp_otw.entity;

import static org.junit.Assert.*;
import org.junit.Test;

public class KickBarrageClockTest {
    @Test
    public void integratesChangingHitSpeedWithoutJumping() {
        KickBarrageClock clock = new KickBarrageClock();
        clock.tick(true, 40, 40, 5);
        assertEquals(0.0F, clock.position(0), 0.00001F);
        assertEquals(0.1F, clock.position(0.5F), 0.00001F);
        assertEquals(0.2F, clock.position(1), 0.00001F);
        assertTrue(clock.isMoving());
        clock.tick(true, 10, 40, 5);
        assertEquals(0.2F, clock.position(0), 0.00001F);
        assertEquals(0.25F, clock.position(1), 0.00001F);
        clock.tick(true, 0, 40, 5);
        assertEquals(0.25F, clock.position(0.5F), 0.00001F);
        assertFalse(clock.isMoving());
    }

    @Test
    public void resetsWhenBarrageStopsAndClampsInterpolation() {
        KickBarrageClock clock = new KickBarrageClock();
        clock.tick(true, 20, 40, 5);
        assertEquals(0.0F, clock.position(-1), 0.00001F);
        assertEquals(0.1F, clock.position(2), 0.00001F);
        clock.tick(false, 20, 40, 5);
        assertEquals(0.0F, clock.position(1), 0.00001F);
        clock.tick(true, 1, 0, 5);
        assertEquals(0.0F, clock.position(1), 0.00001F);
    }
}
