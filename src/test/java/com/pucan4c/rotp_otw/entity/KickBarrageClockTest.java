package com.pucan4c.rotp_otw.entity;

import static org.junit.Assert.*;
import org.junit.Test;

public class KickBarrageClockTest {
    @Test
    public void nearIsFasterThanFarAndFarKeepsItsPreviousSpeed() {
        KickBarrageClock clock = new KickBarrageClock();
        float nearLoop = 4.4F;
        clock.tick(true, 34, 34, 1.0, nearLoop);
        assertEquals(0.0F, clock.position(0), 0.00001F);
        assertEquals(1F / 4.4F, clock.position(1), 0.00001F);
        clock.tick(true, 34, 34, 0.25, nearLoop);
        assertEquals(1F / 4.4F, clock.position(0), 0.00001F);
        assertEquals(1F / 4.4F + 1F / 4.8F, clock.position(1), 0.00001F);
        assertTrue(1F / 4.4F > 1F / 4.8F);
        assertTrue(1F / 4.8F < 1F / 4F);
        assertTrue(clock.isMoving());
    }

    @Test
    public void handlesStaminaAndResetsWhenBarrageStops() {
        KickBarrageClock clock = new KickBarrageClock();
        clock.tick(true, 20, 40, 1.0, 5);
        assertEquals(0.0F, clock.position(-1), 0.00001F);
        assertEquals(0.1F, clock.position(2), 0.00001F);
        clock.tick(true, 0, 40, 0.25, 5);
        assertEquals(0.1F, clock.position(1), 0.00001F);
        assertFalse(clock.isMoving());
        clock.tick(false, 20, 40, 1.0, 5);
        assertEquals(0.0F, clock.position(1), 0.00001F);
    }
}
