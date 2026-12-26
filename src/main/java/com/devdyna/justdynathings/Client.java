package com.devdyna.justdynathings;

import static com.devdyna.justdynathings.JustDynaThings.MODULE_ID;

import java.awt.Color;

import com.devdyna.cakesticklib.api.utils.ModAddonUtil;
import com.devdyna.cakesticklib.api.utils.TimeUtil;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.justdynathings.api.FluidRenderUtils;
import com.devdyna.justdynathings.api.fluid.InstabilityFluidSprite;
import com.devdyna.justdynathings.api.goo.EnergyGooRender;
import com.devdyna.justdynathings.api.solar_panels.SolarPanelScreen;
import com.devdyna.justdynathings.init.builder.adv_energy_transmitter.AdvEnergyTransmitterRenderer;
import com.devdyna.justdynathings.init.builder.adv_energy_transmitter.AdvEnergyTransmitterScreen;
import com.devdyna.justdynathings.init.builder.black_hole.BlackHoleScreen;
import com.devdyna.justdynathings.init.builder.ferricore_clock.FerricoreClockScreen;
import com.devdyna.justdynathings.init.builder.fluid_mixer.advanced.AdvancedFluidMixerScreen;
import com.devdyna.justdynathings.init.builder.fluid_mixer.simple.SimpleFluidMixerScreen;
import com.devdyna.justdynathings.init.builder.goo.creative.CreativeGooRender;
import com.devdyna.justdynathings.init.builder.repair_anvils.blazegold.BlazeGoldAnvilScreen;
import com.devdyna.justdynathings.init.builder.repair_anvils.celestigem.CelestiGemAnvilScreen;
import com.devdyna.justdynathings.init.builder.repair_anvils.eclipsealloy.EclipseAlloyAnvilScreen;
import com.devdyna.justdynathings.init.builder.repair_anvils.ferricore.FerricoreAnvilScreen;
import com.devdyna.justdynathings.init.builder.solar_panels.blazegold.BlazegoldSolarPanelGUI;
import com.devdyna.justdynathings.init.builder.solar_panels.celestigem.CelestigemSolarPanelGUI;
import com.devdyna.justdynathings.init.builder.solar_panels.eclipsealloy.EclipseAlloySolarPanelGUI;
import com.devdyna.justdynathings.init.builder.solar_panels.ferricore.FerricoreSolarPanelGUI;
import com.devdyna.justdynathings.init.builder.ticker.advanced.AdvancedTickerScreen;
import com.devdyna.justdynathings.init.builder.ticker.simple.SimpleTickerScreen;
import com.devdyna.justdynathings.init.types.zBlockEntities;
import com.devdyna.justdynathings.init.types.zContainers;
import com.devdyna.justdynathings.init.types.zFluids;
import com.devdyna.justdynathings.init.types.zItems;
import com.direwolf20.justdirethings.client.itemcustomrenders.FluidbarDecorator;

import io.github.chiselteam.chisel.client.render.item.ChiselItemDecorator;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeMap;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.event.RegisterItemDecorationsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterSpriteSourcesEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = JustDynaThings.MODULE_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = JustDynaThings.MODULE_ID, value = Dist.CLIENT)
public class Client {

    public Client(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(zContainers.SIMPLE_TICKER.get(), SimpleTickerScreen::new);
        event.register(zContainers.ADVANCED_TICKER.get(), AdvancedTickerScreen::new);

        event.register(zContainers.FERRICORE_CLOCK.get(), FerricoreClockScreen::new);
        event.register(zContainers.BLACKHOLE.get(), BlackHoleScreen::new);

        event.register(zContainers.FERRICORE_ANVIL.get(), FerricoreAnvilScreen::new);
        event.register(zContainers.BLAZEGOLD_ANVIL.get(), BlazeGoldAnvilScreen::new);
        event.register(zContainers.CELESTIGEM_ANVIL.get(), CelestiGemAnvilScreen::new);
        event.register(zContainers.ECLIPSEALLOY_ANVIL.get(), EclipseAlloyAnvilScreen::new);

        event.register(zContainers.FERRICORE_SOLAR_PANEL.get(), SolarPanelScreen<FerricoreSolarPanelGUI>::new);
        event.register(zContainers.BLAZEGOLD_SOLAR_PANEL.get(), SolarPanelScreen<BlazegoldSolarPanelGUI>::new);
        event.register(zContainers.CELESTIGEM_SOLAR_PANEL.get(), SolarPanelScreen<CelestigemSolarPanelGUI>::new);
        event.register(zContainers.ECLIPSEALLOY_SOLAR_PANEL.get(), SolarPanelScreen<EclipseAlloySolarPanelGUI>::new);

        event.register(zContainers.SIMPLE_FLUID_MIXER.get(), SimpleFluidMixerScreen::new);
        event.register(zContainers.ADVANCED_FLUID_MIXER.get(), AdvancedFluidMixerScreen::new);

        event.register(zContainers.ADVANCED_ENERGY_TRANSMITTER.get(), AdvEnergyTransmitterScreen::new);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(zBlockEntities.CREATIVE_GOO.get(), CreativeGooRender::new);

        event.registerBlockEntityRenderer(zBlockEntities.T1_GOO.get(), EnergyGooRender::new);
        event.registerBlockEntityRenderer(zBlockEntities.T2_GOO.get(), EnergyGooRender::new);
        event.registerBlockEntityRenderer(zBlockEntities.T3_GOO.get(), EnergyGooRender::new);
        event.registerBlockEntityRenderer(zBlockEntities.T4_GOO.get(), EnergyGooRender::new);

        event.registerBlockEntityRenderer(zBlockEntities.ADVANCED_ENERGY_TRANSMITTER.get(),
                AdvEnergyTransmitterRenderer::new);

    }

    @SubscribeEvent
    public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {

        event.registerFluidType(new IClientFluidTypeExtensions() {
            @Override
            public Identifier getRenderOverlayTexture(Minecraft mc) {
                return x.parse("textures/misc/underwater.png");
            }
        }, zFluids.INSTABILITY_FLUID.getType());

    }

    @SubscribeEvent
    public static void renderDecorators(RegisterItemDecorationsEvent event) {
        event.register(zItems.ADVANCED_TIME_WAND.get(), new FluidbarDecorator());

        if (ModAddonUtil.checkMod("chisel")) {
            event.register(zItems.FERRICORE_CHISEL.get(), new ChiselItemDecorator());
            event.register(zItems.BLAZEGOLD_CHISEL.get(), new ChiselItemDecorator());
            event.register(zItems.CELESTIGEM_CHISEL.get(), new ChiselItemDecorator());
            event.register(zItems.ECLIPSEALLOY_CHISEL.get(), new ChiselItemDecorator());
        }

    }

    @SubscribeEvent
    public static void onRegisterFluidModels(RegisterFluidModelsEvent event) {

        event.register(
                FluidRenderUtils.tintedFluid(
                        FluidRenderUtils.pulse((int) (TimeUtil.ONE_SECOND * 5),
                                Color.RED.getRGB(),
                                Color.YELLOW.getRGB()),
                        FluidRenderUtils.STILL_CUSTOM.apply("instability"),
                        FluidRenderUtils.FLOW_CUSTOM.apply("instability")),
                zFluids.INSTABILITY_FLUID.getSource(), zFluids.INSTABILITY_FLUID.getFlowing());

    }

    @SubscribeEvent
    static void onRegisterSpriteSources(RegisterSpriteSourcesEvent event) {
        event.register(x.rl(MODULE_ID, "instability_fluid"), InstabilityFluidSprite.CODEC);
    }

    // Recipe collector client-side

    private static RecipeMap recipeCollector = RecipeMap.EMPTY;

    @SubscribeEvent
    public static void onRecipesSynced(RecipesReceivedEvent event) {
        if (ModList.get().isLoaded("jei"))
            recipeCollector = event.getRecipeMap();
    }

    @SubscribeEvent
    public static void onClientLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        recipeCollector = RecipeMap.EMPTY;
    }

    public static RecipeMap getRecipeCollector() {
        return recipeCollector;
    }

}
