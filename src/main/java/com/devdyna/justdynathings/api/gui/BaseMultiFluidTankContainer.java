package com.devdyna.justdynathings.api.gui;

import javax.annotation.Nullable;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.justdynathings.api.MultiFluidContainerData;
import com.direwolf20.justdirethings.common.containers.basecontainers.BaseMachineContainer;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;

public abstract class BaseMultiFluidTankContainer extends BaseMachineContainer {

    public BaseMultiFluidTankContainer(@Nullable MenuType<?> menuType, int windowId, Inventory playerInventory,
            BlockPos blockPos) {
        super(menuType, windowId, playerInventory, blockPos);

    }

    public int getFluidAmount(int f) {
        return this.fluidData != null && this.fluidData instanceof MultiFluidContainerData m
                ? m.getAmount(f)
                : 0;
    }

    public Fluid getFluidType(int f) {
        return this.fluidData != null && this.fluidData instanceof MultiFluidContainerData m
                ? m.getFluid(f)
                : Fluids.EMPTY;
    }

    public FluidStack getFluidStack(int f) {
        return x.fluid(getFluidType(f), getFluidAmount(f));
    }

    public int getFluidAmount() {
        return getFluidAmount(0);
    }

    public Fluid getFluidType() {
        return getFluidType(0);
    }

    public FluidStack getFluidStack() {
        return getFluidStack(0);
    }

}
