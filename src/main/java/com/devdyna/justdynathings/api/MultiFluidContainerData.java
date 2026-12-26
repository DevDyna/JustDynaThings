package com.devdyna.justdynathings.api;

import com.devdyna.cakesticklib.api.utils.FluidUtils;
import com.devdyna.justdynathings.api.be.RestrictedStorage;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.material.*;

public class MultiFluidContainerData implements ContainerData {

    private final RestrictedStorage.Fluid be;

    private final int[] ids;
    private final int[] amounts;

    public MultiFluidContainerData(RestrictedStorage.Fluid be) {
        this.be = be;

        int size = be.getFluidStorage().size();

        this.ids = new int[size];
        this.amounts = new int[size];
    }

    @Override
    public int get(int index) {

        if (index < 0 || index >= getCount())
            throw new IllegalArgumentException("Invalid index: " + index);

        var tanks = be.getFluidStorage();

        return switch (index % 3) {
            case 0 -> FluidUtils.getFluidToID(
                    tanks.getResource(index / 3).getFluid());

            case 1 -> tanks.getAmountAsInt(index / 3) & 0xFFFF;

            case 2 -> tanks.getAmountAsInt(index / 3) >>> 16;

            default -> throw new IllegalArgumentException("Invalid index: " + index);
        };
    }

    @Override
    public void set(int index, int value) {

        if (index < 0 || index >= getCount())
            throw new IllegalArgumentException("Invalid index: " + index);

        switch (index % 3) {
            case 0 -> ids[index / 3] = value;

            case 1 -> amounts[index / 3] = (amounts[index / 3] & 0xFFFF0000)
                    | (value & 0xFFFF);

            case 2 -> amounts[index / 3] = (amounts[index / 3] & 0xFFFF)
                    | ((value & 0xFFFF) << 16);
        }
    }

    public Fluid getFluid(int tank) {
        var fluid = FluidUtils.getFluidFromID(ids[tank]);
        return fluid == null ? Fluids.EMPTY : fluid;
    }

    public int getAmount(int tank) {
        return amounts[tank];
    }

    @Override
    public int getCount() {
        return ids.length * 3;
    }
}
