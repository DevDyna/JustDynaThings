package com.devdyna.justdynathings.init.builder.fluid_mixer.simple;

import com.devdyna.justdynathings.api.fluid_mixer.BaseFluidMixerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class SimpleFluidMixerScreen extends BaseFluidMixerScreen<SimpleFluidMixerGUI> {

    public SimpleFluidMixerScreen(SimpleFluidMixerGUI container, Inventory inv, Component name) {
        super(container, inv, name);
    }

    @Override
    public void init() {
        super.init();
    }

}