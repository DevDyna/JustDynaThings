package com.devdyna.justdynathings.datagen.client;

import static com.devdyna.justdynathings.JustDynaThings.MODULE_ID;

import java.util.List;

import com.devdyna.cakesticklib.api.datagen.LangGenerators;
import com.devdyna.cakesticklib.api.utils.TipColors;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.justdynathings.Constants;
import com.devdyna.justdynathings.Constants.ConfigKeys;
import com.devdyna.justdynathings.config.StartupConfig;
import com.devdyna.justdynathings.init.types.zBlocks;
import com.devdyna.justdynathings.init.types.zFluids;
import com.devdyna.justdynathings.init.types.zItems;
import com.direwolf20.justdirethings.JustDireThings;
import com.direwolf20.justdirethings.setup.JDTRegistration;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class DataLang extends LanguageProvider implements LangGenerators {

        public DataLang(PackOutput o) {
                super(o, MODULE_ID, "en_us");
        }

        @Override
        protected void addTranslations() {

                zItems.zItem.getEntries().forEach(i -> addItem(i, x.display(i)));
                zItems.zBucketItems.getEntries().forEach(i -> addItem(i, x.display(i)));
                zItems.zGooUpgraders.getEntries().forEach(i -> addItem(i, x.display(i)));
                zItems.zWands.getEntries().forEach(i -> addItem(i, x.display(i)));
                zBlocks.zBlockItem.getEntries().forEach(i -> addBlock(i, x.display(i)));
                zBlocks.zBlockFluids.getEntries().forEach(i -> addBlock(i, x.display(i)));
                zFluids.zFluidTypes.getEntries().forEach(
                                f -> add(f.get().getDescriptionId(),
                                                x.display(f).replace(" Type", "")));

                add(MODULE_ID + ".invalid_block", "§cInvalid Block");
                add(MODULE_ID + ".wand.blockstate", TipColors.ITEM_TOOLTIP + "BlockState : ");
                add(MODULE_ID + ".wand.dimension", TipColors.ITEM_TOOLTIP + "Dimension : ");
                add(MODULE_ID + ".wand.pos", TipColors.ITEM_TOOLTIP + "BlockPos : ");
                add(MODULE_ID + ".disabled", "§cItem Disabled");

                // TODO reforger 2.0 and with AOE
                // add(MODULE_ID + "." + Constants.Blocks.Reforger,
                // TipColors.ITEM_TOOLTIP+"Convert blocks using a catalyst to other blocks");

                add(MODULE_ID + "." + Constants.Anvils.t1,
                                TipColors.ITEM_TOOLTIP + "Repair items using metallic ingots");

                add(MODULE_ID + "." + Constants.Anvils.t2,
                                TipColors.ITEM_TOOLTIP + "Repair items using hot fluids");

                add(MODULE_ID + "." + Constants.Anvils.t3,
                                TipColors.ITEM_TOOLTIP + "Repair items using Forge Energy");

                add(MODULE_ID + "." + Constants.Anvils.t4,
                                TipColors.ITEM_TOOLTIP + "Repair items using Time Fluid");

                add(MODULE_ID + "." + Constants.Blocks.FluidMixer.BASE,
                                TipColors.ITEM_TOOLTIP + "Convert fluids to others based on Fluid Drop recipes");

                add(MODULE_ID + "." + Constants.Blocks.FluidMixer.Advanced,
                                TipColors.ITEM_TOOLTIP + "Has multiple tanks");

                // generic type tooltips
                add(MODULE_ID + "." + Constants.GooType + ".energy",
                                "§cProvide energy to active it");
                add(MODULE_ID + "." + Constants.GooType + "." + Constants.Goo.Creative,
                                "§cRight click with a wrench to toggle alive state");
                add(MODULE_ID + "." + Constants.SolarPanelType,
                                TipColors.ITEM_TOOLTIP + "Generate Energy from ambiental situations");

                add(MODULE_ID + "." + Constants.Blocks.Stabilizer,
                                TipColors.ITEM_TOOLTIP + "Feed Goo blocks using Energy and Boost Buddings blocks");

                add(MODULE_ID + "." + Constants.Blocks.Ticker.Simple,
                                TipColors.ITEM_TOOLTIP + "A block that act at same of a time wand at 16x");

                add(MODULE_ID + "." + Constants.Blocks.Ticker.Advanced,
                                TipColors.ITEM_TOOLTIP + "A block that act at same of a time wand but configurable!");

                add(MODULE_ID + "." + Constants.GooUpgraders.base,
                                TipColors.ITEM_TOOLTIP + "Right click on a goo to upgrade it to the next tier");
                add(MODULE_ID + "." + Constants.Wands.Picker,
                                TipColors.ITEM_TOOLTIP + "Allow to pickup simple blocks and place where you want");
                add(MODULE_ID + "." + Constants.Wands.Swapper,
                                TipColors.ITEM_TOOLTIP + "Allow to swap simple blocks without break it");

                add(MODULE_ID + "." + Constants.GooType + ".tier", TipColors.ITEM_TOOLTIP + "Goo Tier: ");

                add(MODULE_ID + "." + Constants.SolarPanelType + ".ferate", "§aMax FE rate : §f");

                add(MODULE_ID + ".init_invalid", "§cInitial Block isn't anymore valid");
                add(MODULE_ID + ".clear_pos", "Position Cleared");

                add(MODULE_ID + "." + Constants.Wands.AdvancedTime,
                                TipColors.ITEM_TOOLTIP + "More capable and configurable version of Time wand");

                add(MODULE_ID + "." + Constants.Blocks.AdvancedEnergyTransmitter, TipColors.ITEM_TOOLTIP
                                + "An energy transmitter that will require Portal fluid to work but more capable and with less FE loss/block");

                add(MODULE_ID + "." + Constants.Wands.AdvancedTime + ".mode.disabled", "§cThis Mode was disabled");
                add(MODULE_ID + "." + Constants.Wands.AdvancedTime + ".mode.reset", "This wand is ready to be used!");

                add(MODULE_ID + "." + Constants.Wands.AdvancedTime + ".tip.normal", "Mode set to §aNormal");
                add(MODULE_ID + "." + Constants.Wands.AdvancedTime + ".tip.x2", "Mode set to §a2x");
                add(MODULE_ID + "." + Constants.Wands.AdvancedTime + ".tip.x4", "Mode set to §a4x");
                add(MODULE_ID + "." + Constants.Wands.AdvancedTime + ".tip.max", "Mode set to §aMax");

                add(MODULE_ID + "." + Constants.Wands.AdvancedTime + ".mode.normal", "1x");
                add(MODULE_ID + "." + Constants.Wands.AdvancedTime + ".mode.x2", "2x");
                add(MODULE_ID + "." + Constants.Wands.AdvancedTime + ".mode.x4", "4x");
                add(MODULE_ID + "." + Constants.Wands.AdvancedTime + ".mode.max", "8x");

                add(MODULE_ID + ".jei.warning", "Item form doesn't exist or doesn't respect the block placed!");

                add(MODULE_ID + ".jei.category." + JDTRegistration.GeneratorT1_ITEM.getId().getPath(),
                                "Solid Generator Fuels");

                add(MODULE_ID + ".jei.category." + JDTRegistration.GeneratorFluidT1_ITEM.getId().getPath(),
                                "Fluid Generator Fuels");

                add(MODULE_ID + ".jei.category." + Constants.Anvils.t1,
                                "Ferricore Anvil Catalysts");

                add(MODULE_ID + ".jei.category." + Constants.Anvils.t2,
                                "BlazeGold Anvil Catalysts");

                add(MODULE_ID + ".jei.category." + Constants.Anvils.t4,
                                "Eclipse Alloy Anvil Catalysts");

                add(MODULE_ID + ".jei.time", "Duration");
                add(MODULE_ID + ".jei.rate", "FE production");
                add(MODULE_ID + ".jei.total", "Total FE produced");

                add(MODULE_ID + ".jei.bucket", "Every Bucket");

                addBlock(zBlocks.LIGHT_WAND_BLOCK, "Light Wand Block");

                add(MODULE_ID + "." + Constants.BuddingType + ".break", "§cDoesn't drop when broken!");

                add(MODULE_ID + ".hold_control", TipColors.ITEM_TOOLTIP + "Hold Control for Chisel detailts");

                add(MODULE_ID + "." + Constants.BuddingType + ".jade.fe", "§cRequire ForgeEnergy");
                add(MODULE_ID + "." + Constants.BuddingType + ".jade.time", "§cRequire Time Fluid");

                add(MODULE_ID + "." + Constants.Blocks.Stabilizer + ".jade.goo", "Revive Goo");
                add(MODULE_ID + "." + Constants.Blocks.Stabilizer + ".jade.energized", "Revive Time Budding");

                add(MODULE_ID + ".gui." + Constants.Blocks.Ticker.Simple + ".ticks", "Tick rate: %s");

                add(MODULE_ID + Constants.Blocks.Ticker.BASE + ".locked", "Tick rate locked");

                add(MODULE_ID + "." + Constants.Blocks.Ticker.BASE + ".tick_overflow",
                                "Ticker Speed is capped to %s");

                // TODO rework to use new config methods

                add(MODULE_ID + ".configuration.entry_anvils", "Functional Anvils");
                add(MODULE_ID + ".configuration.entry_blocks", "Misc Blocks");
                add(MODULE_ID + ".configuration.entry_goo", "Mo'Goo");
                add(MODULE_ID + ".configuration.entry_misc", "Misc stuff");
                add(MODULE_ID + ".configuration.entry_solar_panels", "Solar Panels");
                add(MODULE_ID + ".configuration.entry_wands", "Wands");

                // wands
                add(MODULE_ID + ".configuration.light_wand_allow_fakeplayer", "Light wand allow Fakeplayers");
                add(MODULE_ID + ".configuration.light_wand_block_particles", "Light Wand Block emit Particles");
                add(MODULE_ID + ".configuration.light_wand_energy_every_tick", "Light wand FE cost");
                add(MODULE_ID + ".configuration.light_wand_glowing", "Light wand entity glowing");
                add(MODULE_ID + ".configuration.light_wand_glowing_duration", "Entity glowing duration");
                add(MODULE_ID + ".configuration.light_wand_light_level_change", "Light wand light level change");
                add(MODULE_ID + ".configuration.light_wand_max_energy_storage", "Light wand energy storage");
                add(MODULE_ID + ".configuration.light_wand_placing", "Light wand placing light blocks");
                add(MODULE_ID + ".configuration.light_wand_sound", "Light wand sounds");
                add(MODULE_ID + ".configuration.advanced_light_wand_glowing_duration",
                                "Advanced Light wand glowing duration");
                add(MODULE_ID + ".configuration.advanced_time_wand_allow_fakeplayer",
                                "Advanced Time wand allow Fakeplayers");
                add(MODULE_ID + ".configuration.advanced_time_wand_max_energy_storage",
                                "Advanced Time wand max energy storage");
                add(MODULE_ID + ".configuration.advanced_time_wand_max_fluid_storage",
                                "Advanced Time wand max fluid storage");
                add(MODULE_ID + ".configuration.advanced_time_wand_max_multiplier",
                                "Advanced Time wand max multiplier");
                add(MODULE_ID + ".configuration.advanced_time_wand_mode_max", "Advanced Time wand mode max");
                add(MODULE_ID + ".configuration.advanced_time_wand_mode_normal", "Advanced Time wand max mode normal");
                add(MODULE_ID + ".configuration.advanced_time_wand_mode_x2", "Advanced Time wand max mode 2x");
                add(MODULE_ID + ".configuration.advanced_time_wand_mode_x4", "Advanced Time wand max mode 4x");

                add(MODULE_ID + ".configuration.picker_wand_allow_fakeplayer", "Picker wand allow Fakeplayers");

                add(MODULE_ID + ".configuration.swapper_wand_allow_fakeplayer", "Swapper wand allow Fakeplayers");

                // misc
                add(MODULE_ID + ".configuration.answer", "A questionable question");
                add(MODULE_ID + ".configuration.include_any_jei_fuels", "Include Any Fuel to JEI fuel category");
                add(MODULE_ID + ".configuration.disable_jei_fuels",
                                "Disable Fuel JEI categories when Just Tiered Generators is installed");
                add(MODULE_ID + ".configuration.goo_particles",
                                "Number of particles that any goo will produce on conversion success");

                add(MODULE_ID + ".configuration.void_crystal_tooltips",
                                "All possible strings rendered below Void Crystal");

                // stabilizer
                add(MODULE_ID + ".configuration.stabilizer_emit_sound", "Stabilizer emit sound");
                add(MODULE_ID + ".configuration.stabilizer_energy_every_tick", "Stabilizer energy every tick");
                add(MODULE_ID + ".configuration.stabilizer_fluid_every_tick", "Stabilizer fluid every tick");
                add(MODULE_ID + ".configuration.stabilizer_max_energy_storage", "Stabilizer max energy storage");
                add(MODULE_ID + ".configuration.stabilizer_max_fluid_storage", "Stabilizer max fluid storage");

                // blackhole
                add(MODULE_ID + ".configuration.blackhole_energy_every_tick", "BlackHole energy consumed every tick");
                add(MODULE_ID + ".configuration.blackhole_fluid_every_tick", "BlackHole fluid consumed every tick");
                add(MODULE_ID + ".configuration.blackhole_keep_content", "BlackHole keep content when redstone off");
                add(MODULE_ID + ".configuration.blackhole_max_energy_storage", "BlackHole max energy storage");
                add(MODULE_ID + ".configuration.blackhole_max_fluid_storage", "BlackHole max fluid storage");

                // ticker
                add(MODULE_ID + ".configuration.simple_ticker_energy_every_tick", "Simple Ticker energy every tick");
                add(MODULE_ID + ".configuration.simple_ticker_fluid_every_tick", "Simple Ticker fluid every tick");
                add(MODULE_ID + ".configuration.simple_ticker_max_energy_storage", "Simple Ticker max energy storage");
                add(MODULE_ID + ".configuration.simple_ticker_max_fluid_storage", "Simple Ticker max fluid storage");
                add(MODULE_ID + ".configuration.simple_ticker_max_tick_limit", "Simple Ticker tick limiter");
                add(MODULE_ID + ".configuration.simple_ticker_locked", "Simple Ticker tick locker");

                add(MODULE_ID + ".configuration.simple_ticker_tick_rate", "Simple Ticker tick rate");

                add(MODULE_ID + ".configuration.advanced_ticker_energy_every_tick",
                                "Advanced Ticker energy every tick");
                add(MODULE_ID + ".configuration.advanced_ticker_fluid_every_tick", "Advanced Ticker fluid every tick");
                add(MODULE_ID + ".configuration.advanced_ticker_max_energy_storage",
                                "Advanced Ticker max energy storage");
                add(MODULE_ID + ".configuration.advanced_ticker_max_fluid_storage",
                                "Advanced Ticker max fluid storage");
                add(MODULE_ID + ".configuration.advanced_ticker_max_tick_limit", "Advanced Ticker tick limiter");
                add(MODULE_ID + ".configuration.advanced_ticker_locked", "Advanced Ticker tick locker");

                // anvils
                add(MODULE_ID + ".configuration.anvil_emit_sound", "Anvils can emit sounds");

                add(MODULE_ID + ".configuration.ferricore_anvil_emit_sound", "FerricoreAnvil emit sounds");
                add(MODULE_ID + ".configuration.ferricore_anvil_ignore_delay", "FerricoreAnvil ignore repair delay");

                add(MODULE_ID + ".configuration.blazegold_anvil_emit_sound", "BlazeGoldAnvil emit sounds");
                add(MODULE_ID + ".configuration.blazegold_anvil_ignore_delay", "BlazeGoldAnvil ignore repair delay");
                add(MODULE_ID + ".configuration.blazegold_anvil_max_fluid_storage", "BlazeGoldAnvil max fluid storage");

                add(MODULE_ID + ".configuration.celestigem_anvil_energy_every_tick", "CelestiGemAnvil energy usage");
                add(MODULE_ID + ".configuration.celestigem_anvil_emit_sound", "CelestiGemAnvil emit sounds");
                add(MODULE_ID + ".configuration.celestigem_anvil_ignore_delay", "CelestiGemAnvil ignore repair delay");
                add(MODULE_ID + ".configuration.celestigem_anvil_max_energy_storage",
                                "CelestiGemAnvil max energy storage");

                add(MODULE_ID + ".configuration.eclipse_alloy_anvil_emit_sound", "EclipseAlloyAnvil emit sounds");
                add(MODULE_ID + ".configuration.eclipse_alloy_anvil_ignore_delay",
                                "EclipseAlloyAnvil ignore repair delay");
                add(MODULE_ID + ".configuration.eclipse_alloy_anvil_max_fluid_storage",
                                "EclipseAlloyAnvil max fluid storage");

                // solar_panel
                add(MODULE_ID + ".configuration.ferricore_solar_panel_biomeTag_list",
                                "FerricoreSolarPanel biomelist whitelist");
                add(MODULE_ID + ".configuration.ferricore_solar_panel_energy_every_tick",
                                "FerricoreSolarPanel energy every tick");
                add(MODULE_ID + ".configuration.ferricore_solar_panel_max_energy_storage",
                                "FerricoreSolarPanel max energy storage");
                add(MODULE_ID + ".configuration.ferricore_solar_panel_reduce_production_at_y_level",
                                "FerricoreSolarPanel reduce production at y level");
                add(MODULE_ID + ".configuration.ferricore_solar_panel_reduce_production_when_placed_alone",
                                "FerricoreSolarPanel when placed alone");
                add(MODULE_ID + ".configuration.ferricore_solar_panel_require_dayTime",
                                "FerricoreSolarPanel require daytime");
                add(MODULE_ID + ".configuration.ferricore_solar_panel_require_to_see_sky",
                                "FerricoreSolarPanel require to see sky");

                add(MODULE_ID + ".configuration.blazegold_solar_panel_biomeTag_list",
                                "BLazeGoldSolarPanel biomelist whitelist");
                add(MODULE_ID + ".configuration.blazegold_solar_panel_energy_every_tick",
                                "BLazeGoldSolarPanel energy every tick");
                add(MODULE_ID + ".configuration.blazegold_solar_panel_max_energy_storage",
                                "BLazeGoldSolarPanel max energy storage");
                add(MODULE_ID + ".configuration.blazegold_solar_panel_reduce_production_at_y_level",
                                "BLazeGoldSolarPanel reduce production at y level");
                add(MODULE_ID + ".configuration.blazegold_solar_panel_reduce_production_when_placed_alone",
                                "BLazeGoldSolarPanel when placed alone");
                add(MODULE_ID + ".configuration.blazegold_solar_panel_require_dayTime",
                                "BLazeGoldSolarPanel require daytime");
                add(MODULE_ID + ".configuration.blazegold_solar_panel_require_to_see_sky",
                                "BLazeGoldSolarPanel require to see sky");

                add(MODULE_ID + ".configuration.celestigem_solar_panel_biomeTag_list",
                                "CelestigemSolarPanel biomelist whitelist");
                add(MODULE_ID + ".configuration.celestigem_solar_panel_energy_every_tick",
                                "CelestigemSolarPanel energy every tick");
                add(MODULE_ID + ".configuration.celestigem_solar_panel_max_energy_storage",
                                "CelestigemSolarPanel max energy storage");
                add(MODULE_ID + ".configuration.celestigem_solar_panel_reduce_production_at_y_level",
                                "CelestigemSolarPanel reduce production at y level");
                add(MODULE_ID + ".configuration.celestigem_solar_panel_reduce_production_when_placed_alone",
                                "CelestigemSolarPanel when placed alone");
                add(MODULE_ID + ".configuration.celestigem_solar_panel_require_dayTime",
                                "CelestigemSolarPanel require daytime");
                add(MODULE_ID + ".configuration.celestigem_solar_panel_require_to_see_sky",
                                "CelestigemSolarPanel require to see sky");

                add(MODULE_ID + ".configuration.eclipse_alloy_solar_panel_biomeTag_list",
                                "EclipseAlloySolarPanel biomelist whitelist");
                add(MODULE_ID + ".configuration.eclipse_alloy_solar_panel_energy_every_tick",
                                "EclipseAlloySolarPanel energy every tick");
                add(MODULE_ID + ".configuration.eclipse_alloy_solar_panel_max_energy_storage",
                                "EclipseAlloySolarPanel max energy storage");
                add(MODULE_ID + ".configuration.eclipse_alloy_solar_panel_reduce_production_at_y_level",
                                "EclipseAlloySolarPanel reduce production at y level");
                add(MODULE_ID + ".configuration.eclipse_alloy_solar_panel_reduce_production_when_placed_alone",
                                "EclipseAlloySolarPanel when placed alone");
                add(MODULE_ID + ".configuration.eclipse_alloy_solar_panel_require_dayTime",
                                "EclipseAlloySolarPanel require daytime");
                add(MODULE_ID + ".configuration.eclipse_alloy_solar_panel_require_to_see_sky",
                                "EclipseAlloySolarPanel require to see sky");

                // goo
                add(MODULE_ID + ".configuration.generic_energy_goo_energy_every_tick",
                                "Generic energy goo energy every tick");
                add(MODULE_ID + ".configuration.generic_energy_goo_extra_sound_on_execution",
                                "Generic energy goo extra sound on execution");
                add(MODULE_ID + ".configuration.generic_energy_goo_max_energy_storage",
                                "Generic energy goo max energy storage");
                add(MODULE_ID + ".configuration.generic_energy_goo_sound_on_execution_recipe",
                                "Generic energy goo sound on execution recipe");
                add(MODULE_ID + ".configuration.generic_energy_goo_tier_multiply_energy_capacity",
                                "Generic energy goo tier multiply energy capacity");
                add(MODULE_ID + ".configuration.generic_energy_goo_tier_multiply_energy_cost",
                                "Generic energy goo tier multiply energy cost");

                add(MODULE_ID + ".configuration.charged_primogel_goo_counter_reducer",
                                "Charged Primogel Goo counter reducer");
                add(MODULE_ID + ".configuration.charged_primogel_goo_tier", "Charged Primogel Goo tier");

                add(MODULE_ID + ".configuration.charged_blazebloom_goo_counter_reducer",
                                "Charged BlazeBloom Goo counter reducer");
                add(MODULE_ID + ".configuration.charged_blazebloom_goo_tier", "Charged BlazeBloom Goo tier");

                add(MODULE_ID + ".configuration.charged_voidshimmer_goo_counter_reducer",
                                "Charged VoidShimmer Goo counter reducer");
                add(MODULE_ID + ".configuration.charged_voidshimmer_goo_tier", "Charged VoidShimmer Goo tier");

                add(MODULE_ID + ".configuration.charged_shadowpulse_goo_counter_reducer",
                                "Charged ShadowPulse Goo counter reducer");
                add(MODULE_ID + ".configuration.charged_shadowpulse_goo_tier", "Charged ShadowPulse Goo tier");

                add(MODULE_ID + ".configuration.creative_goo_counter_reducer", "Creative Goo counter reducer");
                add(MODULE_ID + ".configuration.creative_goo_sound_on_change_state",
                                "Creative Goo sound on change state");
                add(MODULE_ID + ".configuration.creative_goo_sound_on_execution_recipe",
                                "Creative Goo sound on ececution recipe");
                add(MODULE_ID + ".configuration.creative_goo_tier", "Creative Goo tier");

                add(MODULE_ID + ".configuration.ferricore_clock_require_wrench",
                                "Ferricore Clock require wrench to change face");

                add(MODULE_ID + ".configuration.phase_box_require_wrench", "PhaseBox require wrench to change state");

                // adv energy transmitter

                add(MODULE_ID + ".configuration.advanced_energy_transmitter_max_fluid_storage",
                                "Advanced Energy Transmitter max fluid storage");
                add(MODULE_ID + ".configuration.advanced_energy_transmitter_fluid_every_tick",
                                "Advanced Energy Transmitter fluid every tick");
                add(MODULE_ID + ".configuration.advanced_energy_transmitter_energy_every_tick",
                                "Advanced Energy Transmitter energy transfer every tick");
                add(MODULE_ID + ".configuration.advanced_energy_transmitter_max_energy_storage",
                                "Advanced Energy Transmitter max energy storage");
                add(MODULE_ID + ".configuration.advanced_energy_transmitter_energy_loss",
                                "Advanced Energy Transmitter energy loss every block");
                add(MODULE_ID + ".configuration.advanced_energy_transmitter_tick_rate",
                                "Advanced Energy Transmitter tick rate");

                add(MODULE_ID + ".goo_tier.infinite", "Infinite");

                add(MODULE_ID + ".abstract_paradox",
                                TipColors.ITEM_TOOLTIP + "Obtained by throwing a void crystal over a Paradox");

                add(MODULE_ID + ".gui.solarpanel.fetip", "Generate : %s/tick");
                add(MODULE_ID + ".gui.solarpanel.error", "Generate :" + TipColors.DARK_RED + TipColors.BOLD + " ERROR");

                add(MODULE_ID + ".gui.solarpanel.tip.ylevel.enabled",
                                "Y-level multiplier:" + TipColors.GREEN + " Enabled");
                add(MODULE_ID + ".gui.solarpanel.tip.ylevel.disabled",
                                "Y-level multiplier:" + TipColors.RED + " Disabled");
                add(MODULE_ID + ".gui.solarpanel.tip.spam.enabled", "Spam multiplier:" + TipColors.GREEN + " Enabled");
                add(MODULE_ID + ".gui.solarpanel.tip.spam.disabled", "Spam multiplier:" + TipColors.RED + " Disabled");
                add(MODULE_ID + ".gui.solarpanel.tip.cleansky.enabled",
                                "Require clean sky:" + TipColors.GREEN + " Enabled");
                add(MODULE_ID + ".gui.solarpanel.tip.cleansky.disabled",
                                "Require clean sky:" + TipColors.RED + " Disabled");
                add(MODULE_ID + ".gui.solarpanel.tip.daytime.enabled",
                                "Require daytime:" + TipColors.GREEN + " Enabled");
                add(MODULE_ID + ".gui.solarpanel.tip.daytime.disabled",
                                "Require daytime:" + TipColors.RED + " Disabled");
                add(MODULE_ID + ".gui.solarpanel.tip.biomes.whitelist", "Valid Biomes :");
                add(MODULE_ID + ".gui.solarpanel.tip.biomes.blacklist", "Denied Biomes :");

                add(MODULE_ID + ".gui.solarpanel.tip.biomes.empty.whitelist", TipColors.RED + "Any biome is invalid!");
                add(MODULE_ID + ".gui.solarpanel.tip.biomes.empty.blacklist", TipColors.GREEN + "Any biome is valid");

                // add(MODULE_ID + ".gui.tip.scroll.up", TipColors.GRAY + TipColors.ITALIC +
                // "<Scroll up>");
                // add(MODULE_ID + ".gui.tip.scroll.down", TipColors.GRAY + TipColors.ITALIC +
                // "<Scroll down>");

                add(MODULE_ID + ".gui." + Constants.Blocks.Ticker.BASE + ".cost.fe", "FE/ticks: %s");
                add(MODULE_ID + ".gui." + Constants.Blocks.Ticker.BASE + ".cost.mb", "MB/ticks: %s");

                add(MODULE_ID + ".configuration.startup_chisels", "Chisel 3 Compat (Startup)");
                add(MODULE_ID + ".configuration.ferricore_chisel_durability", "Ferricore Chisel Durability");
                add(MODULE_ID + ".configuration.blazegold_chisel_durability", "Blazegold Chisel Durability");

                add(MODULE_ID + ".configuration.server_chisels", "Chisel 3 Compat (Server)");
                add(MODULE_ID + ".configuration.eclipse_alloy_chisel_max_energy_storage",
                                "Eclipse Alloy Chisel " + ConfigKeys.Display.FE_MAX);
                add(MODULE_ID + ".configuration.eclipse_alloy_chisel_energy_every_tick",
                                "Eclipse Alloy Chisel " + ConfigKeys.Display.FE_RATE);
                add(MODULE_ID + ".configuration.celestigem_chisel_energy_every_tick",
                                "Celestigem Chisel " + ConfigKeys.Display.FE_RATE);
                add(MODULE_ID + ".configuration.celestigem_chisel_max_energy_storage",
                                "Celestigem Chisel " + ConfigKeys.Display.FE_MAX);

                add(MODULE_ID + ".ae2.linkable.desc", "Can be bound to an AE2 access point");
                add(MODULE_ID + ".ae2.linkable.info",
                                TipColors.LIGHT_BLUE + "Linked " + TipColors.GRAY + "<Press Ctrl>");

                addConfigKey(StartupConfig.DISABLE_CHISEL_COMPAT, "Disable Chisel Compat");
                addConfigKey(StartupConfig.DISABLE_AE2_WAND_BOUND_COMPAT, "Disable AE2 Wand Bounding Compat");
                addConfigKey(StartupConfig.AE2_WAND_BOUND_TIMESPAN, "JDT Wand Recharging Timespan");

                addConfigTitle("startup_ae2", "Applied Energistics 2 Compat (Startup)");

                add(MODULE_ID + ".jei.alias.time.automation", "Time Crystal budding Automation related");

                // TODO
                add(MODULE_ID + ".jei.alias.goo.spread_block.automation", "Goo Spreading (Blocks) Automation related");
                add(MODULE_ID + ".jei.alias.goo.spread_fluid.automation", "Goo Spreading (Fluids) Automation related");

                add(MODULE_ID + ".jei.alias.fluid_drop.automation", "Fluid Drop Automation related");

                var materials = List.of("Iron", "Gold", "Diamond", "Netherite");

                for (var i = 0; i < Constants.Tiers.materials.size(); i++) {
                        var v = Constants.Tiers.materials.get(i);

                        add(MODULE_ID + ".jei.alias." + v + ".material", x.display(v) + " related");
                        add(MODULE_ID + ".jei.alias." + v + ".result", materials.get(i) + " related");
                }

                add(MODULE_ID + ".jei.alias.coal.related", "Coal related");
                add(MODULE_ID + ".jei.alias.ember.related", "Ember related");

                add(JustDireThings.MODID + ".guide_name", "Just Dires Guide");
                add(MODULE_ID + ".guide.name", "Just Dires Guide : Chapter 2");
        }

}
