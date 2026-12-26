package com.devdyna.justdynathings.common;

import com.direwolf20.justdirethings.common.capabilities.FluidHandlerItemStack;
import com.devdyna.cakesticklib.api.utils.ArrayUtils;
import com.devdyna.cakesticklib.api.utils.ModAddonUtil;
import com.devdyna.justdynathings.api.be.EnergyMachine;
import com.devdyna.justdynathings.api.be.FluidMachine;
import com.devdyna.justdynathings.api.be.RestrictedStorage;
import com.devdyna.justdynathings.config.StartupConfig;
import com.devdyna.justdynathings.init.builder.adv_energy_transmitter.AdvEnergyTransmitterBE;
import com.devdyna.justdynathings.init.types.zBlocks;
import com.devdyna.justdynathings.init.types.zHandlers;
import com.devdyna.justdynathings.init.types.zItems;
import com.direwolf20.justdirethings.common.blockentities.basebe.*;
import com.direwolf20.justdirethings.common.capabilities.EnergyStorageItemstack;
import com.direwolf20.justdirethings.common.items.TimeWand;
import com.direwolf20.justdirethings.common.items.datacomponents.JustDireDataComponents;
import com.direwolf20.justdirethings.common.items.interfaces.PoweredItem;
import com.direwolf20.justdirethings.setup.JDTRegistration;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;

//TODO rework and sort to be more clean (due it is now a completly pile of trash!)
public class Capability {

        @SubscribeEvent
        public static void register(RegisterCapabilitiesEvent event) {

                Block[] TimeFluidMachines = {
                                zBlocks.SIMPLE_TICKER.get(),
                                zBlocks.ADVANCED_TICKER.get(),
                                zBlocks.STABILIZER.get()
                };

                Block[] PortalFluidMachines = {
                                zBlocks.ADVANCED_ENERGY_TRANSMITTER.get()
                };

                Block[] RestrictedItemMachines = {
                                zBlocks.ADVANCED_FLUID_MIXER.get()
                };
                Block[] RestrictedFluidMachines = {
                                zBlocks.ADVANCED_FLUID_MIXER.get()
                };

                Block[] EnergyMachineBase = {

                                zBlocks.CELESTIGEM_ANVIL.get(),
                                // zBlocks.ECLIPSEALLOY_ANVIL.get(),

                                zBlocks.STABILIZER.get(),

                                zBlocks.SIMPLE_TICKER.get(),
                                zBlocks.ADVANCED_TICKER.get(),

                                zBlocks.T1_GOO.get(),
                                zBlocks.T2_GOO.get(),
                                zBlocks.T3_GOO.get(),
                                zBlocks.T4_GOO.get(),

                                zBlocks.BLACKHOLE.get(),
                                zBlocks.ADVANCED_FLUID_MIXER.get()
                };

                Block[] FluidMachineBase = {

                                zBlocks.BLACKHOLE.get(),

                                zBlocks.BLAZEGOLD_ANVIL.get(),
                                zBlocks.ECLIPSEALLOY_ANVIL.get(),

                                zBlocks.SIMPLE_FLUID_MIXER.get()
                };

                Block[] ItemStackMachineBase = {

                                zBlocks.FERRICORE_ANVIL.get(),
                                zBlocks.BLAZEGOLD_ANVIL.get(),
                                zBlocks.CELESTIGEM_ANVIL.get(),
                                zBlocks.ECLIPSEALLOY_ANVIL.get(),

                                zBlocks.BLACKHOLE.get(),

                                zBlocks.FERRICORE_SOLARGEN.get(),
                                zBlocks.BLAZEGOLD_SOLARGEN.get(),
                                zBlocks.CELESTIGEM_SOLARGEN.get(),
                                zBlocks.ECLIPSEALLOY_SOLARGEN.get(),

                                zBlocks.SIMPLE_FLUID_MIXER.get()

                };

                Item[] PoweredItems = {
                                zItems.ADVANCED_TIME_WAND.get(), zItems.ADVANCED_LIGHT_WAND.get()
                };

                if (ModAddonUtil.checkMod("chisel") && !StartupConfig.DISABLE_CHISEL_COMPAT.get())
                        PoweredItems = ArrayUtils.concat(PoweredItems,
                                        new Item[] { zItems.FERRICORE_CHISEL.get(),
                                                        zItems.BLAZEGOLD_CHISEL.get(),
                                                        zItems.CELESTIGEM_CHISEL.get(),
                                                        zItems.ECLIPSEALLOY_CHISEL.get() });

                // ---------------------------------------------------------------------------------------//
                // generic itemhandler
                event.registerBlock(
                                Capabilities.Item.BLOCK, (level, pos, state, be,
                                                side) -> be instanceof BaseMachineBE
                                                                ? be.getData(JDTRegistration.MACHINE_HANDLER)
                                                                : null,
                                ItemStackMachineBase);

                // generic energyhandler
                event.registerBlock(Capabilities.Energy.BLOCK, (level, pos, state, be,
                                side) -> (be instanceof PoweredMachineBE || be instanceof EnergyMachine)
                                                ? be.getData(JDTRegistration.ENERGYSTORAGE_MACHINES)
                                                : null,
                                EnergyMachineBase);

                // generic fluidhandler
                event.registerBlock(Capabilities.Fluid.BLOCK, (level, pos, state, be,
                                side) -> (be instanceof FluidMachineBE || be instanceof FluidMachine)
                                                ? be.getData(JDTRegistration.MACHINE_FLUID_HANDLER)
                                                : null,
                                FluidMachineBase);

                // ---------------------------------------------------------------------------------------//

                // energy handler generators (no recieve)
                event.registerBlock(Capabilities.Energy.BLOCK, (level, pos, state, be,
                                side) -> (be instanceof PoweredMachineBE || be instanceof EnergyMachine)
                                                ? be.getData(JDTRegistration.ENERGYSTORAGE_GENERATORS)
                                                : null,
                                zBlocks.FERRICORE_SOLARGEN.get(), zBlocks.BLAZEGOLD_SOLARGEN.get(),
                                zBlocks.CELESTIGEM_SOLARGEN.get(), zBlocks.ECLIPSEALLOY_SOLARGEN.get());

                event.registerItem(Capabilities.Energy.ITEM,
                                (s, a) -> {

                                        if (s.getItem() instanceof PoweredItem poweredItem)

                                                return new EnergyStorageItemstack(
                                                                a != null ? a : ItemAccess.forStack(s),
                                                                poweredItem.getMaxEnergy());
                                        else
                                                return null;

                                }, PoweredItems);

                event.registerItem(Capabilities.Fluid.ITEM, (s, a) -> {

                        if (s.getItem() instanceof TimeWand wand) {
                                return new FluidHandlerItemStack(a != null ? a : ItemAccess.forStack(s),
                                                JustDireDataComponents.FLUID_CONTAINER.get(),
                                                wand.getMaxMB()) {

                                        @Override
                                        public boolean isFluidValid(FluidResource r) {
                                                return r.is(JDTRegistration.TIME_FLUID_TYPE.get());
                                        }
                                };
                        }

                        return null;
                },
                                zItems.ADVANCED_TIME_WAND.get());

                event.registerBlock(Capabilities.Fluid.BLOCK,
                                (level, pos, state, be,
                                                side) -> (be instanceof FluidMachineBE || be instanceof FluidMachine)
                                                                ? be.getData(JDTRegistration.PARADOX_FLUID_HANDLER)
                                                                : null,
                                TimeFluidMachines);

                event.registerBlock(Capabilities.Fluid.BLOCK,
                                (level, pos, state, be,
                                                side) -> (be instanceof FluidMachineBE || be instanceof FluidMachine)
                                                                ? be.getData(zHandlers.PORTAL_FLUID_HANDLER)
                                                                : null,
                                PortalFluidMachines);

                event.registerBlock(Capabilities.Fluid.BLOCK,
                                (level, pos, state, be,
                                                side) -> (be instanceof RestrictedStorage.Fluid h)
                                                                ? h.getFluidStorage()
                                                                : null,
                                RestrictedFluidMachines);

                event.registerBlock(Capabilities.Item.BLOCK,
                                (level, pos, state, be,
                                                side) -> (be instanceof RestrictedStorage.Item h)
                                                                ? h.getItemStorage()
                                                                : null,
                                RestrictedItemMachines);

                event.registerBlock(Capabilities.Energy.BLOCK,
                                (level, pos, state, be, side) -> {

                                        return (be instanceof AdvEnergyTransmitterBE && side != null
                                                        && side.equals(state.getValue(BlockStateProperties.FACING)))
                                                                        ? be.getData(JDTRegistration.ENERGYSTORAGE_TRANSMITTERS)
                                                                        : null;

                                },
                                zBlocks.ADVANCED_ENERGY_TRANSMITTER.get());

        }
}
