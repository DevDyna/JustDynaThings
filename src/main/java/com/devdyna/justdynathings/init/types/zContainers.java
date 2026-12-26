package com.devdyna.justdynathings.init.types;

import com.devdyna.justdynathings.Constants;
import com.devdyna.justdynathings.JustDynaThings;
import com.devdyna.justdynathings.init.builder.adv_energy_transmitter.AdvEnergyTransmitterGUI;
import com.devdyna.justdynathings.init.builder.black_hole.BlackHoleGUI;
import com.devdyna.justdynathings.init.builder.ferricore_clock.FerricoreClockGUI;
import com.devdyna.justdynathings.init.builder.fluid_mixer.advanced.AdvancedFluidMixerGUI;
import com.devdyna.justdynathings.init.builder.fluid_mixer.simple.SimpleFluidMixerGUI;
import com.devdyna.justdynathings.init.builder.repair_anvils.blazegold.BlazeGoldAnvilGUI;
import com.devdyna.justdynathings.init.builder.repair_anvils.celestigem.CelestiGemAnvilGUI;
import com.devdyna.justdynathings.init.builder.repair_anvils.eclipsealloy.EclipseAlloyAnvilGUI;
import com.devdyna.justdynathings.init.builder.repair_anvils.ferricore.FerricoreAnvilGUI;
import com.devdyna.justdynathings.init.builder.solar_panels.blazegold.BlazegoldSolarPanelGUI;
import com.devdyna.justdynathings.init.builder.solar_panels.celestigem.CelestigemSolarPanelGUI;
import com.devdyna.justdynathings.init.builder.solar_panels.eclipsealloy.EclipseAlloySolarPanelGUI;
import com.devdyna.justdynathings.init.builder.solar_panels.ferricore.FerricoreSolarPanelGUI;
import com.devdyna.justdynathings.init.builder.ticker.advanced.AdvancedTickerGUI;
import com.devdyna.justdynathings.init.builder.ticker.simple.SimpleTickerGUI;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class zContainers {
        public static void register(IEventBus bus) {
                zCTNR.register(bus);
        }

        public static final DeferredRegister<MenuType<?>> zCTNR = DeferredRegister.create(Registries.MENU,
                        JustDynaThings.MODULE_ID);

        // public static final DeferredHolder<MenuType<?>, MenuType<ReforgerGUI>>
        // REFORGER = zCTNR
        // .register(Constants.Blocks.Reforger,
        // () -> IMenuTypeExtension.create(ReforgerGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<SimpleTickerGUI>> SIMPLE_TICKER = zCTNR
                        .register(Constants.Blocks.Ticker.Simple,
                                        () -> IMenuTypeExtension.create(SimpleTickerGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<AdvancedTickerGUI>> ADVANCED_TICKER = zCTNR
                        .register(Constants.Blocks.Ticker.Advanced,
                                        () -> IMenuTypeExtension.create(AdvancedTickerGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<FerricoreClockGUI>> FERRICORE_CLOCK = zCTNR
                        .register(Constants.Blocks.FerricoreClock,
                                        () -> IMenuTypeExtension.create(FerricoreClockGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<AdvEnergyTransmitterGUI>> ADVANCED_ENERGY_TRANSMITTER = zCTNR
                        .register(Constants.Blocks.AdvancedEnergyTransmitter,
                                        () -> IMenuTypeExtension.create(AdvEnergyTransmitterGUI::new));

        // public static final DeferredHolder<MenuType<?>, MenuType<ThermoGUI>>
        // THERMOGEN = zCTNR
        // .register(Constants.Blocks.ThermoGen,
        // () -> IMenuTypeExtension.create(ThermoGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<BlackHoleGUI>> BLACKHOLE = zCTNR
                        .register(Constants.Blocks.BlackHole,
                                        () -> IMenuTypeExtension.create(BlackHoleGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<FerricoreAnvilGUI>> FERRICORE_ANVIL = zCTNR
                        .register(Constants.Anvils.t1,
                                        () -> IMenuTypeExtension.create(FerricoreAnvilGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<BlazeGoldAnvilGUI>> BLAZEGOLD_ANVIL = zCTNR
                        .register(Constants.Anvils.t2,
                                        () -> IMenuTypeExtension.create(BlazeGoldAnvilGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<CelestiGemAnvilGUI>> CELESTIGEM_ANVIL = zCTNR
                        .register(Constants.Anvils.t3,
                                        () -> IMenuTypeExtension.create(CelestiGemAnvilGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<EclipseAlloyAnvilGUI>> ECLIPSEALLOY_ANVIL = zCTNR
                        .register(Constants.Anvils.t4,
                                        () -> IMenuTypeExtension.create(EclipseAlloyAnvilGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<FerricoreSolarPanelGUI>> FERRICORE_SOLAR_PANEL = zCTNR
                        .register(Constants.SolarPanel.t1,
                                        () -> IMenuTypeExtension.create(FerricoreSolarPanelGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<BlazegoldSolarPanelGUI>> BLAZEGOLD_SOLAR_PANEL = zCTNR
                        .register(Constants.SolarPanel.t2,
                                        () -> IMenuTypeExtension.create(BlazegoldSolarPanelGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<CelestigemSolarPanelGUI>> CELESTIGEM_SOLAR_PANEL = zCTNR
                        .register(Constants.SolarPanel.t3,
                                        () -> IMenuTypeExtension.create(CelestigemSolarPanelGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<EclipseAlloySolarPanelGUI>> ECLIPSEALLOY_SOLAR_PANEL = zCTNR
                        .register(Constants.SolarPanel.t4,
                                        () -> IMenuTypeExtension.create(EclipseAlloySolarPanelGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<SimpleFluidMixerGUI>> SIMPLE_FLUID_MIXER = zCTNR
                        .register(Constants.Blocks.FluidMixer.Simple,
                                        () -> IMenuTypeExtension.create(SimpleFluidMixerGUI::new));

        public static final DeferredHolder<MenuType<?>, MenuType<AdvancedFluidMixerGUI>> ADVANCED_FLUID_MIXER = zCTNR
                        .register(Constants.Blocks.FluidMixer.Advanced,
                                        () -> IMenuTypeExtension.create(AdvancedFluidMixerGUI::new));

}