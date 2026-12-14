package com.pucan4c.rotp_otw.entity;

import static org.junit.Assert.*;
import org.junit.Test;

public class KickBarrageClockTest {
    @Test
    public void animationSlowsWithDistanceWithoutJumping() {
        KickBarrageClock clock = new KickBarrageClock();
        float nearLoop = 4.9F;
        clock.tick(true, 34, 34, 1.0, nearLoop);
        float nearStep = clock.position(1);
        assertEquals(1F / 4.9F, nearStep, 0.00001F);

        clock.tick(true, 34, 34, 0.625, nearLoop);
        assertEquals(nearStep, clock.position(0), 0.00001F);
        float midStep = clock.position(1) - clock.position(0);
        assertEquals(1F / 6.65F, midStep, 0.00001F);

        clock.tick(true, 34, 34, 0.25, nearLoop);
        float farStep = clock.position(1) - clock.position(0);
        assertEquals(1F / 8.4F, farStep, 0.00001F);
        assertTrue(nearStep > midStep && midStep > farStep);
        assertTrue(farStep < 1F / 4F);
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
