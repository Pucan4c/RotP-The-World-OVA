package com.pucan4c.rotp_otw.init;

import com.pucan4c.rotp_otw.entity.FuelTruckEntity;
import net.minecraft.entity.EntityType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public class InitEntities {
    // Use the same registry as the FuelTruckEntity(World) constructor.
    public static final DeferredRegister<EntityType<?>> ENTITIES = InitEntityTypes.ENTITIES;
    public static final RegistryObject<EntityType<FuelTruckEntity>> FUEL_TRUCK = InitEntityTypes.FUEL_TRUCK;
}
