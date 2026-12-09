package com.devdyna.justdynathings.registry.builders.solar;

import java.util.HashMap;
import java.util.Map;

import com.devdyna.justdynathings.api.aspects.EnergyCharger;
import com.devdyna.justdynathings.api.aspects.EnergyGenerator;
import com.devdyna.justdynathings.registry.types.zBiomeTags;
import com.devdyna.justdynathings.registry.types.zProperties;
import com.devdyna.justdynathings.utils.Actions;
import com.devdyna.justdynathings.utils.LevelUtil;
import com.direwolf20.justdirethings.common.blockentities.basebe.BaseMachineBE;
import com.direwolf20.justdirethings.common.blockentities.basebe.PoweredMachineContainerData;
import com.direwolf20.justdirethings.common.blockentities.basebe.RedstoneControlledBE;
import com.direwolf20.justdirethings.common.capabilities.MachineEnergyStorage;
import com.direwolf20.justdirethings.setup.Registration;
import com.direwolf20.justdirethings.util.interfacehelpers.RedstoneControlData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.TagKey;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.BlockCapabilityCache;
import net.neoforged.neoforge.energy.IEnergyStorage;

@SuppressWarnings("null")
public class SolarBaseBE extends BaseMachineBE implements EnergyGenerator, RedstoneControlledBE, EnergyCharger {

    public RedstoneControlData redstoneControlData = new RedstoneControlData();
    public final PoweredMachineContainerData poweredMachineData = new PoweredMachineContainerData(this);
    private final Map<Direction, BlockCapabilityCache<IEnergyStorage, Direction>> cache = new HashMap<>();

    public SolarBaseBE(BlockEntityType<?> t, BlockPos p, BlockState b) {
        super(t, p, b);
        MACHINE_SLOTS = 1;

    }

    public SolarBaseBE(BlockPos p, BlockState b) {
        this(null, p, b);
    }

    @Override
    public void tickServer() {
        super.tickServer();
        updateBlock();
        if (isActiveRedstone() && getBlockState().getValue(zProperties.ACTIVE).booleanValue()) {
            increaseFEWhenPossible(calculateFE());
        }
        if (canExtractFE())
            Actions.providePowerAdjacent(level, getBlockPos(), cache, calculateFE(),
                    Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST, Direction.DOWN);

        if (isActiveRedstone() && canExtractFE())
            chargeFEtoItemStack(level, getBlockPos(), getMachineHandler(), getEnergyStorage());

    }

    public void updateBlock() {
        if (getBlockState().getValue(zProperties.ACTIVE) != canGenerateWhen())
            level.setBlockAndUpdate(getBlockPos(), getBlockState().setValue(zProperties.ACTIVE,
                    canGenerateWhen()));
    }

    /**
     * DONT use to set FE gen
     */
    @Override
    public int getStandardEnergyCost() {
        return 0;
    }

    @Override
    public int getMaxEnergy() {
        return 0;
    }

    @Override
    public ContainerData getContainerData() {
        return poweredMachineData;
    }

    @Override
    public MachineEnergyStorage getEnergyStorage() {
        return getData(Registration.ENERGYSTORAGE_GENERATORS);
    }

    @Override
    public BlockEntity getBlockEntity() {
        return this;
    }

    @Override
    public RedstoneControlData getRedstoneControlData() {
        return redstoneControlData;
    }

    private int calculateFE() {
        float multiplier = 1f;

        if (enableMultiPopulator()) {
            int blocks = 1;

            for (var d : Direction.Plane.HORIZONTAL)
                if (level.getBlockState(getBlockPos().relative(d)).is(getBlockState().getBlock()))
                    blocks++;

            multiplier *= 1 + (blocks / Direction.Plane.HORIZONTAL.length());
        }

        if (enableMultiYLevel()) {

            int min = level.getMinBuildHeight();
            int max = level.getMaxBuildHeight() - 1;

            int y = getBlockPos().getY();

            float middle = (min + max) / 2.0f;

            multiplier *= 0.05f + (1.0f - 0.05f)
                    * (1.0f - Math.max((1.0f - (((y - middle) / (max - min)) * ((y - middle) / (max - min)) * 4)), 0));
        }

        return (int) (FErate() * multiplier);
    }

    public int FErate() {
        return 0;
    }

    private boolean canGenerateWhen() {
        var result = true;
        if (enableCleanSky())
            result &= canSeeSky();

        if (isGoodBiome() && enableDayTimeOnly())
            result &= isDayTime();

        var checkBiome = LevelUtil.isBiome(level, getBlockPos(), getBiomeTag());

        result &= isAllowBiome() ? checkBiome : !checkBiome;

        return result;
    }

    /**
     * More solar panels are placed around it -> more FE rate will generate
     */
    public boolean enableMultiPopulator() {
        return false;
    }

    /**
     * Y-level condition multiplier -> Y more higher/lower -> more FE rate will
     * generate
     */
    public boolean enableMultiYLevel() {
        return false;
    }

    private boolean canSeeSky() {
        return level.canSeeSkyFromBelowWater(getBlockPos().above())
                && level.getBlockState(getBlockPos().above()).isAir();
    }

    private boolean isDayTime() {
        return level.isDay();
    }

    public TagKey<Biome> getBiomeTag() {
        return null;
    }

    public boolean isAllowBiome() {
        return false;
    }

    public boolean enableCleanSky() {
        return true;
    }

    public boolean enableDayTimeOnly() {
        return true;
    }

    // this must be fix jamd and javd issues related to ferricore solar panels
    public boolean isGoodBiome() {
        return !LevelUtil.isBiome(level, getBlockPos(), zBiomeTags.SOLAR_PANEL_BIOME_IGNORE_DAYTIME);
    }

}
