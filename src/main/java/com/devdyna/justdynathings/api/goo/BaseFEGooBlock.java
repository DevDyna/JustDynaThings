package com.devdyna.justdynathings.api.goo;

import static com.devdyna.justdynathings.JustDynaThings.MODULE_ID;

import com.devdyna.justdynathings.Constants;
import com.direwolf20.justdirethings.common.blocks.gooblocks.GooBlock_Base;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.SoundType;

public abstract class BaseFEGooBlock extends GooBlock_Base implements TippedGooBlock {

    public BaseFEGooBlock(Properties p) {
        super(p.sound(SoundType.FUNGUS).strength(2.0f).noOcclusion());
    }

    protected boolean validRevivalItem(ItemStack itemStack) {
        return false;
    }

    @Override
    public Component extra() {
        return Component.translatable(MODULE_ID + "." + Constants.GooType + ".energy");
    }

}