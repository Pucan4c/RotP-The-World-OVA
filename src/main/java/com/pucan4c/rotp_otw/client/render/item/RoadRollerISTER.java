package com.pucan4c.rotp_otw.client.render.item;

import com.pucan4c.rotp_otw.client.render.RoadRollerRenderer;
import com.pucan4c.rotp_otw.entity.FuelTruckGeometry;
import com.pucan4c.rotp_otw.init.InitItems;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;

import net.minecraft.client.renderer.IRenderTypeBuffer;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.model.ItemCameraTransforms;
import net.minecraft.client.renderer.tileentity.ItemStackTileEntityRenderer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class RoadRollerISTER extends ItemStackTileEntityRenderer {
    private final RoadRollerItemModel heldModel = new RoadRollerItemModel(-18.0F);
    private final RoadRollerItemModel itemModel = new RoadRollerItemModel(0.0F);

    @Override
    public void renderByItem(ItemStack itemStack, ItemCameraTransforms.TransformType transformType, MatrixStack matrixStack, 
            IRenderTypeBuffer renderTypeBuffer, int light, int overlay) {
        Item item = itemStack.getItem();
        if (item == InitItems.ROAD_ROLLER.get()) {
            matrixStack.pushPose();
            boolean held = transformType == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND
                    || transformType == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND
                    || transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND
                    || transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND;
            RoadRollerItemModel model = held ? heldModel : itemModel;
            if (!held) {
                matrixStack.translate(0.5D, 0.5D, 0.5D);
            }
            matrixStack.scale(1.0F, -1.0F, -1.0F);
            float itemScale = FuelTruckGeometry.ITEM_MODEL_SCALE / FuelTruckGeometry.MODEL_SCALE;
            matrixStack.scale(itemScale, itemScale, itemScale);
            IVertexBuilder vertexBuilder = ItemRenderer.getFoilBufferDirect(
                    renderTypeBuffer, model.renderType(RoadRollerRenderer.TEXTURE), false, itemStack.hasFoil());
            model.renderToBuffer(matrixStack, vertexBuilder, light, overlay, 1.0F, 1.0F, 1.0F, 1.0F);
            matrixStack.popPose();
        }
    }
}
