package com.devdyna.justdynathings.api.goo;

import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.justdynathings.init.types.zItems;
import com.direwolf20.justdirethings.client.blockentityrenders.baseber.GooBlockRender_Base;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;

public class EnergyGooRender extends GooBlockRender_Base<BaseFEGooBE> {

   private ItemModelResolver itemModelResolver;

   public EnergyGooRender(BlockEntityRendererProvider.Context ctx) {
      super(ctx);
      this.itemModelResolver = ctx.itemModelResolver();
   }

   public GooBlockRenderState createRenderState() {
      return new GooBlockRenderState();
   }

   @Override
   public void extractRenderState(BaseFEGooBE be, GooBlockRenderState state,
         float ticks, Vec3 cam, CrumblingOverlay breakprogress) {
      super.extractRenderState(be, state, ticks, cam, breakprogress);
      state.showFloatingItem = false;

      if (!state.alive) {
         state.showFloatingItem = true;
         state.floatingItemIsBlock = false;
         state.floatingItemAlpha = (float) (0.5f
               * (1 - Math.cos(2 * Math.PI * (System.currentTimeMillis() / 3600.0 % 1))));
         this.itemModelResolver.updateForTopItem(
               state.floatingItem, x.item(zItems.ICON_ENERGY.get()), ItemDisplayContext.GROUND,
               be.getLevel(), null, 0);

      }

   }

   @Override
   public void submit(GooBlockRenderState arg0, PoseStack arg1, SubmitNodeCollector arg2, CameraRenderState arg3) {
      super.submit(arg0, arg1, arg2, arg3);
   }

}