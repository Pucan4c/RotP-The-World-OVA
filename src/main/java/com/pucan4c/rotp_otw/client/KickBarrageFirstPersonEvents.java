package com.pucan4c.rotp_otw.client;

import com.github.standobyte.jojo.power.impl.stand.IStandPower;
import com.pucan4c.rotp_otw.RotpOTWA;
import com.pucan4c.rotp_otw.action.stand.OTWKickBarrage;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = RotpOTWA.MOD_ID, value = Dist.CLIENT)
public final class KickBarrageFirstPersonEvents {
    private KickBarrageFirstPersonEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void hideHands(RenderHandEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.getCameraEntity() != mc.player
                || !mc.options.getCameraType().isFirstPerson()) {
            return;
        }
        IStandPower.getStandPowerOptional(mc.player).ifPresent(power -> {
            if (power.getStandManifestation() instanceof OTWEntity) {
                OTWEntity stand = (OTWEntity) power.getStandManifestation();
                if (stand.isArmsOnlyMode() && stand.getStandPose() == OTWKickBarrage.KICK_BARRAGE) {
                    event.setCanceled(true);
                }
            }
        });
    }
}
