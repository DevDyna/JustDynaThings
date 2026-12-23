package com.devdyna.justdynathings.init.builder.ferricore_clock;

import javax.annotation.Nullable;

import com.devdyna.cakesticklib.api.RandomUtil;
import com.devdyna.justdynathings.api.Actions;
import com.devdyna.justdynathings.config.ServerConfig;
import com.direwolf20.justdirethings.common.blocks.baseblocks.BaseMachineBlock;
import com.direwolf20.justdirethings.util.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

public class FerricoreClockBlock extends BaseMachineBlock {

    public static final BooleanProperty ACTIVE = BooleanProperty.create("active");

    public static final BooleanProperty DOWN = BlockStateProperties.DOWN;
    public static final BooleanProperty UP = BlockStateProperties.UP;
    public static final BooleanProperty NORTH = BlockStateProperties.NORTH;
    public static final BooleanProperty SOUTH = BlockStateProperties.SOUTH;
    public static final BooleanProperty WEST = BlockStateProperties.WEST;
    public static final BooleanProperty EAST = BlockStateProperties.EAST;

    public FerricoreClockBlock(Properties p) {
        super(p
                .requiresCorrectToolForDrops()
                .strength(2.0f).destroyTime(2.0f)
                .isRedstoneConductor(BaseMachineBlock::never)
                .sound(SoundType.COPPER_BULB));
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        var value = state.getValue(getPropByDir(hitResult.getDirection()));
        var item = player.getMainHandItem();

        if (player.isCrouching() &&
                (ServerConfig.FERRICORE_CLOCK_WRENCHABLE.get()
                        ? item.is(ModTags.Items.WRENCHES)
                        : true)) {
            this.openMenu(player, pos);
            return InteractionResult.SUCCESS;
        } else {
            level.setBlockAndUpdate(pos,
                    state.setValue(getPropByDir(hitResult.getDirection()),
                            !value.booleanValue()));

            applySound(level, player, pos, value);
            return InteractionResult.SUCCESS;
        }
    }

    /**
     * add sound events
     * 
     * @param pos
     */
    public void applySound(Level l, Player p, BlockPos pos, boolean state) {
        if (RandomUtil.rnd50(l))
            l.playSound(p, pos, state ? SoundEvents.COPPER_BULB_TURN_ON : SoundEvents.COPPER_BULB_TURN_OFF,
                    SoundSource.BLOCKS, l.getRandom().nextInt(50) + 1 * 0.01F,
                    l.getRandom().nextInt(50) + 1 * 0.01F);
    }

    @Override
    protected boolean isSignalSource(BlockState s) {
        return true;
    }

    @Override
    protected int getSignal(BlockState b, BlockGetter g, BlockPos p, Direction d) {
        return b.getValue(ACTIVE).booleanValue()
                && b.getValue(getPropByDir(d.getOpposite())).booleanValue()
                        ? 15
                        : 0;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext c) {
        for (var face : Direction.values())
            defaultBlockState().setValue(getPropByDir(face), false);

        return defaultBlockState().setValue(ACTIVE, false);

    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(ALL);
        b.add(ACTIVE);
    }

    public static BooleanProperty getPropByDir(Direction d) {
        return switch (d) {
            case DOWN -> BlockStateProperties.DOWN;
            case UP -> BlockStateProperties.UP;
            case NORTH -> BlockStateProperties.NORTH;
            case SOUTH -> BlockStateProperties.SOUTH;
            case WEST -> BlockStateProperties.WEST;
            case EAST -> BlockStateProperties.EAST;
        };
    }

   public final static BooleanProperty[] ALL = {
                BlockStateProperties.DOWN,
                BlockStateProperties.UP,
                BlockStateProperties.NORTH,
                BlockStateProperties.SOUTH,
                BlockStateProperties.WEST,
                BlockStateProperties.EAST
        };

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new FerricoreClockBE(pos, state);
    }

    @Override
    public void openMenu(Player p, BlockPos b) {
        Actions.openMenu(p, (w, i, e) -> new FerricoreClockGUI(w, i, b), b);
    }

    @Override
    public boolean isValidBE(BlockEntity b) {
        return true;
    }

    // brute-force fix for invalid rotation
    @Override
    public BlockState direRotate(BlockState s, Rotation r) {
        return s;
    }

    @Override
    public BlockState direRotate(BlockState s, LevelAccessor l, BlockPos p, Rotation d) {
        return s;
    }

    @Override
    public BlockState rotate(BlockState s, Rotation r) {
        return s;
    }

}
