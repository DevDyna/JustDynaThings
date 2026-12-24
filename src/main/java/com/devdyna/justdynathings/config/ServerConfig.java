package com.devdyna.justdynathings.config;

import java.util.List;

import org.slf4j.Logger;

import com.devdyna.cakesticklib.api.utils.StringUtil;
import com.devdyna.justdynathings.Constants;
import com.devdyna.justdynathings.Constants.*;
import com.mojang.logging.LogUtils;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.*;

public class ServerConfig {
        private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

        public static BooleanValue ENABLE_ALL_JEI_FUELS;
        public static BooleanValue DISABLE_FUEL_JEI;

        public static IntValue GOO_CONVERSION_PARTICLES_COUNT;

        public static ConfigValue<List<? extends String>> UNSTABLE_TIME_CRYSTAL_TOOLTIPS;

        public static BooleanValue PHASE_BOX_WRENCHABLE;

        public static BooleanValue FERRICORE_CLOCK_WRENCHABLE;

        public static IntValue STABILIZER_FE_CAPACITY;
        public static IntValue STABILIZER_FE_COST;
        public static IntValue STABILIZER_MB_CAPACITY;
        public static IntValue STABILIZER_MB_COST;
        public static BooleanValue STABILIZER_TOGGLE_SOUND;

        public static BooleanValue BLACKHOLE_KEEP_STORAGE;
        public static IntValue BLACKHOLE_FE_CAPACITY;
        public static IntValue BLACKHOLE_FE_COST;
        public static IntValue BLACKHOLE_MB_CAPACITY;
        public static IntValue BLACKHOLE_MB_COST;

        public static IntValue ADV_ENERGY_TRANSMITTER_FE_CAPACITY;
        public static IntValue ADV_ENERGY_TRANSMITTER_FE_RATE;
        public static IntValue ADV_ENERGY_TRANSMITTER_MB_CAPACITY;
        public static IntValue ADV_ENERGY_TRANSMITTER_MB_COST;
        public static DoubleValue ADV_ENERGY_TRANSMITTER_LOSS;
        public static IntValue ADV_ENERGY_TRANSMITTER_TICK_RATE;

        public static BooleanValue GOO_CREATIVE_SOUND_TOGGLE_STATE;
        public static IntValue GOO_CREATIVE_TIER;
        public static IntValue GOO_CREATIVE_COUNTER_REDUCER;
        public static BooleanValue GOO_CREATIVE_SOUND_RECIPE;

        public static IntValue GOO_FEGOO_FE_CAPACITY;
        public static IntValue GOO_FEGOO_FE_RATE;
        public static BooleanValue GOO_FEGOO_FE_CAPACITY_MULTIPLY;
        public static BooleanValue GOO_FEGOO_FE_RATE_MULTIPLY;
        public static BooleanValue GOO_FEGOO_SOUND_RECIPE;
        public static BooleanValue GOO_FEGOO_SOUND_EXTRA;

        public static IntValue GOO_T1_TIER;
        public static IntValue GOO_T1_COUNTER_REDUCER;

        public static IntValue GOO_T2_TIER;
        public static IntValue GOO_T2_COUNTER_REDUCER;

        public static IntValue GOO_T3_TIER;
        public static IntValue GOO_T3_COUNTER_REDUCER;

        public static IntValue GOO_T4_TIER;
        public static IntValue GOO_T4_COUNTER_REDUCER;

        public static IntValue SOLARPANEL_FERRICORE_FE_CAPACITY;
        public static IntValue SOLARPANEL_FERRICORE_FE_RATE;
        public static BooleanValue SOLARPANEL_FERRICORE_ENABLE_YLEVEL;
        public static BooleanValue SOLARPANEL_FERRICORE_ENABLE_SPAM;
        public static BooleanValue SOLARPANEL_FERRICORE_ENABLE_SKY;
        public static BooleanValue SOLARPANEL_FERRICORE_ENABLE_DAYTIME;
        public static BooleanValue SOLARPANEL_FERRICORE_BIOMES;

        public static IntValue SOLARPANEL_BLAZEGOLD_FE_CAPACITY;
        public static IntValue SOLARPANEL_BLAZEGOLD_FE_RATE;
        public static BooleanValue SOLARPANEL_BLAZEGOLD_ENABLE_YLEVEL;
        public static BooleanValue SOLARPANEL_BLAZEGOLD_ENABLE_SPAM;
        public static BooleanValue SOLARPANEL_BLAZEGOLD_ENABLE_SKY;
        public static BooleanValue SOLARPANEL_BLAZEGOLD_ENABLE_DAYTIME;
        public static BooleanValue SOLARPANEL_BLAZEGOLD_BIOMES;

        public static IntValue SOLARPANEL_CELESTIGEM_FE_CAPACITY;
        public static IntValue SOLARPANEL_CELESTIGEM_FE_RATE;
        public static BooleanValue SOLARPANEL_CELESTIGEM_ENABLE_YLEVEL;
        public static BooleanValue SOLARPANEL_CELESTIGEM_ENABLE_SPAM;
        public static BooleanValue SOLARPANEL_CELESTIGEM_ENABLE_SKY;
        public static BooleanValue SOLARPANEL_CELESTIGEM_ENABLE_DAYTIME;
        public static BooleanValue SOLARPANEL_CELESTIGEM_BIOMES;

        public static IntValue SOLARPANEL_ECLIPSEALLOY_FE_CAPACITY;
        public static IntValue SOLARPANEL_ECLIPSEALLOY_FE_RATE;
        public static BooleanValue SOLARPANEL_ECLIPSEALLOY_ENABLE_YLEVEL;
        public static BooleanValue SOLARPANEL_ECLIPSEALLOY_ENABLE_SPAM;
        public static BooleanValue SOLARPANEL_ECLIPSEALLOY_ENABLE_SKY;
        public static BooleanValue SOLARPANEL_ECLIPSEALLOY_ENABLE_DAYTIME;
        public static BooleanValue SOLARPANEL_ECLIPSEALLOY_BIOMES;

        public static BooleanValue ANVILS_SOUND_EVENT;

        public static BooleanValue ANVIL_FERRICORE_SOUND_EVENT;

        public static IntValue ANVILS_BLAZEGOLD_MB_CAPACITY;
        public static BooleanValue ANVIL_BLAZEGOLD_SOUND_EVENT;

        public static IntValue ANVILS_CELESTIGEM_FE_RATE;
        public static IntValue ANVILS_CELESTIGEM_FE_CAPACITY;
        public static BooleanValue ANVIL_CELESTIGEM_SOUND_EVENT;

        public static IntValue ANVILS_ECLIPSEALLOY_MB_CAPACITY;

        public static BooleanValue ANVIL_ECLIPSEALLOY_SOUND_EVENT;

        public static BooleanValue ANVIL_FERRICORE_IGNORE_DELAY;
        public static BooleanValue ANVIL_BLAZEGOLD_IGNORE_DELAY;
        public static BooleanValue ANVIL_CELESTIGEM_IGNORE_DELAY;
        public static BooleanValue ANVIL_ECLIPSEALLOY_IGNORE_DELAY;

        public static BooleanValue ADVANCED_TIME_WAND_FAKE_PLAYER_ALLOWED;
        public static BooleanValue PICKER_WAND_FAKE_PLAYER_ALLOWED;
        public static BooleanValue SWAPPER_FAKE_PLAYER_ALLOWED;

        public static IntValue ADVANCED_TIME_WAND_FE_CAPACITY;
        public static IntValue ADVANCED_TIME_WAND_FE_RATE;
        public static IntValue ADVANCED_TIME_WAND_MB_CAPACITY;
        public static IntValue ADVANCED_TIME_WAND_MB_RATE;

        public static ConfigValue<Integer> ADVANCED_TIME_WAND_NORMAL_MODE;
        public static ConfigValue<Integer> ADVANCED_TIME_WAND_X2_MODE;
        public static ConfigValue<Integer> ADVANCED_TIME_WAND_X4_MODE;
        public static ConfigValue<Integer> ADVANCED_TIME_WAND_MAX_MODE;

        public static ConfigValue<Integer> ADVANCED_TIME_WAND_MAX_MULTIPLIER;

        public static IntValue SIMPLE_TICKER_MB_CAPACITY;
        public static IntValue SIMPLE_TICKER_MB_RATE;
        public static IntValue SIMPLE_TICKER_FE_CAPACITY;
        public static IntValue SIMPLE_TICKER_FE_RATE;

        public static IntValue SIMPLE_TICKER_TICK_RATE;
        public static BooleanValue SIMPLE_TICKER_TICK_LOCK;

        public static IntValue ADVANCED_TICKER_MB_CAPACITY;
        public static IntValue ADVANCED_TICKER_MB_RATE;
        public static IntValue ADVANCED_TICKER_FE_CAPACITY;
        public static IntValue ADVANCED_TICKER_FE_RATE;

        public static IntValue ADVANCED_TICKER_TICK_RATE;
        public static BooleanValue ADVANCED_TICKER_TICK_LOCK;

        public static BooleanValue LIGHT_WAND_ENTITY_GLOWING;
        public static BooleanValue LIGHT_WAND_PLACING;
        public static BooleanValue LIGHT_WAND_SOUND;
        public static BooleanValue LIGHT_WAND_CHANGE;
        public static BooleanValue FAKEPLAYER_LIGHT_WAND;

        public static IntValue ADVANCED_LIGHT_WAND_FE_CAPACITY;
        public static IntValue ADVANCED_LIGHT_WAND_FE_COST;

        public static IntValue LIGHT_WAND_GLOWING_DURATION;
        public static IntValue ADVANCED_LIGHT_WAND_GLOWING_DURATION;

        public static BooleanValue LIGHT_BLOCK_PARTICLES;

        public static IntValue CELESTIGEM_CHISEL_FE_CAPACITY;
        public static IntValue CELESTIGEM_CHISEL_FE_COST;

        public static IntValue ECLIPSE_ALLOY_CHISEL_FE_CAPACITY;
        public static IntValue ECLIPSE_ALLOY_CHISEL_FE_COST;

        public static void register(ModContainer c) {

                misc();
                blocks();
                goo();
                solar_panel();
                anvil();
                wands();
                compats();

                c.registerConfig(ModConfig.Type.SERVER, BUILDER.build());
        }

        private static void misc() {
                BUILDER.comment("Misc").push("entry_misc");

                BUILDER.comment("Hello player, DevDyna is here !");
                BUILDER.comment("If you're wondering that this ConfigKeys part");
                BUILDER.comment("is used as joke , you are right...");
                BUILDER.comment("Anyway , can I be of help to you ?")
                                .define("answer", false);

                ENABLE_ALL_JEI_FUELS = BUILDER
                                .comment("Include any fuel item to Generator JEI category")
                                .define("include_any_jei_fuels", true);

                DISABLE_FUEL_JEI = BUILDER
                                .comment("Disable Fuel JEI categories when Just Tiered Generators is installed")
                                .define("disable_jei_fuels", true);

                GOO_CONVERSION_PARTICLES_COUNT = BUILDER
                                .comment("Number of particles that any goo will produce on conversion success")
                                .comment("This use mixin , default JDT value is 100 but when boosted can be a lag-client machine!")
                                .defineInRange("goo_particles", 12, 1, Integer.MAX_VALUE);

                UNSTABLE_TIME_CRYSTAL_TOOLTIPS = BUILDER
                                .comment("Define the pool of strings that will show as tooltip below Void Crystal")
                                .defineList(
                                                List.of("void_crystal_tooltips"),
                                                () -> List.of(
                                                                "Unstable Stability",
                                                                "This is time",
                                                                "Fragment of reality",
                                                                "The paradox must grow",
                                                                "Is the time a lie?",
                                                                "There is a paradox on your timeline",
                                                                "Time to collapse",
                                                                "Time is relative",
                                                                "Its time to collapse",
                                                                "You collapse me round",
                                                                "Press T to collapse",
                                                                "Paradox mentioned",
                                                                "Never gone collapse up",
                                                                "Better with Time"),
                                                () -> "",
                                                o -> o instanceof String);

                BUILDER.pop();
        }

        private static void blocks() {
                BUILDER.comment("Blocks").push("entry_blocks");
                BUILDER.comment(StringUtil.nameCapitalized(Blocks.PhaseBox));

                PHASE_BOX_WRENCHABLE = BUILDER
                                .comment("Require any wrench to change Phase Box state intend of nothing")
                                .define(Blocks.PhaseBox + ConfigKeys.Values.WRENCH, false);

                BUILDER.comment(StringUtil.nameCapitalized(Blocks.FerricoreClock));

                FERRICORE_CLOCK_WRENCHABLE = BUILDER
                                .comment("Require any wrench to change Ferricore Clock face state intend of nothing")
                                .define(Blocks.FerricoreClock + ConfigKeys.Values.WRENCH, false);

                BUILDER.comment(StringUtil.nameCapitalized(Blocks.Stabilizer));

                STABILIZER_FE_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.FE_MAX)
                                .defineInRange(Blocks.Stabilizer + ConfigKeys.Values.FE_MAX, 100000, 1,
                                                Integer.MAX_VALUE);
                STABILIZER_FE_COST = BUILDER
                                .comment(ConfigKeys.Display.FE_RATE)
                                .defineInRange(Blocks.Stabilizer + ConfigKeys.Values.FE_RATE, 1000, 1,
                                                Integer.MAX_VALUE);

                STABILIZER_MB_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.MB_MAX)
                                .defineInRange(Blocks.Stabilizer + ConfigKeys.Values.MB_MAX, 1000, 1,
                                                Integer.MAX_VALUE);
                STABILIZER_MB_COST = BUILDER
                                .comment(ConfigKeys.Display.MB_RATE)
                                .defineInRange(Blocks.Stabilizer + ConfigKeys.Values.MB_RATE, 10, 1,
                                                Integer.MAX_VALUE);

                STABILIZER_TOGGLE_SOUND = BUILDER
                                .comment("Enable/Disable sound")
                                .define(Blocks.Stabilizer + ConfigKeys.Values.SOUND, true);

                BUILDER.comment(StringUtil.nameCapitalized(Blocks.Ticker.Simple));

                SIMPLE_TICKER_FE_CAPACITY = BUILDER
                                .comment(Blocks.Ticker.Simple + ConfigKeys.Display.FE_MAX)
                                .defineInRange(Blocks.Ticker.Simple + ConfigKeys.Values.FE_MAX, 10_000, 1,
                                                Integer.MAX_VALUE);
                SIMPLE_TICKER_FE_RATE = BUILDER
                                .comment(Blocks.Ticker.Simple + ConfigKeys.Display.FE_RATE)
                                .defineInRange(Blocks.Ticker.Simple + ConfigKeys.Values.FE_RATE, 100, 1,
                                                Integer.MAX_VALUE);
                SIMPLE_TICKER_MB_CAPACITY = BUILDER
                                .comment(Blocks.Ticker.Simple + ConfigKeys.Display.MB_MAX)
                                .defineInRange(Blocks.Ticker.Simple + ConfigKeys.Values.MB_MAX, 10_000, 1,
                                                Integer.MAX_VALUE);
                SIMPLE_TICKER_MB_RATE = BUILDER
                                .comment(Blocks.Ticker.Simple + ConfigKeys.Display.MB_RATE)
                                .defineInRange(Blocks.Ticker.Simple + ConfigKeys.Values.MB_RATE, 10, 1,
                                                Integer.MAX_VALUE);

                SIMPLE_TICKER_TICK_RATE = BUILDER
                                .comment(Blocks.Ticker.Simple + " tick rate")
                                .defineInRange(Blocks.Ticker.Simple + "_tick_rate", 16, 1, Integer.MAX_VALUE);

                SIMPLE_TICKER_TICK_LOCK = BUILDER.comment(Blocks.Ticker.Simple + " disable tick scrolling")
                                .define(Blocks.Ticker.Simple + "_locked", true);

                BUILDER.comment(StringUtil.nameCapitalized(Blocks.Ticker.Advanced));

                ADVANCED_TICKER_FE_CAPACITY = BUILDER
                                .comment(Blocks.Ticker.Advanced + ConfigKeys.Display.FE_MAX)
                                .defineInRange(Blocks.Ticker.Advanced + ConfigKeys.Values.FE_MAX, 1_000_000, 1,
                                                Integer.MAX_VALUE);
                ADVANCED_TICKER_FE_RATE = BUILDER
                                .comment(Blocks.Ticker.Advanced + ConfigKeys.Display.FE_RATE)
                                .defineInRange(Blocks.Ticker.Advanced + ConfigKeys.Values.FE_RATE, 1_000, 1,
                                                Integer.MAX_VALUE);
                ADVANCED_TICKER_MB_CAPACITY = BUILDER
                                .comment(Blocks.Ticker.Advanced + ConfigKeys.Display.MB_MAX)
                                .defineInRange(Blocks.Ticker.Advanced + ConfigKeys.Values.MB_MAX, 1_000_000, 1,
                                                Integer.MAX_VALUE);
                ADVANCED_TICKER_MB_RATE = BUILDER
                                .comment(Blocks.Ticker.Advanced + ConfigKeys.Display.MB_RATE)
                                .defineInRange(Blocks.Ticker.Advanced + ConfigKeys.Values.MB_RATE, 10, 1,
                                                Integer.MAX_VALUE);

                ADVANCED_TICKER_TICK_RATE = BUILDER
                                .comment(Blocks.Ticker.Advanced + " max tick limit")
                                .defineInRange(Blocks.Ticker.Advanced + "_max_tick_limit", 1200, 1, Integer.MAX_VALUE);

                ADVANCED_TICKER_TICK_LOCK = BUILDER.comment(Blocks.Ticker.Advanced + " disable tick scrolling")
                                .define(Blocks.Ticker.Advanced + "_locked", false);

                BUILDER.comment(StringUtil.nameCapitalized(Blocks.BlackHole));

                BLACKHOLE_KEEP_STORAGE = BUILDER.comment("Keep stored stuff when redstone disable it")
                                .define(Blocks.BlackHole + "_keep_content", true);
                BLACKHOLE_FE_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.FE_MAX)
                                .defineInRange(Blocks.BlackHole + ConfigKeys.Values.FE_MAX, Integer.MAX_VALUE, 1,
                                                Integer.MAX_VALUE);
                BLACKHOLE_FE_COST = BUILDER
                                .comment(ConfigKeys.Display.FE_RATE)
                                .defineInRange(Blocks.BlackHole + ConfigKeys.Values.FE_RATE, Integer.MAX_VALUE, 1,
                                                Integer.MAX_VALUE);
                BLACKHOLE_MB_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.MB_MAX)
                                .defineInRange(Blocks.BlackHole + ConfigKeys.Values.MB_MAX, Integer.MAX_VALUE, 1,
                                                Integer.MAX_VALUE);
                BLACKHOLE_MB_COST = BUILDER
                                .comment(ConfigKeys.Display.MB_RATE)
                                .defineInRange(Blocks.BlackHole + ConfigKeys.Values.MB_RATE, Integer.MAX_VALUE, 1,
                                                Integer.MAX_VALUE);

                BUILDER.comment(StringUtil.nameCapitalized(Blocks.AdvancedEnergyTransmitter));

                ADV_ENERGY_TRANSMITTER_FE_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.FE_MAX)
                                .defineInRange(Blocks.AdvancedEnergyTransmitter + ConfigKeys.Values.FE_MAX,
                                                10_000_000, 1, Integer.MAX_VALUE);

                ADV_ENERGY_TRANSMITTER_FE_RATE = BUILDER
                                .comment(ConfigKeys.Display.FE_RATE)
                                .defineInRange(Blocks.AdvancedEnergyTransmitter + ConfigKeys.Values.FE_RATE, 100_000, 1,
                                                Integer.MAX_VALUE);

                ADV_ENERGY_TRANSMITTER_MB_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.MB_MAX)
                                .defineInRange(Blocks.AdvancedEnergyTransmitter + ConfigKeys.Values.MB_MAX, 10_000, 1,
                                                Integer.MAX_VALUE);

                ADV_ENERGY_TRANSMITTER_MB_COST = BUILDER
                                .comment(ConfigKeys.Display.MB_RATE)
                                .defineInRange(Blocks.AdvancedEnergyTransmitter + ConfigKeys.Values.MB_RATE, 10, 1,
                                                Integer.MAX_VALUE);

                ADV_ENERGY_TRANSMITTER_LOSS = BUILDER
                                .comment("Energy loss")
                                .defineInRange(Blocks.AdvancedEnergyTransmitter + "_energy_loss", 0.1, 0.0,
                                                Integer.MAX_VALUE);

                ADV_ENERGY_TRANSMITTER_TICK_RATE = BUILDER
                                .comment("Tick rate")
                                .defineInRange(Blocks.AdvancedEnergyTransmitter + "_tick_rate", 10, 1,
                                                Integer.MAX_VALUE);

                BUILDER.pop();
        }

        private static void goo() {
                BUILDER.comment(StringUtil.nameCapitalized(Constants.GooType)).push("entry_goo");
                BUILDER.comment(StringUtil.nameCapitalized(Goo.Creative));

                GOO_CREATIVE_SOUND_TOGGLE_STATE = BUILDER.comment("Enable/Disable sound on goo state change")
                                .define(Goo.Creative + "_sound_on_change_state", true);
                GOO_CREATIVE_TIER = BUILDER
                                .comment("Tier of goo")
                                .defineInRange(Goo.Creative + ConfigKeys.Values.TIER, Integer.MAX_VALUE, 1,
                                                Integer.MAX_VALUE);
                GOO_CREATIVE_COUNTER_REDUCER = BUILDER
                                .comment("Counter Reducer of goo")
                                .defineInRange(Goo.Creative + ConfigKeys.Values.REDUCER, Integer.MAX_VALUE, 1,
                                                Integer.MAX_VALUE);
                GOO_CREATIVE_SOUND_RECIPE = BUILDER.comment("Enable/Disable sound on goo recipe execution")
                                .define(Goo.Creative + "_sound_on_execution_recipe", true);

                BUILDER.comment("Generic FE Goo powered");

                GOO_FEGOO_FE_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.FE_MAX)
                                .defineInRange(ConfigKeys.Values.G_FEGOO + ConfigKeys.Values.FE_MAX, 10000, 1,
                                                Integer.MAX_VALUE);
                GOO_FEGOO_FE_RATE = BUILDER
                                .comment(ConfigKeys.Display.FE_RATE)
                                .defineInRange(ConfigKeys.Values.G_FEGOO + ConfigKeys.Values.FE_RATE, 100, 1,
                                                Integer.MAX_VALUE);
                GOO_FEGOO_FE_CAPACITY_MULTIPLY = BUILDER.comment("Enable/Disable tier change capacity")
                                .define(ConfigKeys.Values.G_FEGOO + "_tier_multiply_energy_capacity", true);
                GOO_FEGOO_FE_RATE_MULTIPLY = BUILDER.comment("Enable/Disable tier change fe cost")
                                .define(ConfigKeys.Values.G_FEGOO + "_tier_multiply_energy_cost", true);
                GOO_FEGOO_SOUND_RECIPE = BUILDER.comment("Enable/Disable sound on goo recipe execution")
                                .define(ConfigKeys.Values.G_FEGOO + "_sound_on_execution_recipe", true);
                GOO_FEGOO_SOUND_EXTRA = BUILDER.comment("Enable/Disable sound on goo recipe execution randomly")
                                .define(ConfigKeys.Values.G_FEGOO + "_extra_sound_on_execution", true);

                BUILDER.comment(StringUtil.nameCapitalized(Goo.T1));

                GOO_T1_TIER = BUILDER
                                .comment("Tier of goo")
                                .defineInRange(Goo.T1 + ConfigKeys.Values.TIER, 1, 1, Integer.MAX_VALUE);
                GOO_T1_COUNTER_REDUCER = BUILDER
                                .comment("Counter Reducer of goo")
                                .defineInRange(Goo.T1 + ConfigKeys.Values.REDUCER, 15, 1, Integer.MAX_VALUE);

                BUILDER.comment(StringUtil.nameCapitalized(Goo.T2));

                GOO_T2_TIER = BUILDER
                                .comment("Tier of goo")
                                .defineInRange(Goo.T2 + ConfigKeys.Values.TIER, 2, 1, Integer.MAX_VALUE);
                GOO_T2_COUNTER_REDUCER = BUILDER
                                .comment("Counter Reducer of goo")
                                .defineInRange(Goo.T2 + ConfigKeys.Values.REDUCER, 15, 1, Integer.MAX_VALUE);

                BUILDER.comment(StringUtil.nameCapitalized(Goo.T3));

                GOO_T3_TIER = BUILDER
                                .comment("Tier of goo")
                                .defineInRange(Goo.T3 + ConfigKeys.Values.TIER, 3, 1, Integer.MAX_VALUE);
                GOO_T3_COUNTER_REDUCER = BUILDER
                                .comment("Counter Reducer of goo")
                                .defineInRange(Goo.T3 + ConfigKeys.Values.REDUCER, 15, 1, Integer.MAX_VALUE);

                BUILDER.comment(StringUtil.nameCapitalized(Goo.T4));

                GOO_T4_TIER = BUILDER
                                .comment("Tier of goo")
                                .defineInRange(Goo.T4 + ConfigKeys.Values.TIER, 4, 1, Integer.MAX_VALUE);
                GOO_T4_COUNTER_REDUCER = BUILDER
                                .comment("Counter Reducer of goo")
                                .defineInRange(Goo.T4 + ConfigKeys.Values.REDUCER, 15, 1, Integer.MAX_VALUE);

                BUILDER.pop();
        }

        private static void solar_panel() {
                BUILDER.comment(StringUtil.nameCapitalized(Constants.SolarPanelType))
                                .push("entry_solar_panels");
                BUILDER.comment(StringUtil.nameCapitalized(SolarPanel.t1));

                SOLARPANEL_FERRICORE_FE_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.FE_MAX)
                                .defineInRange(SolarPanel.t1 + ConfigKeys.Values.FE_MAX, 100000, 1, Integer.MAX_VALUE);
                SOLARPANEL_FERRICORE_FE_RATE = BUILDER
                                .comment(ConfigKeys.Display.FE_RATE)
                                .defineInRange(SolarPanel.t1 + ConfigKeys.Values.FE_RATE, 240, 1, Integer.MAX_VALUE);
                SOLARPANEL_FERRICORE_ENABLE_YLEVEL = BUILDER
                                .comment(ConfigKeys.Display.YLEVEL)
                                .define(SolarPanel.t1 + ConfigKeys.Values.YLEVEL, false);
                SOLARPANEL_FERRICORE_ENABLE_SPAM = BUILDER
                                .comment(ConfigKeys.Display.SPAM)
                                .define(SolarPanel.t1 + ConfigKeys.Values.SPAM, false);
                SOLARPANEL_FERRICORE_ENABLE_SKY = BUILDER
                                .comment(ConfigKeys.Display.SKY)
                                .define(SolarPanel.t1 + ConfigKeys.Values.SKY, true);
                SOLARPANEL_FERRICORE_ENABLE_DAYTIME = BUILDER
                                .comment(ConfigKeys.Display.DAY)
                                .define(SolarPanel.t1 + ConfigKeys.Values.DAY, true);
                SOLARPANEL_FERRICORE_BIOMES = BUILDER
                                .comment(ConfigKeys.Display.BIOMES)
                                .define(SolarPanel.t1 + ConfigKeys.Values.BIOMES, true);

                BUILDER.comment(StringUtil.nameCapitalized(SolarPanel.t2));

                SOLARPANEL_BLAZEGOLD_FE_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.FE_MAX)
                                .defineInRange(SolarPanel.t2 + ConfigKeys.Values.FE_MAX, 100000, 1, Integer.MAX_VALUE);
                SOLARPANEL_BLAZEGOLD_FE_RATE = BUILDER
                                .comment(ConfigKeys.Display.FE_RATE)
                                .defineInRange(SolarPanel.t2 + ConfigKeys.Values.FE_RATE, 960, 1, Integer.MAX_VALUE);
                SOLARPANEL_BLAZEGOLD_ENABLE_YLEVEL = BUILDER
                                .comment(ConfigKeys.Display.YLEVEL)
                                .define(SolarPanel.t2 + ConfigKeys.Values.YLEVEL, false);
                SOLARPANEL_BLAZEGOLD_ENABLE_SPAM = BUILDER
                                .comment(ConfigKeys.Display.SPAM)
                                .define(SolarPanel.t2 + ConfigKeys.Values.SPAM, false);
                SOLARPANEL_BLAZEGOLD_ENABLE_SKY = BUILDER
                                .comment(ConfigKeys.Display.SKY)
                                .define(SolarPanel.t2 + ConfigKeys.Values.SKY, false);
                SOLARPANEL_BLAZEGOLD_ENABLE_DAYTIME = BUILDER
                                .comment(ConfigKeys.Display.DAY)
                                .define(SolarPanel.t2 + ConfigKeys.Values.DAY, false);
                SOLARPANEL_BLAZEGOLD_BIOMES = BUILDER
                                .comment(ConfigKeys.Display.BIOMES)
                                .define(SolarPanel.t2 + ConfigKeys.Values.BIOMES, true);

                BUILDER.comment(StringUtil.nameCapitalized(SolarPanel.t3));

                SOLARPANEL_CELESTIGEM_FE_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.FE_MAX)
                                .defineInRange(SolarPanel.t3 + ConfigKeys.Values.FE_MAX, 1000000, 1, Integer.MAX_VALUE);
                SOLARPANEL_CELESTIGEM_FE_RATE = BUILDER
                                .comment(ConfigKeys.Display.FE_RATE)
                                .defineInRange(SolarPanel.t3 + ConfigKeys.Values.FE_RATE, 3840, 1, Integer.MAX_VALUE);
                SOLARPANEL_CELESTIGEM_ENABLE_YLEVEL = BUILDER
                                .comment(ConfigKeys.Display.YLEVEL)
                                .define(SolarPanel.t3 + ConfigKeys.Values.YLEVEL, false);
                SOLARPANEL_CELESTIGEM_ENABLE_SPAM = BUILDER
                                .comment(ConfigKeys.Display.SPAM)
                                .define(SolarPanel.t3 + ConfigKeys.Values.SPAM, true);
                SOLARPANEL_CELESTIGEM_ENABLE_SKY = BUILDER
                                .comment(ConfigKeys.Display.SKY)
                                .define(SolarPanel.t3 + ConfigKeys.Values.SKY, true);
                SOLARPANEL_CELESTIGEM_ENABLE_DAYTIME = BUILDER
                                .comment(ConfigKeys.Display.DAY)
                                .define(SolarPanel.t3 + ConfigKeys.Values.DAY, false);
                SOLARPANEL_CELESTIGEM_BIOMES = BUILDER
                                .comment(ConfigKeys.Display.BIOMES)
                                .define(SolarPanel.t3 + ConfigKeys.Values.BIOMES, false);

                BUILDER.comment(StringUtil.nameCapitalized(SolarPanel.t4));

                SOLARPANEL_ECLIPSEALLOY_FE_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.FE_MAX)
                                .defineInRange(SolarPanel.t4 + ConfigKeys.Values.FE_MAX, 1000000, 1, Integer.MAX_VALUE);
                SOLARPANEL_ECLIPSEALLOY_FE_RATE = BUILDER
                                .comment(ConfigKeys.Display.FE_RATE)
                                .defineInRange(SolarPanel.t4 + ConfigKeys.Values.FE_RATE, 11520, 1, Integer.MAX_VALUE);
                SOLARPANEL_ECLIPSEALLOY_ENABLE_YLEVEL = BUILDER
                                .comment(ConfigKeys.Display.YLEVEL)
                                .define(SolarPanel.t4 + ConfigKeys.Values.YLEVEL, true);
                SOLARPANEL_ECLIPSEALLOY_ENABLE_SPAM = BUILDER
                                .comment(ConfigKeys.Display.SPAM)
                                .define(SolarPanel.t4 + ConfigKeys.Values.SPAM, true);
                SOLARPANEL_ECLIPSEALLOY_ENABLE_SKY = BUILDER
                                .comment(ConfigKeys.Display.SKY)
                                .define(SolarPanel.t4 + ConfigKeys.Values.SKY, false);
                SOLARPANEL_ECLIPSEALLOY_ENABLE_DAYTIME = BUILDER
                                .comment(ConfigKeys.Display.DAY)
                                .define(SolarPanel.t4 + ConfigKeys.Values.DAY, false);
                SOLARPANEL_ECLIPSEALLOY_BIOMES = BUILDER
                                .comment(ConfigKeys.Display.BIOMES)
                                .define(SolarPanel.t4 + ConfigKeys.Values.BIOMES, false);

                BUILDER.pop();
        }

        private static void anvil() {
                BUILDER.comment(StringUtil.nameCapitalized(Constants.AnvilType)).push("entry_anvils");

                ANVILS_SOUND_EVENT = BUILDER
                                .comment("Enable/Disable the entire sound event of all anvils on item repair")
                                .define(Constants.AnvilType + ConfigKeys.Values.SOUND, true);

                BUILDER.comment(StringUtil.nameCapitalized(Anvils.t1));

                ANVIL_FERRICORE_SOUND_EVENT = BUILDER
                                .comment("Enable/Disable sound event on item repair")
                                .define(Anvils.t1 + ConfigKeys.Values.SOUND, true);

                ANVIL_FERRICORE_IGNORE_DELAY = bool("Enable/Disable no tick delay between item durability application",
                                Anvils.t1 + "_ignore_delay");

                BUILDER.comment(StringUtil.nameCapitalized(Anvils.t2));

                ANVILS_BLAZEGOLD_MB_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.MB_MAX)
                                .defineInRange(Anvils.t2 + ConfigKeys.Values.MB_MAX, 10000, 1, Integer.MAX_VALUE);

                ANVIL_BLAZEGOLD_IGNORE_DELAY = bool("Enable/Disable no tick delay between item durability application",
                                Anvils.t2 + "_ignore_delay");

                ANVIL_BLAZEGOLD_SOUND_EVENT = BUILDER
                                .comment("Enable/Disable sound event on item repair")
                                .define(Anvils.t2 + ConfigKeys.Values.SOUND, true);

                BUILDER.comment(StringUtil.nameCapitalized(Anvils.t3));

                ANVIL_CELESTIGEM_IGNORE_DELAY = bool("Enable/Disable no tick delay between item durability application",
                                Anvils.t3 + "_ignore_delay");

                ANVILS_CELESTIGEM_FE_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.FE_MAX)
                                .defineInRange(Anvils.t3 + ConfigKeys.Values.FE_MAX, 10000, 1, Integer.MAX_VALUE);

                ANVILS_CELESTIGEM_FE_RATE = BUILDER
                                .comment(ConfigKeys.Display.FE_RATE)
                                .defineInRange(Anvils.t3 + ConfigKeys.Values.FE_RATE, 100, 1, Integer.MAX_VALUE);

                ANVIL_CELESTIGEM_SOUND_EVENT = BUILDER
                                .comment("Enable/Disable sound event on item repair")
                                .define(Anvils.t3 + ConfigKeys.Values.SOUND, true);

                BUILDER.comment(StringUtil.nameCapitalized(Anvils.t4));

                ANVILS_ECLIPSEALLOY_MB_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.MB_MAX)
                                .defineInRange(Anvils.t4 + ConfigKeys.Values.MB_MAX, 10000, 1, Integer.MAX_VALUE);

                ANVIL_ECLIPSEALLOY_SOUND_EVENT = BUILDER
                                .comment("Enable/Disable sound event on item repair")
                                .define(Anvils.t4 + ConfigKeys.Values.SOUND, true);

                ANVIL_ECLIPSEALLOY_IGNORE_DELAY = bool(
                                "Enable/Disable no tick delay between item durability application",
                                Anvils.t4 + "_ignore_delay");

                BUILDER.pop();
        }

        private static void wands() {
                BUILDER.comment(StringUtil.nameCapitalized("wands")).push("entry_wands");

                PICKER_WAND_FAKE_PLAYER_ALLOWED = BUILDER
                                .comment("Picker Wand support Fake Players")
                                .define(Wands.Picker + "_allow_fakeplayer", false);

                SWAPPER_FAKE_PLAYER_ALLOWED = BUILDER
                                .comment("Swapper Wand support Fake Players")
                                .define(Wands.Swapper + "_allow_fakeplayer", false);

                ADVANCED_TIME_WAND_FAKE_PLAYER_ALLOWED = BUILDER
                                .comment("Advanced Time Wand support Fake Players")
                                .define(Wands.AdvancedTime + "_allow_fakeplayer", true);

                ADVANCED_TIME_WAND_MB_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.MB_MAX)
                                .defineInRange(Wands.AdvancedTime + ConfigKeys.Values.MB_MAX, 800_000, 1,
                                                Integer.MAX_VALUE);

                ADVANCED_TIME_WAND_FE_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.FE_MAX)
                                .defineInRange(Wands.AdvancedTime + ConfigKeys.Values.FE_MAX, 10_000_000, 1,
                                                Integer.MAX_VALUE);

                ADVANCED_TIME_WAND_NORMAL_MODE = BUILDER.comment(
                                "Mode NORMAL [1|2|4|8]")
                                .define(Wands.AdvancedTime + "_mode_normal", 1,
                                                (value) -> validateADW("_mode_normal", value));

                ADVANCED_TIME_WAND_X2_MODE = BUILDER.comment(
                                "Mode X2 [1|2|4|8]").define(Wands.AdvancedTime + "_mode_x2", 2,
                                                (value) -> validateADW("_mode_x2", value));

                ADVANCED_TIME_WAND_X4_MODE = BUILDER.comment(
                                "Mode X4 [1|2|4|8]").define(Wands.AdvancedTime + "_mode_x4", 4,
                                                (value) -> validateADW("_mode_x4", value));

                ADVANCED_TIME_WAND_MAX_MODE = BUILDER.comment(
                                "Mode MAX [1|2|4|8]").define(Wands.AdvancedTime + "_mode_max", 8,
                                                (value) -> validateADW("_mode_max", value));

                ADVANCED_TIME_WAND_MAX_MULTIPLIER = BUILDER.comment(
                                "Max speed applicable with Advanced Time Wand\n It can disable other wand-modes when below 256\n This value should be a power of two")
                                .define(Wands.AdvancedTime + "_max_multiplier", 256,
                                                (value) -> maxADW(value));

                LIGHT_WAND_ENTITY_GLOWING = BUILDER
                                .comment("Light Wands can be used to apply Glowing effect")
                                .define(Wands.Light + "_glowing", true);
                LIGHT_WAND_PLACING = BUILDER
                                .comment("Light Wands can place Light Blocks")
                                .define(Wands.Light + "_placing", true);
                LIGHT_WAND_SOUND = BUILDER
                                .comment("Enable/Disable sound event")
                                .define(Wands.Light + "_sound", true);
                LIGHT_WAND_CHANGE = BUILDER
                                .comment("Light wands can modify light level")
                                .define(Wands.Light + "_light_level_change", true);
                FAKEPLAYER_LIGHT_WAND = BUILDER
                                .comment("Light Wands support Fake Players")
                                .define(Wands.Light + "_allow_fakeplayer", true);

                ADVANCED_LIGHT_WAND_FE_CAPACITY = BUILDER
                                .comment(ConfigKeys.Display.FE_MAX)
                                .defineInRange(Wands.Light + ConfigKeys.Values.FE_MAX, 10000, 1, Integer.MAX_VALUE);

                ADVANCED_LIGHT_WAND_FE_COST = BUILDER
                                .comment(ConfigKeys.Display.FE_RATE)
                                .defineInRange(Wands.Light + ConfigKeys.Values.FE_RATE, 100, 1, Integer.MAX_VALUE);

                LIGHT_WAND_GLOWING_DURATION = BUILDER
                                .comment("Glowing duration \n 20 -> 1 second")
                                .defineInRange(Wands.Light + "_glowing_duration", 200, 1, Integer.MAX_VALUE);

                ADVANCED_LIGHT_WAND_GLOWING_DURATION = BUILDER
                                .comment("Glowing duration \n 20 -> 1 second")
                                .defineInRange(Wands.AdvancedLight + "_glowing_duration", 800, 1, Integer.MAX_VALUE);

                LIGHT_BLOCK_PARTICLES = BUILDER
                                .comment("Light Wand Blocks emit particles")
                                .define(Wands.Light + "_block_particles", true);

                BUILDER.pop();

        }

        private static void compats() {

                BUILDER.comment("Chisel 3 Compat (Server)").push("server_chisels");

                CELESTIGEM_CHISEL_FE_CAPACITY = BUILDER
                                .comment("Celestigem Chisel " + ConfigKeys.Display.FE_MAX)
                                .defineInRange(Tiers.celestigem + "_chisel" + ConfigKeys.Values.FE_MAX, 1000, 1,
                                                Integer.MAX_VALUE);

                CELESTIGEM_CHISEL_FE_COST = BUILDER
                                .comment("Celestigem Chisel " + ConfigKeys.Display.FE_RATE)
                                .defineInRange(Tiers.celestigem + "_chisel" + ConfigKeys.Values.FE_RATE, 1, 1,
                                                Integer.MAX_VALUE);

                ECLIPSE_ALLOY_CHISEL_FE_CAPACITY = BUILDER
                                .comment("Eclipse Alloy Chisel " + ConfigKeys.Display.FE_MAX)
                                .defineInRange(Tiers.eclipsealloy + "_chisel" + ConfigKeys.Values.FE_MAX, 10000, 1,
                                                Integer.MAX_VALUE);

                ECLIPSE_ALLOY_CHISEL_FE_COST = BUILDER
                                .comment("Eclipse Alloy Chisel " + ConfigKeys.Display.FE_RATE)
                                .defineInRange(Tiers.eclipsealloy + "_chisel" + ConfigKeys.Values.FE_RATE, 10, 1,
                                                Integer.MAX_VALUE);

                BUILDER.pop();
        }

        private static BooleanValue bool(String c, String k, boolean b) {
                return BUILDER
                                .comment(c)
                                .define(k, b);
        }

        /**
         * default = false
         */
        private static BooleanValue bool(String c, String k) {
                return bool(c, k, false);
        }

        private static IntValue number(String c, String k, int d, int min, int max) {
                return BUILDER
                                .comment(c)
                                .defineInRange(k, d, (d < min ? d : min), (d > max ? d : max));
        }

        private static DoubleValue numberFloat(String c, String k, double d, double min, double max) {
                return BUILDER
                                .comment(c)
                                .defineInRange(k, d, (d < min ? d : min), (d > max ? d : max));
        }

        /**
         * min = 0<br/>
         * <br/>
         * max = Double.MAX_VALUE
         */

        @SuppressWarnings("unused")
        private static DoubleValue numberFloat(String c, String k, double d) {
                return numberFloat(c, k, d, 0, Integer.MAX_VALUE);
        }

        /**
         * max = Double.MAX_VALUE
         */
        @SuppressWarnings("unused")
        private static DoubleValue numberFloat(String c, String k, double d, double min) {
                return numberFloat(c, k, d, min, Integer.MAX_VALUE);
        }

        /**
         * min = 1<br/>
         * <br/>
         * max = Integer.MAX_VALUE
         */
        @SuppressWarnings("unused")
        private static IntValue number(String c, String k, int d) {
                return number(c, k, d, 1, Integer.MAX_VALUE);
        }

        /**
         * max = Integer.MAX_VALUE
         */
        @SuppressWarnings("unused")
        private static IntValue number(String c, String k, int d, int min) {
                return number(c, k, d, min, Integer.MAX_VALUE);
        }

        protected class decor {
                protected static void complex(String s) {
                        BUILDER.comment(StringUtil.nameCapitalized(s));
                }

                protected static void simple(String s) {
                        BUILDER.comment(s);
                }
        }

        private static Logger LOGGER = LogUtils.getLogger();
        private static List<Integer> validStages = List.of(1, 2, 4, 8);

        private static boolean validateADW(String type, Object value) {
                if (value == null) {
                        LOGGER.warn(Wands.AdvancedTime + type + " is null");
                        return false;
                }
                var result = validStages.contains((int) value);

                if (!result)
                        LOGGER.error("Invalid " + Wands.AdvancedTime + type + ", must be 1 , 2 , 4 or 8");

                return result;
        }

        private static boolean maxADW(Object value) {

                if (value == null) {
                        LOGGER.warn(Wands.AdvancedTime + "_max_multiplier is null");
                        return false;
                }

                boolean result = (Integer) value > 2 && ((Integer) value & ((Integer) value - 1)) == 0;
                if (!result)
                        LOGGER.error("Invalid " + Wands.AdvancedTime + "_max_multiplier , must be >= 2 and power of 2");

                return result;

        }

}