package com.devdyna.justdynathings.init.builder.fluid_mixer.advanced;

import com.devdyna.justdynathings.api.gui.BaseMultiFluidTankContainer;
import com.devdyna.justdynathings.init.types.zBlocks;
import com.devdyna.justdynathings.init.types.zContainers;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;

public class AdvancedFluidMixerGUI extends BaseMultiFluidTankContainer {

    public AdvancedFluidMixerGUI(int windowId, Inventory playerInventory, FriendlyByteBuf extraData) {
        this(windowId, playerInventory, extraData.readBlockPos());
    }

    public AdvancedFluidMixerGUI(int windowId, Inventory playerInventory, BlockPos blockPos) {
        super(zContainers.ADVANCED_FLUID_MIXER.get(), windowId, playerInventory, blockPos);

        addPlayerSlots(player.getInventory());

        this.MACHINE_SLOTS = baseMachineBE.MACHINE_SLOTS;

        if (this.MACHINE_SLOTS > 0) {
            this.addMachineSlots();
        }

    }

    @Override
    public void addMachineSlots() {
        machineHandler = baseMachineBE.getMachineHandler();

        addSlot(new ResourceHandlerSlot(machineHandler, machineHandler::set, 0, 80, 13) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return true;
            }

            @Override
            public boolean mayPickup(Player player) {
                return true;
            }
        });

    }

    @Override
    public boolean stillValid(Player playerIn) {
        return stillValid(ContainerLevelAccess.create(player.level(), pos), player, zBlocks.ADVANCED_FLUID_MIXER.get());
    }

    @Override
    public ItemStack quickMoveStack(Player playerIn, int index) {
        return super.quickMoveStack(playerIn, index);
    }

    @Override
    public void removed(Player playerIn) {
        super.removed(playerIn);
    }

}