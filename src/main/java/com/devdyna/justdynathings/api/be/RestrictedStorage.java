package com.devdyna.justdynathings.api.be;


import java.util.List;

import com.devdyna.justdynathings.api.handlers.MultiFluidTank;
import com.devdyna.justdynathings.api.handlers.RestrictedItemStorage;

public interface RestrictedStorage {

    public static interface Item {
        abstract RestrictedItemStorage getItemStorage();

        abstract List<Integer> getItemInputs();
        abstract List<Integer> getItemOutputs();
    }

    public static interface Fluid {

        abstract MultiFluidTank getFluidStorage();

        abstract int getTanks();

        abstract List<Integer> getFluidInputs();
        abstract List<Integer> getFluidOutputs();
    }

}
