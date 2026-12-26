package com.devdyna.justdynathings.api.handlers;

import java.util.ArrayList;
import java.util.List;

import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

public class MultiFluidTank extends FluidStacksResourceHandler {

    private List<Integer> inputs = new ArrayList<>();
    private List<Integer> outputs = new ArrayList<>();

    public MultiFluidTank(int size, int capacity, List<Integer> inputs, List<Integer> outputs) {
        super(size, capacity);
        this.inputs = inputs;
        this.outputs = outputs;
    }

    @Override
    public boolean isValid(int i, FluidResource r) {
        return inputs.contains(i) && super.isValid(i, r);
    }

    @Override
    public int extract(FluidResource r, int a, TransactionContext t) {
        if (r.isEmpty() || a <= 0)
            return 0;

        int extracted = 0;

        for (var i : outputs) {
            extracted += super.extract(i, r, a - extracted, t);

            if (extracted >= a)
                break;
        }

        if (extracted <= 0)
            for (var i : inputs) {
                extracted += super.extract(i, r, a - extracted, t);

                if (extracted >= a)
                    break;
            }

        return extracted;
    }

    @Override
    public int insert(FluidResource r, int a, TransactionContext t) {

        if (r.isEmpty() || a <= 0)
            return 0;

        int inserted = 0;

        for (var i : inputs) {
            inserted += super.insert(i, r, a - inserted, t);

            if (inserted >= a)
                break;
        }

        return inserted;
    }

    @Override
    public int extract(int i, FluidResource r, int a, TransactionContext t) {
        if (outputs.contains(i))
            return super.extract(i, r, a, t);
        return 0;
    }

    @Override
    public int insert(int i, FluidResource r, int a, TransactionContext t) {
        if (inputs.contains(i))
            return super.insert(i, r, a, t);
        return 0;
    }

}
