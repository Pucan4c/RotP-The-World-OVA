package com.pucan4c.rotp_otw.entity;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class FuelTruckGeometryTest {
    @Test
    public void rotatedModelCornersStayInsideHitbox() {
        double unit = FuelTruckGeometry.MODEL_SCALE / 16.0;
        double[] xs = {-16.3 * unit, 16.3 * unit};
        double[] ys = {-20.5 * unit, 18.0 * unit};
        double[] zs = {-57.9 * unit, 57.535 * unit};
        for (int yaw = -180; yaw <= 180; yaw += 15) {
            for (int pitch = -180; pitch <= 180; pitch += 15) {
                FuelTruckGeometry.Bounds box = FuelTruckGeometry.bounds(yaw, pitch);
                assertTrue(Math.abs(box.minY) < 1e-9);
                assertTrue(box.maxY > 0);
                double cy = Math.cos(Math.toRadians(yaw));
                double sy = Math.sin(Math.toRadians(yaw));
                double cp = Math.cos(Math.toRadians(pitch));
                double sp = Math.sin(Math.toRadians(pitch));
                for (double x : xs) for (double y : ys) for (double z : zs) {
                    double rotatedY = cp * y - sp * z;
                    double rotatedZ = sp * y + cp * z;
                    double worldX = cy * x + sy * rotatedZ;
                    double worldY = 18 * unit - rotatedY + box.renderYOffset;
                    double worldZ = -(-sy * x + cy * rotatedZ);
                    assertTrue(Math.abs(worldX) <= box.xRadius + 1e-6);
                    assertTrue(worldY >= box.minY - 1e-6 && worldY <= box.maxY + 1e-6);
                    assertTrue(Math.abs(worldZ) <= box.zRadius + 1e-6);
                }
            }
        }
    }

    @Test
    public void changingPitchCannotMoveHitboxBelowEntityPosition() {
        double positionY = 64.0;
        for (int i = 0; i < 100; i++) {
            FuelTruckGeometry.Bounds bounds = FuelTruckGeometry.bounds(30.0, 65.0 - i * 0.5);
            positionY += bounds.minY;
        }
        assertTrue(Math.abs(positionY - 64.0) < 1e-9);
    }

    @Test
    public void tiltedTruckRemainsAboveItsCollisionBase() {
        FuelTruckGeometry.Bounds flat = FuelTruckGeometry.bounds(30, 0);
        for (double pitch : new double[] {-60, -30, 30, 60}) {
            FuelTruckGeometry.Bounds tilted = FuelTruckGeometry.bounds(30, pitch);
            assertTrue(tilted.maxY > flat.maxY);
            assertTrue(Math.abs(tilted.minY) < 1e-9);
            assertTrue(tilted.renderYOffset > flat.renderYOffset);
        }
    }

    @Test
    public void uprightTruckHasLongRectangularBox() {
        FuelTruckGeometry.Bounds bounds = FuelTruckGeometry.bounds(0, 0);
        assertTrue(bounds.zRadius * 2 > 9.5);
        assertTrue(bounds.xRadius * 2 < 3.0);
        assertTrue(Math.abs(bounds.minY) < 1e-6);
        assertTrue(bounds.maxY > 3.1);
    }
}
