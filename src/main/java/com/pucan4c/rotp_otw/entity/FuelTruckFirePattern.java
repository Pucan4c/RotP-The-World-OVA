package com.pucan4c.rotp_otw.entity;

import java.util.Random;

public final class FuelTruckFirePattern {
    public static final int RADIUS = 6;

    private FuelTruckFirePattern() {}

    public static boolean ignite(int x, int z, float yawDegrees, Random random) {
        double angle = Math.toRadians(yawDegrees);
        double side = x * Math.cos(angle) - z * Math.sin(angle);
        double along = x * Math.sin(angle) + z * Math.cos(angle);
        double distance = side * side / 25.0 + along * along / 36.0;
        return distance <= 1.0 && random.nextFloat() < 0.68 - 0.25 * distance;
    }
}
