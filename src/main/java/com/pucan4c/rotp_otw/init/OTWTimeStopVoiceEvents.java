package com.pucan4c.rotp_otw.init;

import com.github.standobyte.jojo.capability.world.TimeStopHandler;
import com.github.standobyte.jojo.capability.world.WorldUtilCapProvider;
import com.github.standobyte.jojo.init.ModStatusEffects;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;
import com.github.standobyte.jojo.util.mod.JojoModUtil;
import com.pucan4c.rotp_otw.RotpOTWA;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.ChunkPos;
import net.minecraftforge.event.entity.living.PotionEvent.PotionExpiryEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** OVA equivalent of The World's reaction when movement ends in stopped time. */
@Mod.EventBusSubscriber(modid = RotpOTWA.MOD_ID)
public final class OTWTimeStopVoiceEvents {
    private OTWTimeStopVoiceEvents() {}

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onTimeStopMovementExpired(PotionExpiryEvent event) {
        LivingEntity user = event.getEntityLiving();
        if (user.level.isClientSide() || event.getPotionEffect().getEffect() != ModStatusEffects.TIME_STOP.get()) {
            return;
        }
        ChunkPos chunk = new ChunkPos(user.blockPosition());
        if (!TimeStopHandler.isTimeStopped(user.level, chunk)
                || !IStandPower.getStandPowerOptional(user).map(power -> power.hasPower()
                        && power.getType() == InitStands.STAND_OTW.getStandType()).orElse(false)) {
            return;
        }
        user.level.getCapability(WorldUtilCapProvider.CAPABILITY).ifPresent(cap -> {
            if (cap.getTimeStopHandler().getTimeStopTicks(chunk) >= 40) {
                JojoModUtil.sayVoiceLine(user, InitSounds.DIOVA_CANT_MOVE.get());
            }
        });
    }
}
