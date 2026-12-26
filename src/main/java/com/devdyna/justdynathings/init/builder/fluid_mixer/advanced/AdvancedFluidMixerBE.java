package com.devdyna.justdynathings.init.builder.fluid_mixer.advanced;

import java.util.List;

import com.devdyna.justdynathings.api.MultiFluidContainerData;
import com.devdyna.justdynathings.api.be.*;
import com.devdyna.justdynathings.api.handlers.MultiFluidTank;
import com.devdyna.justdynathings.api.handlers.RestrictedItemStorage;
import com.devdyna.justdynathings.init.builder.fluid_mixer.simple.SimpleFluidMixerBE;
import com.devdyna.justdynathings.init.types.*;
import com.direwolf20.justdirethings.common.blockentities.basebe.PoweredMachineContainerData;
import com.direwolf20.justdirethings.common.capabilities.MachineEnergyStorage;
import com.direwolf20.justdirethings.datagen.recipes.FluidDropRecipe;
import com.direwolf20.justdirethings.setup.JDTRegistration;

import net.minecraft.core.BlockPos;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

public class AdvancedFluidMixerBE extends SimpleFluidMixerBE
        implements RestrictedStorage.Item, RestrictedStorage.Fluid, RestrictedStorage, ExtraFluidTanks, EnergyMachine {

    public final PoweredMachineContainerData poweredMachineData = new PoweredMachineContainerData(this);
    public final MultiFluidContainerData multiFluidData = new MultiFluidContainerData(this);

    public static final int INPUT_TANK = 0;
    public static final int OUTPUT_TANK = 1;

    public AdvancedFluidMixerBE(BlockEntityType<?> type, BlockPos pos, BlockState b) {
        super(type, pos, b);
    }

    public AdvancedFluidMixerBE(BlockPos pos, BlockState b) {
        this(zBlockEntities.ADVANCED_FLUID_MIXER.get(), pos, b);
    }

    public boolean canCraft() {
        return getFluidStorage().getAmountAsInt(INPUT_TANK) >= FLUID_COST_AMOUNT
                && getItemCatalyst() != null
                && !getItemCatalyst().isEmpty()
                && canExtractFE();
    }

    public boolean processRecipe(FluidDropRecipe recipe, LiquidBlock liquid) {
        if (matches(recipe, getFluidStorage().getResource(INPUT_TANK))) {

            var output = getFluidStorage().getResource(OUTPUT_TANK);
            var input = getFluidStorage().getResource(INPUT_TANK);

            if (output.isEmpty()
                    || (output.getFluid().isSame(liquid.fluid)
                            && getFluidStorage().getAmountAsInt(OUTPUT_TANK) + FLUID_COST_AMOUNT <= getMaxMB())) {

                getFluidStorage().set(INPUT_TANK, input,
                        getFluidStorage().getAmountAsInt(INPUT_TANK) - FLUID_COST_AMOUNT);
                getFluidStorage().set(OUTPUT_TANK, FluidResource.of(liquid.fluid),
                        getFluidStorage().getAmountAsInt(OUTPUT_TANK) + FLUID_COST_AMOUNT);

                getMachineHandler().set(0, getItemCatalyst(),
                        getMachineHandler().getAmountAsInt(0) - 1);

                extractFEWhenPossible();

                return true;
            }

        }
        return false;
    }

    @Override
    public int getTanks() {
        return 2;
    }

    @Override
    public List<Integer> getFluidInputs() {
        return List.of(0);
    }

    @Override
    public List<Integer> getFluidOutputs() {
        return List.of(1);
    }

    @Override
    public List<Integer> getItemInputs() {
        return List.of(0);
    }

    @Override
    public List<Integer> getItemOutputs() {
        return List.of();
    }

    @Override
    public RestrictedItemStorage getItemStorage() {
        return getData(zHandlers.RESTRICTED_ITEM_HANDLER);
    }

    @Override
    public MultiFluidTank getFluidStorage() {
        return getData(zHandlers.RESTRICTED_FLUID_HANDLER);
    }

    @Override
    public ItemStacksResourceHandler getMachineHandler() {
        return getData(zHandlers.RESTRICTED_ITEM_HANDLER);
    }

    @Override
    public MultiFluidContainerData getFluidTanks() {
        return multiFluidData;
    }

    @Override
    public MachineEnergyStorage getEnergyStorage() {
        return getData(JDTRegistration.ENERGYSTORAGE_MACHINES);
    }

    @Override
    public int getStandardEnergyCost() {
        return 250;// TODO config
    }

    @Override
    public int getMaxEnergy() {
        return 10_000;// TODO config
    }

    @Override
    public ContainerData getContainerData() {
        return poweredMachineData;
    }

    @Override
    public ContainerData getFluidContainerData() {
        return multiFluidData;
    }

    @Override
    public int getMaxMB() {
        return 10_000; //TODO config
    }

}
