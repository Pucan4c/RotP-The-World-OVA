package com.pucan4c.rotp_otw.entity;

public final class FuelTruckGeometry {
    public static final float MODEL_SCALE = 1.3F;
    public static final float REGISTERED_WIDTH = 10.0F;
    public static final float REGISTERED_HEIGHT = 3.2F;
    private static final double UNIT = MODEL_SCALE / 16.0;
    private static final double HALF_WIDTH = 17.0 * UNIT;
    private static final double HALF_LENGTH = 59.0 * UNIT;
    private static final double ROOT_HEIGHT = 18.0 * UNIT;
    private static final double LOCAL_MIN_Y = -21.0 * UNIT;
    private static final double LOCAL_MAX_Y = 18.0 * UNIT;

    private FuelTruckGeometry() {}

    public static Bounds bounds(double yawDegrees, double pitchDegrees) {
        double yaw = Math.toRadians(yawDegrees);
        double pitch = Math.toRadians(pitchDegrees);
        double cosPitch = Math.cos(pitch);
        double sinPitch = Math.abs(Math.sin(pitch));
        double z = Math.abs(cosPitch) * HALF_LENGTH
                + sinPitch * Math.max(-LOCAL_MIN_Y, LOCAL_MAX_Y);
        double xRadius = Math.abs(Math.cos(yaw)) * HALF_WIDTH + Math.abs(Math.sin(yaw)) * z;
        double zRadius = Math.abs(Math.sin(yaw)) * HALF_WIDTH + Math.abs(Math.cos(yaw)) * z;
        double y1 = cosPitch * LOCAL_MIN_Y;
        double y2 = cosPitch * LOCAL_MAX_Y;
        double minY = ROOT_HEIGHT - Math.max(y1, y2) - sinPitch * HALF_LENGTH;
        double maxY = ROOT_HEIGHT - Math.min(y1, y2) + sinPitch * HALF_LENGTH;
        return new Bounds(xRadius, maxY - minY, zRadius, -minY);
    }

    public static final class Bounds {
        public final double xRadius;
        public final double minY;
        public final double maxY;
        public final double zRadius;
        public final double renderYOffset;

        private Bounds(double xRadius, double height, double zRadius, double renderYOffset) {
            this.xRadius = xRadius;
            this.minY = 0.0;
            this.maxY = height;
            this.zRadius = zRadius;
            this.renderYOffset = renderYOffset;
        }
    }
}
