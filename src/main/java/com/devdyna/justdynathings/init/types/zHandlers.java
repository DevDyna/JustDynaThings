package com.devdyna.justdynathings.init.types;

import java.util.function.Supplier;

import com.devdyna.cakesticklib.CakeStickLib;
import com.devdyna.justdynathings.api.be.RestrictedStorage;
import com.devdyna.justdynathings.api.handlers.MultiFluidTank;
import com.devdyna.justdynathings.api.handlers.RestrictedItemStorage;
import com.direwolf20.justdirethings.common.blockentities.basebe.*;
import com.direwolf20.justdirethings.common.capabilities.JustDireFluidTank;
import com.direwolf20.justdirethings.common.fluids.portalfluid.PortalFluid;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries.Keys;

public class zHandlers {

        public static void register(IEventBus bus) {
                zHandler.register(bus);
        }

        public static final DeferredRegister<AttachmentType<?>> zHandler = DeferredRegister.create(
                        Keys.ATTACHMENT_TYPES,
                        CakeStickLib.MODULE_ID);

        public static final Supplier<AttachmentType<JustDireFluidTank>> PORTAL_FLUID_HANDLER = zHandler.register(
                        "portal_handler",
                        () -> AttachmentType.serializable(h -> (h instanceof FluidMachineBE be)
                                        ? new JustDireFluidTank(be.getMaxMB(), f -> f.getFluid() instanceof PortalFluid)
                                        : new JustDireFluidTank(0)).build());

        public static final Supplier<AttachmentType<RestrictedItemStorage>> RESTRICTED_ITEM_HANDLER = zHandler
                        .register(
                                        "restricted_item_handler", () -> AttachmentType.serializable(h -> {
                                                if (h instanceof RestrictedStorage.Item be
                                                                && h instanceof BaseMachineBE i)
                                                        return new RestrictedItemStorage(i.MACHINE_SLOTS,
                                                                        be.getItemInputs(), be.getItemOutputs());
                                                return null;
                                        }).build());

        public static final Supplier<AttachmentType<MultiFluidTank>> RESTRICTED_FLUID_HANDLER = zHandler
                        .register(
                                        "restricted_fluid_handler",
                                        () -> AttachmentType.serializable(h -> {
                                                if (h instanceof RestrictedStorage.Fluid be
                                                                && h instanceof FluidMachineBE f)
                                                        return new MultiFluidTank(be.getTanks(), f.getMaxMB(),
                                                                        be.getFluidInputs(), be.getFluidOutputs());
                                                return null;
                                        }).build());
}
