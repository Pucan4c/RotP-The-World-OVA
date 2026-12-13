package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.client.render.entity.pose.IModelPose;

import net.minecraft.entity.Entity;
import net.minecraft.util.HandSide;

import java.util.function.UnaryOperator;

/**
 * A barrage loop that goes through several poses instead of two.
 *
 * The clip that this is taken from pulls the leg in, throws it out and brings it back
 * before the next hit, so the loop needs three poses. The completion of the loop is
 * split evenly between them.
 */
public class BarragePoseLoop<T extends Entity> implements IModelPose<T> {
    private final IModelPose<T>[] poses;
    private UnaryOperator<Float> easing = x -> x;

    @SafeVarargs
    public BarragePoseLoop(IModelPose<T>... poses) {
        this.poses = poses;
    }

    @Override
    public void poseModel(float rotationAmount, T entity, float ticks,
            float yRotOffsetRad, float xRotRad, HandSide side) {
        float progress = easing.apply(rotationAmount) * poses.length;
        int index = Math.min((int) progress, poses.length - 1);
        float step = progress - index;
        poses[index].poseModel(step, entity, ticks, yRotOffsetRad, xRotRad, side);
    }

    @Override
    public BarragePoseLoop<T> setEasing(UnaryOperator<Float> function) {
        this.easing = function;
        return this;
    }
}
