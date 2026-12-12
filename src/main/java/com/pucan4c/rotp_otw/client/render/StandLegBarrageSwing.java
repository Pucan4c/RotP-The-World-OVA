package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.client.render.entity.model.stand.HumanoidStandModel;
import com.github.standobyte.jojo.client.render.entity.pose.anim.barrage.ArmBarrageSwing;
import com.github.standobyte.jojo.client.render.entity.pose.anim.barrage.IBarrageAnimation;

import net.minecraft.client.renderer.entity.model.EntityModel;
import net.minecraft.entity.Entity;
import net.minecraft.util.HandSide;

/**
 * An afterimage swing for the kick barrage: renders the model with only one leg
 * visible, instead of an arm like the regular fist barrage does.
 */
public class StandLegBarrageSwing extends ArmBarrageSwing {

    public StandLegBarrageSwing(IBarrageAnimation barrageAnim, float ticks, float ticksMax, HandSide side, double maxOffset) {
        super(barrageAnim, ticks, ticksMax, side, maxOffset);
    }

    @Override
    protected void setArmOnlyModelVisibility(Entity entity, EntityModel model, HandSide side) {
        if (model instanceof HumanoidStandModel) {
            HumanoidStandModel<?> humanoid = (HumanoidStandModel<?>) model;
            humanoid.head.visible = false;
            humanoid.torso.visible = false;
            humanoid.getArm(HandSide.LEFT).visible = false;
            humanoid.getArm(HandSide.RIGHT).visible = false;
            humanoid.getLeg(HandSide.LEFT).visible = side == HandSide.LEFT;
            humanoid.getLeg(HandSide.RIGHT).visible = side == HandSide.RIGHT;
        }
    }
}
