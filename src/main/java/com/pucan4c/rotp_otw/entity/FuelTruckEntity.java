package com.pucan4c.rotp_otw.entity;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import javax.annotation.Nullable;

import com.github.standobyte.jojo.client.ClientUtil;
import com.github.standobyte.jojo.entity.IHasHealth;
import com.pucan4c.rotp_otw.init.InitEntityTypes;
import com.pucan4c.rotp_otw.init.InitSounds;
import com.pucan4c.rotp_otw.util.mc.DamageUtil;

import net.minecraft.block.AbstractFireBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MoverType;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.network.IPacket;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityPredicates;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.fml.network.NetworkHooks;

public class FuelTruckEntity extends Entity implements IHasHealth {
    private static final DataParameter<Float> HEALTH = EntityDataManager.defineId(FuelTruckEntity.class, DataSerializers.FLOAT);
    private static final float MAX_HEALTH = 50;
    private final FuelTruckPart[] parts = new FuelTruckPart[FuelTruckGeometry.PART_COUNT];
    private int ticksBeforeExplosion = -1;
    private int ticksInAir = 0;
    @Nullable
    private Entity owner;
    @Nullable
    private UUID ownerId;
    private double tickDamageMotion = 0;
    private boolean punchedFromBelow = false;

    public FuelTruckEntity(World world) {
        this(InitEntityTypes.FUEL_TRUCK.get(), world);
    }

    public FuelTruckEntity(EntityType<FuelTruckEntity> type, World world) {
        super(type, world);
        for (int i = 0; i < parts.length; i++) {
            parts[i] = new FuelTruckPart(this);
        }
        setId(entityCounter().getAndAdd(parts.length + 1) + 1);
        updateTruckBoundingBox();
    }

    private static AtomicInteger entityCounter() {
        for (Field field : Entity.class.getDeclaredFields()) {
            if (field.getType() == AtomicInteger.class && Modifier.isStatic(field.getModifiers())) {
                try {
                    field.setAccessible(true);
                    return (AtomicInteger) field.get(null);
                }
                catch (IllegalAccessException e) {
                    throw new IllegalStateException(e);
                }
            }
        }
        throw new IllegalStateException("Entity ID counter not found");
    }

    @Override
    public void setId(int id) {
        super.setId(id);
        if (parts != null) {
            for (int i = 0; i < parts.length; i++) {
                parts[i].setId(id + i + 1);
            }
        }
    }

    @Override
    public boolean isMultipartEntity() {
        return true;
    }

    @Override
    public FuelTruckPart[] getParts() {
        return parts;
    }

    @Override
    public void setPos(double x, double y, double z) {
        super.setPos(x, y, z);
        updateTruckBoundingBox();
    }

    private AxisAlignedBB truckBoundingBox(float pitch) {
        FuelTruckGeometry.Bounds bounds = FuelTruckGeometry.bounds(yRot, pitch);
        return new AxisAlignedBB(getX() - bounds.xRadius, getY() + bounds.minY, getZ() - bounds.zRadius,
                getX() + bounds.xRadius, getY() + bounds.maxY, getZ() + bounds.zRadius);
    }

    private void updateTruckBoundingBox() {
        setBoundingBox(truckBoundingBox(xRot));
        if (parts != null) {
            AxisAlignedBB[] boxes = FuelTruckGeometry.partBounds(getX(), getY(), getZ(), yRot, xRot);
            for (int i = 0; i < parts.length; i++) {
                parts[i].setPartBounds(boxes[i]);
            }
        }
    }

    public void setOwner(Entity entity) {
        this.owner = entity;
        this.ownerId = entity != null ? entity.getUUID() : null;
    }

    @Override
    public boolean displayFireAnimation() {
        return false;
    }

    @Override
    public boolean causeFallDamage(float distance, float damageMultiplier) {
        return false;
    }

    @Override
    public boolean shouldRiderSit() {
        return false;
    }

    @Override
    public double getPassengersRidingOffset() {
       return FuelTruckGeometry.bounds(yRot, xRot).maxY * 0.95D + Math.abs(xRot) / 90D - 0.2D;
    }

    @Override
    public void push(Entity entity) {}
    
    @Override
    public boolean isPushable() {
        return false;
    }
    
    @Override
    public boolean canUpdate() {
        return super.canUpdate() || isVehicle() && getPassengers().get(0).canUpdate();
    }

    @Override
    public void tick() {
        updateTruckBoundingBox();
        boolean wasOnGround = onGround;
        super.tick();
        if (!super.canUpdate()) {
            tickCount--;
        }
        Vector3d movement = getDeltaMovement();
        if (!isNoGravity() && !punchedFromBelow) {
            setDeltaMovement(movement.add(-movement.x, -0.0467D, -movement.z));
        }
        
        tickDamageMotion = 0;
        punchedFromBelow = false;
        
        DamageSource dmgSource = DamageUtil.fuelTruckDamage(this);
        float damage = (float) -getDeltaMovement().y * 10F;
        if (!wasOnGround && damage > 0) {
            AxisAlignedBB aabb = getBoundingBox().contract(0, getBbHeight() * 0.75, 0).expandTowards(0, -getBbHeight() * 0.25, 0);
            level.getEntitiesOfClass(LivingEntity.class, aabb,
                    EntityPredicates.LIVING_ENTITY_STILL_ALIVE.and(entity -> !this.is(entity.getVehicle()))
                            .and(entity -> FuelTruckGeometry.intersectsFootprint(entity.getBoundingBox(), getX(), getZ(), yRot, xRot)))
                    .forEach(entity -> {
                        if (!entity.isInvulnerableTo(dmgSource)) {
                            if (!level.isClientSide()) {
                                entity.hurt(dmgSource, damage);
                            }
                            entity.setDeltaMovement(Vector3d.ZERO);
                        }
                    });
        }
        
        move(MoverType.SELF, getDeltaMovement());
        updateTruckBoundingBox();
        if (onGround) {
            setDeltaMovement(movement.x, 0, movement.z);
            float nextPitch = xRot > 0 ? Math.max(xRot - 6, 0) : Math.min(xRot + 6, 0);
            AxisAlignedBB nextBox = truckBoundingBox(nextPitch);
            if (!level.getCollisions(this, nextBox.deflate(1.0E-7D), entity -> false).findAny().isPresent()) {
                xRot = nextPitch;
                updateTruckBoundingBox();
            }
        }
        if (level.isClientSide() && !wasOnGround) {
            ticksInAir++;
            if (onGround) {
                level.playSound(ClientUtil.getClientPlayer(), getX(), getY(), getZ(), InitSounds.FUEL_TRUCK_LAND.get(),
                        getSoundSource(), (float) ticksInAir * 0.05F, 1.0F);
                ticksInAir = 0;
            }
        }
        
        if (ticksBeforeExplosion > 0) {
            ticksBeforeExplosion--;
        }
        else if (ticksBeforeExplosion == 0) {
            remove();
        }
        Entity owner = getOwner();
        if (!level.isClientSide() && (ticksBeforeExplosion == 0 || 
                (ticksBeforeExplosion > 0 && ticksBeforeExplosion < 40 && owner != null && distanceToSqr(owner) > 100))) {
            explode();
            remove();
        }
    }
    
    private Entity getOwner() {
        if (!level.isClientSide() && owner == null && ownerId != null) {
            owner = ((ServerWorld) level).getEntity(ownerId);
        }
        return owner;
    }

    private void explode() {
        level.explode(this, getX(), getY(0.0625D), getZ(), 4.0F, Explosion.Mode.NONE);
        igniteGround();
    }

    private void igniteGround() {
        if (level.isClientSide()) {
            return;
        }
        BlockPos center = new BlockPos(getX(), getY(), getZ());
        for (int dx = -FuelTruckFirePattern.RADIUS; dx <= FuelTruckFirePattern.RADIUS; dx++) {
            for (int dz = -FuelTruckFirePattern.RADIUS; dz <= FuelTruckFirePattern.RADIUS; dz++) {
                if (!FuelTruckFirePattern.ignite(dx, dz, yRot, random)) {
                    continue;
                }
                BlockPos start = center.offset(dx, 1, dz);
                if (!level.hasChunkAt(start)) {
                    continue;
                }
                for (int down = 0; down <= 12; down++) {
                    BlockPos pos = start.below(down);
                    if (!level.isEmptyBlock(pos)) {
                        break;
                    }
                    BlockState fire = AbstractFireBlock.getState(level, pos);
                    if (fire.canSurvive(level, pos)) {
                        level.setBlockAndUpdate(pos, fire);
                        break;
                    }
                }
            }
        }
    }

    @Override
    public boolean canCollideWith(Entity entity) {
        return false;
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }
    
    @Override
    public boolean isPickable() {
        return false;
    }

    private static final Vector3d UPWARDS_VECTOR = new Vector3d(0.0D, 1.0D, 0.0D);
    @Override
    public boolean hurt(DamageSource dmgSource, float amount) {
        if (isInvulnerableTo(dmgSource)) {
            return false;
        } else {
            if (!level.isClientSide()) {
                double cos = -1;
                if (dmgSource.getDirectEntity() != null) {
                    Vector3d dmgPos = dmgSource.getDirectEntity().getEyePosition(1.0F);
                    Vector3d dmgVec = dmgPos.vectorTo(position()).normalize();
                    cos = dmgVec.dot(UPWARDS_VECTOR);
                    double damageMotion = cos * amount * 0.08D;
                    if (damageMotion > 0) {
                        damageMotion = Math.min(-this.tickDamageMotion, damageMotion);
                        punchedFromBelow = true;
                    }
                    setDeltaMovement(getDeltaMovement().add(0, damageMotion, 0));
                    this.tickDamageMotion += damageMotion;
                }
                if (getHealth() > 0) {
                    setHealth(cos < 0 ? getHealth() - amount : getHealth() + amount);
                }
                markHurt();
                level.playSound(null, getX(), getY(), getZ(), InitSounds.FUEL_TRUCK_HIT.get(),
                        getSoundSource(), amount * 0.25F, 1.0F + (random.nextFloat() - 0.5F) * 0.3F);
            }
            return true;
        }
    }

    @Override
    public float getHealth() {
        return entityData.get(HEALTH);
    }

    @Override
    public void setHealth(float health) {
        entityData.set(HEALTH, MathHelper.clamp(health, 0.0F, getMaxHealth()));
    }

    @Override
    public float getMaxHealth() {
        return MAX_HEALTH;
    }

    @Override
    public void onSyncedDataUpdated(DataParameter<?> dataParameter) {
        super.onSyncedDataUpdated(dataParameter);
        if (HEALTH.equals(dataParameter)) {
            if (getHealth() <= 0.0F) {
                ticksBeforeExplosion = 60;
                if (!level.isClientSide()) {
                    ejectPassengers();
                }
            }
            else {
                ticksBeforeExplosion = -1;
            }
        }
    }
    
    public int getTicksBeforeExplosion() {
        return ticksBeforeExplosion;
    }
    
    @Override
    protected void defineSynchedData() {
        entityData.define(HEALTH, MAX_HEALTH);
    }

    @Override
    protected void readAdditionalSaveData(CompoundNBT nbt) {
        if (nbt.contains("Health")) {
            setHealth(nbt.getFloat("Health"));
        }
        tickCount = nbt.getInt("Age");
        if (nbt.contains("ExplosionTime")) {
            ticksBeforeExplosion = nbt.getInt("ExplosionTime");
        }
        if (nbt.hasUUID("Owner")) {
            ownerId = nbt.getUUID("Owner");
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundNBT nbt) {
        nbt.putFloat("Health", getHealth());
        nbt.putInt("Age", tickCount);
        nbt.putInt("ExplosionTime", ticksBeforeExplosion);
        if (owner != null) {
            nbt.putUUID("Owner", ownerId);
        }
    }

    @Override
    public IPacket<?> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

}
