package blue.thejester.suchadelight.common.blocks.keg;

import blue.thejester.suchadelight.common.registry.SADBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class KegBlock extends BaseEntityBlock {

    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final EnumProperty<KegState> STATE = EnumProperty.create("state", KegState.class);
    public static final BooleanProperty OPEN = BooleanProperty.create("open");
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    protected static final VoxelShape SHAPE = Block.box(1.5D, 0.0D, 1.5D, 14.5D, 16.0D, 14.5D);
    public KegBlock(Properties p_49795_) {
        super(p_49795_);
        this.registerDefaultState(this.stateDefinition.any().setValue(OPEN, true).setValue(STATE, KegState.EMPTY).setValue(POWERED, false));
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pIsMoving) {
        if (pState.getBlock() != pNewState.getBlock()) {
            BlockEntity blockEntity = pLevel.getBlockEntity(pPos);
            if (blockEntity instanceof KegBlockEntity) {
                ((KegBlockEntity) blockEntity).dropContents();
            }
        }
        super.onRemove(pState, pLevel, pPos, pNewState, pIsMoving);
    }

    @Override
    public InteractionResult use(BlockState pState, Level level, BlockPos pos,
                                 Player player, InteractionHand pHand, BlockHitResult pHit) {
        //TODO test this with deployer. It should use a fake player and be fine but idk
        if (!level.isClientSide) {
            BlockEntity tile = level.getBlockEntity(pos);
            if (!(tile instanceof KegBlockEntity kegEntity)) {
                return InteractionResult.PASS;
            }

            if(pState.getValue(OPEN)) {
                ItemStack itemInHand = player.getItemInHand(pHand);
                if ( kegEntity.hasOutput() ) {
                    dropCraftingLeftovers(level, pos, player, kegEntity);
                    return tryRetrieveOutput(level, pos, player, kegEntity, itemInHand);
                } else if (! itemInHand.isEmpty()) {
                    return tryAddItem(level, pos, kegEntity, itemInHand);
                } else if (player.isShiftKeyDown()) {
                    return tryRemoveItem(level, pos, kegEntity, itemInHand, player);
                } else {
                    level.setBlock(pos, pState.setValue(OPEN, false), 2);
                    kegEntity.tryStartCraft();
                    level.playSound(null, pos, SoundEvents.BARREL_CLOSE, SoundSource.BLOCKS, 1.0F, 1.0F);
                    return InteractionResult.SUCCESS;
                }
            } else if (player.getItemInHand(pHand).isEmpty()){
                level.setBlock(pos, pState.setValue(OPEN, true), 2);
                level.playSound(null, pos, SoundEvents.BARREL_OPEN, SoundSource.BLOCKS, 1.0F, 1.0F);
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.SUCCESS;
    }

    @NotNull
    private static InteractionResult tryAddItem(Level level, BlockPos pos, KegBlockEntity kegEntity, ItemStack itemInHand) {
        if (kegEntity.addStack(itemInHand)) {
            level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.6F, 0.8F);
            return InteractionResult.SUCCESS;
        } else {
            return InteractionResult.FAIL;
        }
    }

    @NotNull
    private static InteractionResult tryRemoveItem(Level level, BlockPos pos, KegBlockEntity kegEntity, ItemStack itemInHand, Player player) {
        if (kegEntity.removeStack(player)) {
            level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.6F, 0.8F);
            return InteractionResult.SUCCESS;
        } else {
            return InteractionResult.FAIL;
        }
    }

    @NotNull
    private static InteractionResult tryRetrieveOutput(Level level, BlockPos pos, Player player, KegBlockEntity kegEntity, ItemStack itemInHand) {
        ItemStack output = kegEntity.getOutput(itemInHand, player, pos);
        if (output != null) {
            if (!player.getInventory().add(output)) {
                player.drop(output, false);
            }
            level.playSound(null, pos, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);
            return InteractionResult.SUCCESS;
        } else {
            level.playSound(null, pos, SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS, 0.3F, 0.4F);
            return InteractionResult.FAIL;
        }
    }

    private static void dropCraftingLeftovers(Level level, BlockPos pos, Player player, KegBlockEntity kegEntity) {
        List<ItemStack> output = kegEntity.getIngredients(true);
        for (ItemStack item : output) {
            if (item != null) {
                if (!player.getInventory().add(item)) {
                    player.drop(item, false);
                }
                level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1.0F, 1.0F);
            }
        }

    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos position, BlockState state) {
        return new KegBlockEntity(position, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if ( level.isClientSide() ) {
            return createTickerHelper(blockEntityType, SADBlockEntities.KEG_BLOCK_ENTITY.get(), KegBlockEntity::clientTick);
        } else {
            return createTickerHelper(blockEntityType, SADBlockEntities.KEG_BLOCK_ENTITY.get(), KegBlockEntity::serverTick);
        }
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> def) {
        def.add(STATE, FACING, OPEN, POWERED);
    }

    public VoxelShape getShape(BlockState state, BlockGetter getter, BlockPos position, CollisionContext ctx) {
        return SHAPE;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState blockstate = this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());

        if (context.getLevel().hasNeighborSignal(context.getClickedPos())) {
            blockstate.setValue(OPEN, Boolean.valueOf(true)).setValue(POWERED, Boolean.valueOf(true));
        }

        return blockstate;
    }


    public void neighborChanged(BlockState ourState, Level level, BlockPos ourPosition, Block p_57550_, BlockPos p_57551_, boolean p_57552_) {
        if (!level.isClientSide) {
            boolean hasSignal = level.hasNeighborSignal(ourPosition);
            if (hasSignal != ourState.getValue(POWERED)) {
                if (ourState.getValue(OPEN) != hasSignal) {
                    ourState = ourState.setValue(OPEN, Boolean.valueOf(hasSignal));
                    level.playSound(null, ourPosition, hasSignal ? SoundEvents.BARREL_OPEN : SoundEvents.BARREL_CLOSE, SoundSource.BLOCKS, 1.0F, 1.0F);
                    if ( ! hasSignal ) {
                        BlockEntity tile = level.getBlockEntity(ourPosition);
                        if ( tile instanceof KegBlockEntity kegEntity) {
                            kegEntity.tryStartCraft();
                        }
                    }
                }
                level.setBlock(ourPosition, ourState.setValue(POWERED, Boolean.valueOf(hasSignal)), 2);
            }
        }
    }

    public boolean hasAnalogOutputSignal(BlockState p_54503_) {
        return true;
    }
    public int getAnalogOutputSignal(BlockState state, Level level, BlockPos position) {
        BlockEntity blockentity = level.getBlockEntity(position);
        if (blockentity instanceof KegBlockEntity keg) {

            //Empty: 0
            //1 per ingredient
            //5-6-7 if working
            //8 when done
            return switch (state.getValue(STATE)) {
                case WORK_0 -> 5;
                case WORK_1 -> 6;
                case WORK_2 -> 7;
                case DONE -> 8;
                case EMPTY -> keg.getIngredientCount();
            };
        }
        return 0;
    }

    public static enum KegState implements StringRepresentable {
        WORK_1("work_1"),
        WORK_2("work_2"),
        WORK_0("work_0"),
        EMPTY("empty"),
        DONE("done");

        private final String name;

        KegState(String s) {
            name = s;
        }

        public static boolean isWorking(BlockState state) {
            KegState s = state.getValue(KegBlock.STATE);
            return s == WORK_0 || s == WORK_1 || s == WORK_2;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }
}
