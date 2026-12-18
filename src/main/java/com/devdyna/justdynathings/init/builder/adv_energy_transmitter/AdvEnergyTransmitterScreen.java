package com.devdyna.justdynathings.init.builder.adv_energy_transmitter;

import com.direwolf20.justdirethings.client.screens.basescreens.BaseMachineScreen;
import com.direwolf20.justdirethings.client.screens.standardbuttons.ToggleButtonFactory;
import com.direwolf20.justdirethings.client.screens.widgets.GrayscaleButton;
import com.direwolf20.justdirethings.common.network.data.EnergyTransmitterSettingPayload;

import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

public class AdvEnergyTransmitterScreen extends BaseMachineScreen<AdvEnergyTransmitterGUI> {
    public boolean showParticles;

    public AdvEnergyTransmitterScreen(AdvEnergyTransmitterGUI arg0, Inventory arg1, Component arg2) {
        super(arg0, arg1, arg2);

        if (container.baseMachineBE instanceof AdvEnergyTransmitterBE be)
            this.showParticles = be.showParticles;

    }

    public void init() {
        super.init();
        this.addRenderableWidget(ToggleButtonFactory.SHOWPARTICLESBUTTON(this.leftPos + 116, this.topSectionTop + 62,
                this.showParticles, (b) -> {
                    this.showParticles = !this.showParticles;
                    ((GrayscaleButton) b).toggleActive();
                    this.saveSettings();
                }));
    }

    public void addRedstoneButtons() {
        super.addRedstoneButtons();
    }

    public void setTopSection() {
        this.extraWidth = 60;
        this.extraHeight = 0;
    }

    public void addTickSpeedButton() {
    }

    public void saveSettings() {
        super.saveSettings();
        ClientPacketDistributor.sendToServer(new EnergyTransmitterSettingPayload(this.showParticles),
                new CustomPacketPayload[0]);
    }

    @Override
    public int getFluidBarOffset() {
        return 185 + 5 + 23;
    }

}
