package com.pucan4c.rotp_otw.client;

import com.pucan4c.rotp_otw.RotpOTWA;
import com.pucan4c.rotp_otw.entity.FuelTruckEntity;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputUpdateEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = RotpOTWA.MOD_ID, value = Dist.CLIENT)
public final class FuelTruckInputEvents {
    private FuelTruckInputEvents() {}

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onInput(InputUpdateEvent event) {
        if (event.getEntity().getVehicle() instanceof FuelTruckEntity) {
            event.getMovementInput().jumping = false;
        }
    }
}
