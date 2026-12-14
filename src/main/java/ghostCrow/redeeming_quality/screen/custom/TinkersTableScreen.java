package ghostCrow.redeeming_quality.screen.custom;

import com.mojang.blaze3d.systems.RenderSystem;
import ghostCrow.redeeming_quality.Redeeming_quality;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class TinkersTableScreen extends AbstractContainerScreen<TinkersTableMenu> {
    private static final ResourceLocation TINKERS_TABLE_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Redeeming_quality.MODID, "textures/gui/tinkerstable/tinkers_table_screen.png");

    public TinkersTableScreen(TinkersTableMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageHeight = 184;
        this.imageWidth = 175;
        this.inventoryLabelY = 90;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TINKERS_TABLE_TEXTURE);

        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        guiGraphics.blit(TINKERS_TABLE_TEXTURE, x, y, 0, 0, imageWidth, imageHeight);
    }
    @Override
    public void render(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        super.render(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
        this.renderTooltip(pGuiGraphics, pMouseX, pMouseY);
    }


}
