package com.pucan4c.rotp_otw.action.stand;

import com.github.standobyte.jojo.init.ModSounds;
import com.pucan4c.rotp_otw.RotpOTWA;

import net.minecraft.util.SoundCategory;
import net.minecraftforge.event.entity.PlaySoundAtEntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Suppresses only the fallback sound emitted synchronously by Time Breaker. */
@Mod.EventBusSubscriber(modid = RotpOTWA.MOD_ID)
public final class TimeBreakerSoundEvents {
    private TimeBreakerSoundEvents() {}

    @SubscribeEvent
    public static void onPlaySound(PlaySoundAtEntityEvent event) {
        if (TimeBreakerSoundScope.isActive() && event.getEntity() == null
                && event.getCategory() == SoundCategory.AMBIENT
                && event.getSound() == ModSounds.THE_WORLD_TIME_STOP_UNREVEALED.get()) {
            event.setCanceled(true);
        }
    }
}
