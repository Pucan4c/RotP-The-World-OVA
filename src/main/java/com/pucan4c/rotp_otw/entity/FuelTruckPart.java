package com.pucan4c.rotp_otw.entity;

import net.minecraft.entity.Entity;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.entity.PartEntity;

public class FuelTruckPart extends PartEntity<FuelTruckEntity> {
    public FuelTruckPart(FuelTruckEntity parent) {
        super(parent);
    }

    public void setPartBounds(AxisAlignedBB bounds) {
        setPos((bounds.minX + bounds.maxX) * 0.5D, bounds.minY, (bounds.minZ + bounds.maxZ) * 0.5D);
        setBoundingBox(bounds);
        FuelTruckEntity parent = getParent();
        xOld = parent.xOld + getX() - parent.getX();
        yOld = parent.yOld + getY() - parent.getY();
        zOld = parent.zOld + getZ() - parent.getZ();
    }

    @Override
    protected void defineSynchedData() {}

    @Override
    protected void readAdditionalSaveData(CompoundNBT nbt) {}

    @Override
    protected void addAdditionalSaveData(CompoundNBT nbt) {}

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        return !source.isExplosion() && !isInvulnerableTo(source) && getParent().hurt(source, amount);
    }

    @Override
    public boolean is(Entity entity) {
        return this == entity || getParent() == entity;
    }
}
