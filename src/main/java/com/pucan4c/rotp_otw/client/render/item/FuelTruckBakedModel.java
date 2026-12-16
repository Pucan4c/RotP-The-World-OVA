package com.pucan4c.rotp_otw.client.render.item;

import com.github.standobyte.jojo.client.render.item.RoadRollerBakedModel;
import com.mojang.blaze3d.matrix.MatrixStack;

import net.minecraft.client.renderer.model.IBakedModel;
import net.minecraft.client.renderer.model.ItemCameraTransforms.TransformType;

public class FuelTruckBakedModel extends RoadRollerBakedModel {
    private final IBakedModel truckModel;
    private final IBakedModel inventoryModel;

    public FuelTruckBakedModel(IBakedModel truckModel, IBakedModel inventoryModel) {
        super(truckModel);
        this.truckModel = truckModel;
        this.inventoryModel = inventoryModel;
    }

    @Override
    public boolean doesHandlePerspectives() {
        return true;
    }

    @Override
    public IBakedModel handlePerspective(TransformType type, MatrixStack matrixStack) {
        return (type == TransformType.GUI ? inventoryModel : truckModel).handlePerspective(type, matrixStack);
    }
}
