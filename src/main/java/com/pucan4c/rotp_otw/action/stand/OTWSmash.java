package com.pucan4c.rotp_otw.action.stand;

import com.github.standobyte.jojo.action.ActionTarget;
import com.github.standobyte.jojo.action.stand.StandEntityHeavyAttack;
import com.github.standobyte.jojo.action.stand.punch.StandEntityPunch;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.entity.stand.StandEntityTask;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;
import com.github.standobyte.jojo.util.mc.damage.StandEntityDamageSource;

import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class OTWSmash extends StandEntityHeavyAttack {

    public OTWSmash(Builder builder) {super(builder);
    }

    // The finisher comes down on the target from above, so the ground under it cracks: a
    // small crater of the same footprint as the target, at most two blocks deep.
    private static final int CRATER_RADIUS = 1;
    private static final int CRATER_DEPTH = 2;

    @Override
    public void standPerform(World world, StandEntity standEntity, IStandPower userPower, StandEntityTask task) {
        super.standPerform(world, standEntity, userPower, task);
        if (!world.isClientSide() && task.getTarget().getType() == ActionTarget.TargetType.ENTITY) {
            Entity target = task.getTarget().getEntity();
            if (target != null) {
                crushGround(standEntity, target);
            }
        }
    }

    // Starting from the feet of the target, the two blocks below it are sought first, so
    // that a mob standing on the surface leaves nothing but a shallow dip behind.
    private void crushGround(StandEntity stand, Entity target) {
        BlockPos feet = target.blockPosition();
        for (int dy = 0; dy >= -CRATER_DEPTH; dy--) {
            for (int dx = -CRATER_RADIUS; dx <= CRATER_RADIUS; dx++) {
                for (int dz = -CRATER_RADIUS; dz <= CRATER_RADIUS; dz++) {
                    if (Math.abs(dx) + Math.abs(dz) > CRATER_RADIUS) {
                        continue;
                    }
                    BlockPos pos = feet.offset(dx, dy, dz);
                    BlockState state = stand.level.getBlockState(pos);
                    if (!state.isAir(stand.level, pos)) {
                        stand.breakBlock(pos, state, true);
                    }
                }
            }
        }
    }

    @Override
    public StandEntityPunch punchEntity(StandEntity stand, Entity target, StandEntityDamageSource dmgSource) {
        return super.punchEntity(stand, target, dmgSource)
                .addKnockback(3.5F + stand.getLastHeavyFinisherValue())
                .knockbackYRotDeg(0)
                .knockbackXRot(-10)
                .disableBlocking((float) stand.getProximityRatio(target) - 0.25F);
    }
}
