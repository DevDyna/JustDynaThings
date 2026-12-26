package com.devdyna.justdynathings.init.builder.fluid_mixer.advanced;

import javax.annotation.Nullable;

import com.devdyna.justdynathings.api.Actions;
import com.devdyna.justdynathings.init.builder.fluid_mixer.simple.SimpleFluidMixerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class AdvancedFluidMixerBlock extends SimpleFluidMixerBlock {

    public AdvancedFluidMixerBlock(Properties p) {
        super(p);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos p, BlockState s) {
        return new AdvancedFluidMixerBE(p, s); 
    }

    @Override
    public void openMenu(Player p, BlockPos b) {
        Actions.openMenu(p, (w, i, e) -> new AdvancedFluidMixerGUI(w, i, b), b);
    }

    @Override
    public boolean isValidBE(BlockEntity b) {
        return b instanceof AdvancedFluidMixerBE;
    }

}
