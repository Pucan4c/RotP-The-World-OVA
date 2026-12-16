package com.pucan4c.rotp_otw.client;

import com.pucan4c.rotp_otw.RotpOTWA;
import com.pucan4c.rotp_otw.client.render.OTWRenderer;
import com.pucan4c.rotp_otw.client.render.RoadRollerRenderer;
import com.pucan4c.rotp_otw.client.render.item.FuelTruckBakedModel;
import com.pucan4c.rotp_otw.init.InitEntities;
import com.pucan4c.rotp_otw.init.InitItems;
import com.pucan4c.rotp_otw.init.InitStands;

import net.minecraft.client.renderer.model.IBakedModel;
import net.minecraft.client.renderer.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = RotpOTWA.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientInit {
    private static final ModelResourceLocation FUEL_TRUCK_INVENTORY =
            new ModelResourceLocation(new ResourceLocation(RotpOTWA.MOD_ID, "fuel_truck_inventory"), "inventory");

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        ModelLoader.addSpecialModel(FUEL_TRUCK_INVENTORY);
    }

    @SubscribeEvent
    public static void bakeModels(ModelBakeEvent event) {
        ModelResourceLocation truckLocation = new ModelResourceLocation(InitItems.ROAD_ROLLER.get().getRegistryName(), "inventory");
        IBakedModel truck = event.getModelRegistry().get(truckLocation);
        IBakedModel icon = event.getModelRegistry().get(FUEL_TRUCK_INVENTORY);
        if (truck != null && icon != null) {
            event.getModelRegistry().put(truckLocation, new FuelTruckBakedModel(truck, icon));
        }
    }
    
    @SubscribeEvent
    public static void onFMLClientSetup(FMLClientSetupEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(
                InitStands.STAND_OTW.getEntityType(), OTWRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(
                InitEntities.FUEL_TRUCK.get(), RoadRollerRenderer::new);
    }
}
