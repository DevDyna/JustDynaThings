package com.devdyna.justdynathings.init.builder.fluid_mixer.simple;

import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.justdynathings.api.be.FluidMachine;
import com.devdyna.justdynathings.init.types.zBlockEntities;
import com.direwolf20.justdirethings.common.blockentities.basebe.BaseMachineBE;
import com.direwolf20.justdirethings.common.blockentities.basebe.FluidContainerData;
import com.direwolf20.justdirethings.common.blockentities.basebe.RedstoneControlledBE;
import com.direwolf20.justdirethings.common.capabilities.JustDireFluidTank;
import com.direwolf20.justdirethings.datagen.recipes.FluidDropRecipe;
import com.direwolf20.justdirethings.setup.JDTRegistration;
import com.direwolf20.justdirethings.util.interfacehelpers.RedstoneControlData;

import net.minecraft.core.BlockPos;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.item.ItemResource;

public class SimpleFluidMixerBE extends BaseMachineBE implements RedstoneControlledBE, FluidMachine {

    public final FluidContainerData fluidContainerData = new FluidContainerData(this);
    public final RedstoneControlData redstoneControlData = new RedstoneControlData();

    public static final int FLUID_COST_AMOUNT = 1_000;

    public SimpleFluidMixerBE(BlockEntityType<?> type, BlockPos pos, BlockState b) {
        super(type, pos, b);
        MACHINE_SLOTS = 1;
    }

    public SimpleFluidMixerBE(BlockPos pos, BlockState b) {
        this(zBlockEntities.SIMPLE_FLUID_MIXER.get(), pos, b);
    }

    @Override
    public void tickServer() {
        super.tickServer();

        if (!isActiveRedstone())
            return;

        if (canCraft())
            executeRecipe();

    }

    public ItemResource getItemCatalyst() {
        return getMachineHandler().getResource(0);
    }

    public boolean canCraft() {
        return getFluidTank().getAmountAsInt(0) >= FLUID_COST_AMOUNT
                && getItemCatalyst() != null
                && !getItemCatalyst().isEmpty();
    }

    public void executeRecipe() {
        for (RecipeHolder<FluidDropRecipe> r : level.getServer().getRecipeManager().recipeMap()
                .byType(JDTRegistration.FLUID_DROP_RECIPE_TYPE.get()))
            if (r.value().getInput().getBlock() instanceof LiquidBlock && r.value().getOutput().getBlock() instanceof LiquidBlock l)
                if (processRecipe(r.value(), l))
                    break;
    }

    public boolean processRecipe(FluidDropRecipe recipe, LiquidBlock liquid) {
        if (matches(recipe, getFluidTank().getResource(0))) {
            setFluidStack(liquid.fluid, FLUID_COST_AMOUNT);
            getMachineHandler().set(0, getItemCatalyst(),
                    getMachineHandler().getAmountAsInt(0) - 1);
            return true;
        }
        return false;
    }

    public boolean matches(FluidDropRecipe r, FluidResource f) {
        return r.matches(f.getFluid().defaultFluidState().createLegacyBlock(),
                x.item(getItemCatalyst().getItem()));
    }

    @Override
    public ContainerData getFluidContainerData() {
        return fluidContainerData;
    }

    @Override
    public RedstoneControlData getRedstoneControlData() {
        return redstoneControlData;
    }

    @Override
    public BlockEntity getBlockEntity() {
        return this;
    }

    @Override
    public JustDireFluidTank getFluidTank() {
        return getData(JDTRegistration.MACHINE_FLUID_HANDLER);
    }

    @Override
    public int getMaxMB() {
        return 1000;
    }

    @Override
    public int getStandardFluidCost() {
        return 0;
    }

}
