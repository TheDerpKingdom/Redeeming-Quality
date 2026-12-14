package ghostCrow.redeeming_quality.block.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.logging.LogUtils;
import com.mojang.math.Axis;
import ghostCrow.redeeming_quality.block.entity.ExaminerTableEntity;
import ghostCrow.redeeming_quality.component.ForgottenItemComponents;
import ghostCrow.redeeming_quality.item.RQItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import org.slf4j.Logger;

public class ExaminerTableRenderer implements BlockEntityRenderer<ExaminerTableEntity> {
   public ExaminerTableRenderer(BlockEntityRendererProvider.Context context)
   {}
    private static final Logger LOGGER = LogUtils.getLogger();



    @Override
    public void render(ExaminerTableEntity examinerTable, float tick, PoseStack poseStack,
                       MultiBufferSource multiBufferSource, int light, int overlay)
    {
        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        ItemStack mainItem = examinerTable.inventory.getStackInSlot(0);
        ItemStack cleaningItem = ItemStack.EMPTY;
        if(mainItem.has(ForgottenItemComponents.CLEANING_TOOL))
        {
            cleaningItem = getToolToUse(mainItem.get(ForgottenItemComponents.CLEANING_TOOL));
        }


        if(!mainItem.isEmpty())
        {
            poseStack.pushPose();
            poseStack.translate(0.5f, 1.05f, 0.5f);
            poseStack.scale(0.5f, 0.5f, 0.5f);
            poseStack.mulPose(Axis.XP.rotationDegrees(90));
            itemRenderer.renderStatic(mainItem, ItemDisplayContext.FIXED, getLightLevel(examinerTable.getLevel(),
                    examinerTable.getBlockPos()), OverlayTexture.NO_OVERLAY, poseStack, multiBufferSource, examinerTable.getLevel(), 1);
            poseStack.popPose();
        }
        if(!cleaningItem.isEmpty())
        {
            poseStack.pushPose();
            poseStack.translate(0.5f, 1.75f, 0.5f);
            poseStack.scale(0.5f, 0.5f, 0.5f);
            poseStack.mulPose(Axis.XP.rotationDegrees(0));

            itemRenderer.renderStatic(cleaningItem, ItemDisplayContext.FIXED, getLightLevel(examinerTable.getLevel(),
                    examinerTable.getBlockPos()), OverlayTexture.NO_OVERLAY, poseStack, multiBufferSource, examinerTable.getLevel(), 1);
            poseStack.popPose();
        }

    }

    private int getLightLevel(Level level, BlockPos pos) {
        BlockPos finalPos = new BlockPos(pos.getX(), pos.getY() +1, pos.getZ());

        int bLight = level.getBrightness(LightLayer.BLOCK, finalPos);
        int sLight = level.getBrightness(LightLayer.SKY, finalPos);
        return LightTexture.pack(bLight, sLight);
    }

    public static ItemStack getToolToUse(String item){
        ResourceLocation id = ResourceLocation.tryParse(item);
        if(id == null){return ItemStack.EMPTY;}
        Item convert = BuiltInRegistries.ITEM.get(id);
        if(convert == Items.AIR){return ItemStack.EMPTY;}
        return new ItemStack(convert);
    }

}
