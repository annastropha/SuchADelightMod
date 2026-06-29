package blue.thejester.suchadelight.common.blocks;

import blue.thejester.suchadelight.common.registry.SADBlocks;
import blue.thejester.suchadelight.common.registry.SADItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import static net.minecraft.world.level.block.VineBlock.isAcceptableNeighbour;

public class BeanVineBlock extends HorizontalDirectionalBlock implements BonemealableBlock {

    private static final int MAX_AGE = 3;

    public static final IntegerProperty AGE = IntegerProperty.create("age", 0, MAX_AGE);

    protected static final Map<Direction, VoxelShape> AABBS = new TreeMap<>();
    static {
        AABBS.put(Direction.WEST, Block.box(0, 0, 0, 1, 16, 16));
        AABBS.put(Direction.EAST, Block.box(15, 0, 0, 16, 16, 16));
        AABBS.put(Direction.NORTH, Block.box(0, 0, 0, 16, 16, 1));
        AABBS.put(Direction.SOUTH, Block.box(0, 0, 15, 16, 16, 16));
    }

    public BeanVineBlock(Properties p_49795_) {
        super(p_49795_);
    }
    @Override
    public void tick(BlockState state, ServerLevel worldIn, BlockPos position, RandomSource rng) {
        super.tick(state, worldIn, position, rng);
        int age = state.getValue(AGE);

        boolean canGrowBeans = age < getMaxAge() && worldIn.getRawBrightness(position.above(), 0) >= 8;

        if (canGrowBeans) {
            if (worldIn.random.nextInt(2) == 0) {
                maybeGrowDown(state, worldIn, position, rng);
            } else {
                maybeGrowAge(state, worldIn, position, rng);
            }
        } else {
            maybeGrowDown(state, worldIn, position, rng);
        }
    }

    public void maybeGrowDown(BlockState state, Level world, BlockPos position, RandomSource random) {
        if (net.minecraftforge.common.ForgeHooks.onCropsGrowPre(world, position, state, random.nextInt(4) == 0)) {
            BlockState below = world.getBlockState(position.below());
            if (below.isAir()) {
                world.setBlockAndUpdate(position.below(), SADBlocks.BEAN_VINE.get().defaultBlockState().setValue(FACING, state.getValue(FACING)));
            }
        }
    }

    public void maybeGrowAge(BlockState state, Level level, BlockPos position, RandomSource rng) {
        int age = state.getValue(AGE);
        BlockState hanging = level.getBlockState(position.relative(state.getValue(FACING)));
        int chance = hanging.isAir() ? 5 : 40; //If we dangle, we prosper
        if (age < getMaxAge() && net.minecraftforge.common.ForgeHooks.onCropsGrowPre(level, position, state, rng.nextInt(chance) == 0)) {
            level.setBlock(position, state.setValue(AGE, age + 1), 2);
            net.minecraftforge.common.ForgeHooks.onCropsGrowPost(level, position, state);
        }
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        for(Direction direction : ctx.getNearestLookingDirections()) {
            if (direction != Direction.DOWN && direction != Direction.UP) {
                if ( canSupportAtFace(ctx.getLevel(), ctx.getClickedPos(), direction)) {
                    return defaultBlockState().setValue(FACING, direction);
                }
            }
        }
        return null;
    }

    private boolean canSupportAtFace(BlockGetter level, BlockPos p_57889_, Direction direction) {
        BlockPos blockpos = p_57889_.relative(direction);
        if (isAcceptableNeighbour(level, blockpos, direction)) {
            return true;
        } else {
            BlockState blockstate = level.getBlockState(p_57889_.above());
            return blockstate.is(this) && blockstate.getValue(FACING) == direction;
        }
    }

    @Override
    public boolean canSurvive(BlockState blockState, LevelReader level, BlockPos position) {
        Direction facing = blockState.getValue(FACING);
        return canSupportAtFace(level, position, facing);
    }

    @Override
    public BlockState updateShape(BlockState stateIn, Direction facing, BlockState facingState, LevelAccessor worldIn, BlockPos currentPos, BlockPos facingPos) {
        if (!stateIn.canSurvive(worldIn, currentPos)) {
            return Blocks.AIR.defaultBlockState();
        } else {
            return super.updateShape(stateIn, facing, facingState, worldIn, currentPos, facingPos);
        }
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context) {
        return AABBS.get(state.getValue(FACING));
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos position, Player player, InteractionHand hand, BlockHitResult blockHitResult) {
        boolean readyToHarvest = state.getValue(AGE) == getMaxAge();
        if (!readyToHarvest && player.getItemInHand(hand).getItem() == Items.BONE_MEAL) {
            return InteractionResult.PASS;
        } else if (readyToHarvest) {
            popResource(level, position, new ItemStack(SADItems.BEANS.get(), 2 + level.random.nextInt(3)));
            level.playSound(null, position, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1.0F, 0.7F + level.random.nextFloat() * 0.3F);
            level.setBlock(position, defaultBlockState().setValue(FACING, state.getValue(FACING)), 2);
            return InteractionResult.SUCCESS;
        } else {
            return super.use(state, level, position, player, hand, blockHitResult);
        }
    }

    private int getMaxAge() {
        return MAX_AGE;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, AGE);
    }

    @Override
    public boolean isLadder(BlockState state, LevelReader level, BlockPos pos, LivingEntity entity) {
        return super.isLadder(state, level, pos, entity);
    }

    @Override
    public boolean isValidBonemealTarget(BlockGetter level, BlockPos position, BlockState blockState, boolean mysteryflag) {
        return blockState.getValue(AGE) < getMaxAge();
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource rng, BlockPos position, BlockState blockState) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource rng, BlockPos position, BlockState blockState) {
        level.setBlock(position, blockState.setValue(AGE, Math.min(4, blockState.getValue(AGE) + 1)), 2);
    }
}
