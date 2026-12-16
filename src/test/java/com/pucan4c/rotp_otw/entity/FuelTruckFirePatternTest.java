package com.pucan4c.rotp_otw.entity;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Random;

import org.junit.Test;

public class FuelTruckFirePatternTest {
    @Test
    public void patchIsRandomAndBounded() {
        Random first = new Random(12345);
        Random second = new Random(54321);
        int count = 0;
        int differences = 0;
        for (int x = -6; x <= 6; x++) {
            for (int z = -6; z <= 6; z++) {
                boolean a = FuelTruckFirePattern.ignite(x, z, 0, first);
                boolean b = FuelTruckFirePattern.ignite(x, z, 0, second);
                if (a) count++;
                if (a != b) differences++;
                if (x * x / 25.0 + z * z / 36.0 > 1.0) assertFalse(a);
            }
        }
        assertTrue(count > 0 && count < 100);
        assertTrue(differences > 0);
    }
}
