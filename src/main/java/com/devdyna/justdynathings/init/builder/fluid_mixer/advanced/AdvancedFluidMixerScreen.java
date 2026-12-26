package com.devdyna.justdynathings.init.builder.fluid_mixer.advanced;

import com.devdyna.cakesticklib.api.primitive.Size;
import com.devdyna.justdynathings.api.fluid_mixer.BaseFluidMixerScreen;
import com.direwolf20.justdirethings.common.blockentities.basebe.FluidMachineBE;
import com.direwolf20.justdirethings.common.blockentities.basebe.PoweredMachineBE;
import com.direwolf20.justdirethings.util.MagicHelpers;
import com.direwolf20.justdirethings.util.MiscTools;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class AdvancedFluidMixerScreen extends BaseFluidMixerScreen<AdvancedFluidMixerGUI> {

    private AdvancedFluidMixerGUI gui;

    public AdvancedFluidMixerScreen(AdvancedFluidMixerGUI container, Inventory inv, Component name) {
        super(container, inv, name);
        this.gui = container;
    }

    @Override
    public void init() {
        super.init();
    }

    @Override
    protected Size getRedstoneButtonPos() {
        return Size.of(154, 38);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTicks) {
        super.extractBackground(graphics, mouseX, mouseY, partialTicks);
        renderFluidTank(graphics, mouseX, mouseY, partialTicks, 1);
    }

    protected void extractTooltip(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        super.extractTooltip(graphics, mouseX, mouseY);
        fluidBarTooltip(graphics, mouseX, mouseY, 1);
    }

    /*
     * TODO PR : #JDT/516 Improved BaseMachineScreen to allow addons to override
     *
     * https://github.com/Direwolf20-MC/JustDireThings/pull/516
     */

    private void renderFluidTank(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTicks, int tank) {
        if (baseMachineBE instanceof FluidMachineBE fluidMachineBE) {
            int offset = getFluidBarOffset(tank);
            graphics.blit(RenderPipelines.GUI_TEXTURED, FLUIDBAR, topSectionLeft + offset, topSectionTop + 5, 0.0F,
                    0.0F, 18, 72, 36, 72);
            int maxMB = fluidMachineBE.getMaxMB();
            if (maxMB > 0)
                renderFluid(graphics, topSectionLeft + offset + 1, topSectionTop + 5 + 72 - 1, 16,
                        ((this.gui.getFluidAmount(tank) * 70) / maxMB), tank);

            graphics.blit(RenderPipelines.GUI_TEXTURED, FLUIDBAR, topSectionLeft + offset, topSectionTop + 5, 18.0F,
                    0.0F, 18, 72, 36, 72);
        }
    }

    public void renderFluid(GuiGraphicsExtractor graphics, int startX, int startY, int width, int height) {
        renderFluid(graphics, startX, startY, width, height, 0);
    }

    public void renderFluid(GuiGraphicsExtractor graphics, int startX, int startY, int width, int height, int tank) {

        var f = gui.getFluidStack(tank);

        if (f.isEmpty() || height <= 0)
            return;

        var model = Minecraft.getInstance().getModelManager()
                .getFluidStateModelSet().get(f.getFluid().defaultFluidState());

        var source = model.fluidTintSource();

        var remain = height;
        var y = startY;
        while (remain > 0) {
            var drawHeight = Math.min(16, remain);

            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, model.stillMaterial().sprite(), startX, y - drawHeight,
                    width, drawHeight, ((source != null ? source.colorAsStack(f) : -1) | 0xFF000000));

            remain -= drawHeight;
            y -= drawHeight;
        }
    }

    public int getFluidBarOffset() {
        return getFluidBarOffset(0);
    }

    public int getFluidBarOffset(int t) {
        if (t == 0)
            return this.baseMachineBE instanceof PoweredMachineBE ? 24 : this.getEnergyBarOffset();

        return 110 + (t * 24);
    }

    @Override
    public void fluidBarTooltip(GuiGraphicsExtractor arg0, int arg1, int arg2) {
        fluidBarTooltip(arg0, arg1, arg2, 0);
    }

    public void fluidBarTooltip(GuiGraphicsExtractor graphics, int pX, int pY, int tank) {
        if (baseMachineBE instanceof FluidMachineBE be) {
            if (MiscTools.inBounds(topSectionLeft + getFluidBarOffset(tank), topSectionTop + 5, 18, 72, pX, pY)) {
                Component msg = Minecraft.getInstance().hasShiftDown()
                        ? Component.translatable("justdirethings.screen.fluid",
                                this.gui.getFluidStack(tank).getHoverName(),
                                MagicHelpers.formatted(this.gui.getFluidAmount(tank)),
                                MagicHelpers.formatted(be.getMaxMB()))
                        : Component.translatable("justdirethings.screen.fluid",
                                this.gui.getFluidStack(tank).getHoverName(),
                                MagicHelpers.withSuffix(this.gui.getFluidAmount(tank)),
                                MagicHelpers.withSuffix(be.getMaxMB()));
                graphics.setTooltipForNextFrame(font, msg, pX, pY);
            }
        }
    }

}