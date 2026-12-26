package com.devdyna.justdynathings.compat.jei;

import static com.devdyna.justdynathings.JustDynaThings.MODULE_ID;

import java.util.*;
import java.util.stream.Collectors;

import com.devdyna.cakesticklib.api.compat.jei.JEIAliasesHelper;
import com.devdyna.cakesticklib.api.utils.*;
import com.devdyna.justdynathings.Client;
import com.devdyna.justdynathings.Constants;
import com.devdyna.justdynathings.compat.jei.categories.*;
import com.devdyna.justdynathings.compat.jei.utils.*;
import com.devdyna.justdynathings.config.ServerConfig;
import com.devdyna.justdynathings.init.builder.adv_energy_transmitter.AdvEnergyTransmitterScreen;
import com.devdyna.justdynathings.init.builder.fluid_mixer.simple.SimpleFluidMixerScreen;
import com.devdyna.justdynathings.init.builder.repair_anvils.blazegold.BlazeGoldAnvilScreen;
import com.devdyna.justdynathings.init.builder.repair_anvils.eclipsealloy.EclipseAlloyAnvilScreen;
import com.devdyna.justdynathings.init.builder.repair_anvils.ferricore.FerricoreAnvilScreen;
import com.devdyna.justdynathings.init.types.zBlocks;
import com.devdyna.justdynathings.init.types.zRecipeTypes;
import com.direwolf20.justdirethings.client.jei.*;
import com.direwolf20.justdirethings.client.screens.*;
import com.direwolf20.justdirethings.client.screens.basescreens.BaseMachineScreen;
import com.direwolf20.justdirethings.common.blocks.resources.CoalBlock_T1;
import com.direwolf20.justdirethings.common.fluids.basefluids.RefinedFuel;
import com.direwolf20.justdirethings.common.items.resources.Coal_T1;
import com.direwolf20.justdirethings.setup.JDTRegistration;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.gui.handlers.IGuiContainerHandler;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IIngredientAliasRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeType;

@JeiPlugin
public class JEIPlugin implements IModPlugin {

        @Override
        public Identifier getPluginUid() {
                return x.rl(MODULE_ID, "jei_plugin");
        }

        @Override
        public void onRuntimeAvailable(IJeiRuntime runtime) {

                List<RecipeHolder<CraftingRecipe>> list = new ArrayList<>();

                for (var b : zBlocks.zBlockItem.getEntries()) {
                        var recipe = Client.getRecipeCollector().byKey(
                                        x.key.recipe(x.rl(MODULE_ID, "clear_nbt/" + x.name(b.get()))));
                        if (recipe != null && recipe.value() instanceof CraftingRecipe)
                                list.add((RecipeHolder<CraftingRecipe>) recipe);
                }

                runtime.getRecipeManager().hideRecipes(RecipeTypes.CRAFTING, list);
        }

        @Override
        public void registerRecipeCatalysts(IRecipeCatalystRegistration r) {

                r.addCraftingStation(GooSpreadRecipeCategory.TYPE,
                                zBlocks.CREATIVE_GOO.get(),
                                zBlocks.T1_GOO.get(),
                                zBlocks.T2_GOO.get(),
                                zBlocks.T3_GOO.get(),
                                zBlocks.T4_GOO.get());

                r.addCraftingStation(FuelRecipeCategory.TYPE, JDTRegistration.GeneratorT1_ITEM.get());
                r.addCraftingStation(RefinedFuelRecipeCategory.TYPE, JDTRegistration.GeneratorFluidT1_ITEM.get());

                r.addCraftingStation(FerricoreAnvilCategory.TYPE, zBlocks.FERRICORE_ANVIL.get());
                r.addCraftingStation(BlazeGoldAnvilCategory.TYPE, zBlocks.BLAZEGOLD_ANVIL.get());
                r.addCraftingStation(EclipseAlloyAnvilCategory.TYPE, zBlocks.ECLIPSEALLOY_ANVIL.get());

                r.addCraftingStation(FluidDropRecipeCategory.TYPE, zBlocks.SIMPLE_FLUID_MIXER.get(),
                                zBlocks.ADVANCED_FLUID_MIXER.get());

        }

        @Override
        public void registerCategories(IRecipeCategoryRegistration r) {
                IGuiHelper h = r.getJeiHelpers().getGuiHelper();

                r.addRecipeCategories(

                                new FuelRecipeCategory(h),
                                new RefinedFuelRecipeCategory(h),
                                new FerricoreAnvilCategory(h),
                                new BlazeGoldAnvilCategory(h),
                                new EclipseAlloyAnvilCategory(h)

                );

        }

        @Override
        public void registerRecipes(IRecipeRegistration r) {

                if (!(ModAddonUtil.checkMod("justtieredgens") && ServerConfig.DISABLE_FUEL_JEI.get())) {

                        Map<Integer, List<ItemStack>> fuels = new HashMap<>();

                        // Process fuels
                        for (ItemStack stack : FuelUtils.getAllSolidFuels()) {
                                int burnTime = stack.getBurnTime(null, Minecraft.getInstance().level.fuelValues());

                                // Add JDT fuels before
                                if (stack.getItem() instanceof Coal_T1 ||
                                                (stack.getItem() instanceof BlockItem bi
                                                                && bi.getBlock() instanceof CoalBlock_T1)) {
                                        r.addRecipes(FuelRecipeCategory.TYPE,
                                                        List.of(new FuelRecords.Items(List.of(stack))));
                                        continue;
                                }

                                if (burnTime > 0)
                                        fuels.computeIfAbsent(burnTime, k -> new ArrayList<>()).add(stack);

                        }

                        // Add remaining fuels
                        if (ServerConfig.ENABLE_ALL_JEI_FUELS.get()) {
                                fuels.entrySet().stream()
                                                .sorted(Map.Entry.<Integer, List<ItemStack>>comparingByKey().reversed())
                                                .forEach(entry -> r.addRecipes(FuelRecipeCategory.TYPE,
                                                                List.of(new FuelRecords.Items(entry.getValue()))));
                        }

                        FuelUtils.getAllRefinedFuels().stream()
                                        .collect(Collectors.groupingBy(f -> ((RefinedFuel) f.getFluid()).fePerMb()))
                                        .entrySet().stream()
                                        .sorted(Map.Entry.comparingByKey())
                                        .forEach(f -> r.addRecipes(
                                                        RefinedFuelRecipeCategory.TYPE,
                                                        List.of(new FuelRecords.Fluids(f.getValue()))));

                }
                r.addRecipes(FerricoreAnvilCategory.TYPE, getRecipes(zRecipeTypes.FERRICORE_ANVIL.getType()));
                r.addRecipes(BlazeGoldAnvilCategory.TYPE, getRecipes(zRecipeTypes.BLAZEGOLD_ANVIL.getType()));
                r.addRecipes(EclipseAlloyAnvilCategory.TYPE, getRecipes(zRecipeTypes.ECLIPSEALLOY_ANVIL.getType()));

        }

        @Override
        public void registerGuiHandlers(IGuiHandlerRegistration r) {

                r.addGenericGuiContainerHandler(BaseMachineScreen.class,
                                new IGuiContainerHandler<BaseMachineScreen<?>>() {
                                        @Override
                                        public List<Rect2i> getGuiExtraAreas(BaseMachineScreen<?> screen) {

                                                // TODO PR : #JDT/551 Screen can be overlapped by JEI entries
                                                // https://github.com/Direwolf20-MC/JustDireThings/pull/551

                                                if (screen instanceof BlockBreakerT2Screen
                                                                || screen instanceof BlockPlacerT2Screen
                                                                || screen instanceof ClickerT2Screen
                                                                || screen instanceof SensorT2Screen
                                                                || screen instanceof DropperT2Screen
                                                                || screen instanceof BlockSwapperT2Screen
                                                                || screen instanceof FluidCollectorT2Screen
                                                                || screen instanceof FluidPlacerT2Screen
                                                                || screen instanceof EnergyTransmitterScreen)
                                                        return List.of(new Rect2i(
                                                                        screen.getLeftPos() - 30,
                                                                        screen.getTopPos() - 26,
                                                                        236, 102));

                                                if (screen instanceof ParadoxMachineScreen)
                                                        return List.of(new Rect2i(
                                                                        screen.getLeftPos() - 40,
                                                                        screen.getTopPos() - 26,
                                                                        256, 102));

                                                if (screen instanceof AdvEnergyTransmitterScreen)
                                                        return List.of(new Rect2i(screen.getLeftPos() - 30,
                                                                        screen.getTopPos() - 26,
                                                                        236, 102));

                                                return List.of();
                                        }
                                });

                r.addRecipeClickArea(SimpleFluidMixerScreen.class, 158, -22, 16, 16,
                                FluidDropRecipeCategory.TYPE);

                r.addRecipeClickArea(FerricoreAnvilScreen.class, 158, -22, 16, 16,
                                FerricoreAnvilCategory.TYPE);

                r.addRecipeClickArea(BlazeGoldAnvilScreen.class, 158, -22, 16, 16,
                                BlazeGoldAnvilCategory.TYPE);

                r.addRecipeClickArea(EclipseAlloyAnvilScreen.class, 158, -22, 16, 16,
                                EclipseAlloyAnvilCategory.TYPE);

                if (!ModAddonUtil.checkMod("justtieredgens")) {
                        r.addRecipeClickArea(GeneratorT1Screen.class, 158, -22, 16, 16,
                                        FuelRecipeCategory.TYPE);

                        r.addRecipeClickArea(GeneratorFluidT1Screen.class, 158, -22, 16, 16,
                                        RefinedFuelRecipeCategory.TYPE);
                }

        }

        @Override
        public void registerIngredientAliases(IIngredientAliasRegistration r) {

                JEIAliasesHelper.addAlias(r,
                                List.of(zBlocks.FERRICORE_CLOCK),
                                JEIAliasesHelper.Alias.TIMER,
                                JEIAliasesHelper.Alias.REDSTONE_TIMER,
                                JEIAliasesHelper.Alias.REDSTONE_COMPONENT);

                JEIAliasesHelper.addAlias(r,
                                List.of(zBlocks.PHASEBOX),
                                JEIAliasesHelper.Alias.ETHEREAL);

                JEIAliasesHelper.addAlias(r,
                                List.of(
                                                zBlocks.FERRICORE_SOLARGEN,
                                                zBlocks.BLAZEGOLD_SOLARGEN,
                                                zBlocks.CELESTIGEM_SOLARGEN,
                                                zBlocks.ECLIPSEALLOY_SOLARGEN),
                                JEIAliasesHelper.Alias.ENERGY_GENERATOR);

                JEIAliasesHelper.addAlias(r,
                                List.of(
                                                zBlocks.FERRICORE_ANVIL,
                                                zBlocks.BLAZEGOLD_ANVIL,
                                                zBlocks.CELESTIGEM_ANVIL,
                                                zBlocks.ECLIPSEALLOY_ANVIL),
                                JEIAliasesHelper.Alias.ITEM_REPAIRER);

                JEIAliasesHelper.addAlias(r,
                                List.of(zBlocks.BLACKHOLE),
                                JEIAliasesHelper.Alias.TRASH_CAN,
                                JEIAliasesHelper.Alias.ITEM_BUFFER,
                                JEIAliasesHelper.Alias.ENERGY_BUFFER,
                                JEIAliasesHelper.Alias.FLUID_BUFFER);

                JEIAliasesHelper.addAlias(r,
                                List.of(
                                                zBlocks.STABILIZER,
                                                JDTRegistration.BlockSwapperT1,
                                                JDTRegistration.BlockSwapperT2),
                                MODULE_ID + ".jei.alias.time.automation");

                JEIAliasesHelper.addAlias(r,
                                List.of(zBlocks.SIMPLE_FLUID_MIXER, zBlocks.ADVANCED_FLUID_MIXER),
                                MODULE_ID + ".jei.alias.fluid_drop.automation");

                r.addAlias(Items.IRON_BLOCK, MODULE_ID + ".jei.alias." + Constants.Tiers.ferricore + ".material");
                r.addAlias(Items.GOLD_BLOCK, MODULE_ID + ".jei.alias." + Constants.Tiers.blazegold + ".material");
                r.addAlias(Items.DIAMOND_BLOCK, MODULE_ID + ".jei.alias." + Constants.Tiers.celestigem + ".material");
                r.addAlias(Items.NETHERITE_BLOCK,
                                MODULE_ID + ".jei.alias." + Constants.Tiers.eclipsealloy + ".material");

                JEIAliasesHelper.addAlias(r,
                                List.of(JDTRegistration.FerricoreBlock, JDTRegistration.FerricoreIngot,
                                                JDTRegistration.RawFerricore, JDTRegistration.RawFerricoreOre),
                                MODULE_ID + ".jei.alias." + Constants.Tiers.ferricore + ".result");
                JEIAliasesHelper.addAlias(r,
                                List.of(JDTRegistration.BlazeGoldBlock, JDTRegistration.BlazegoldIngot,
                                                JDTRegistration.RawBlazegold, JDTRegistration.RawBlazegoldOre),
                                MODULE_ID + ".jei.alias." + Constants.Tiers.blazegold + ".result");
                JEIAliasesHelper.addAlias(r,
                                List.of(JDTRegistration.CelestigemBlock, JDTRegistration.Celestigem,
                                                JDTRegistration.RawCelestigemOre),
                                MODULE_ID + ".jei.alias." + Constants.Tiers.celestigem + ".result");
                JEIAliasesHelper.addAlias(r,
                                List.of(JDTRegistration.EclipseAlloyBlock, JDTRegistration.EclipseAlloyIngot,
                                                JDTRegistration.RawEclipseAlloy, JDTRegistration.RawEclipseAlloyOre),
                                MODULE_ID + ".jei.alias." + Constants.Tiers.eclipsealloy + ".result");

                JEIAliasesHelper.addAlias(r,
                                List.of(
                                                JDTRegistration.Coal_T1, JDTRegistration.Coal_T2,
                                                JDTRegistration.Coal_T3, JDTRegistration.Coal_T4,
                                                JDTRegistration.CoalBlock_T1, JDTRegistration.CoalBlock_T2,
                                                JDTRegistration.CoalBlock_T3, JDTRegistration.CoalBlock_T4,
                                                JDTRegistration.RawCoal_T1, JDTRegistration.RawCoal_T2,
                                                JDTRegistration.RawCoal_T3, JDTRegistration.RawCoal_T4),
                                MODULE_ID + ".jei.alias.coal.related", MODULE_ID + ".jei.alias.ember.related");

                List.of(Items.COAL, Items.COAL_BLOCK, Items.CHARCOAL, JDTRegistration.CharcoalBlock_ITEM.get())
                                .forEach(c -> r.addAliases(c,
                                                List.of(MODULE_ID + ".jei.alias.coal.related",
                                                                MODULE_ID + ".jei.alias.ember.related")));

        }

        private <C extends RecipeInput, T extends Recipe<C>> List<RecipeHolder<T>> getRecipes(RecipeType<T> type) {
                return List.copyOf(Client.getRecipeCollector().byType(type));
        }

}
