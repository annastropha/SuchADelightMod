package blue.thejester.suchadelight.common.blocks;


import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.registry.SADItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.common.ForgeHooks;


public class OlivesBlock extends Block implements BonemealableBlock {
    protected static final VoxelShape[] SHAPE_BY_AGE = new VoxelShape[]{
            Block.box(4.0, 4.0, 4.0, 14.0, 16.0, 14.0),
            Block.box(2.0, 1.0, 2.0, 14.0, 16.0, 14.0)};

    public static final int MAX_AGE = 4;
    public static final IntegerProperty AGE = BlockStateProperties.AGE_4;

    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return MAX_AGE;
    }

    public boolean isMaxAge(BlockState state) {
        return state.getValue(this.getAgeProperty()) >= this.getMaxAge();
    }

    protected int getAge(BlockState p_52306_) {
        return p_52306_.getValue(this.getAgeProperty());
    }

    public OlivesBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(AGE, 0));
    }

    protected ItemLike getBaseSeedId() {
        return SADItems.OLIVES.get();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter blockGetter, BlockPos position, CollisionContext context) {
        Vec3 Vector3d = state.getOffset(blockGetter, position);
        int ageClamped = Math.min(1, getAge(state));
        return SHAPE_BY_AGE[ageClamped].move(Vector3d.x, Vector3d.y, Vector3d.z);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter blockGetter, BlockPos position, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public void neighborChanged(BlockState state, Level world, BlockPos position, Block block, BlockPos fromPos, boolean moving) {
        if (world.getBlockState(position.above()).isAir()) {
            dropResources(state, world, position);
            world.removeBlock(position, false);
        }
    }

    public boolean canSurvive(BlockState state, LevelReader levelReader, BlockPos position) {
        BlockState block = levelReader.getBlockState(position.above());
        return block.is(BlockTags.WART_BLOCKS);
    }

    @Override
    public boolean isValidBonemealTarget(BlockGetter blockGetter, BlockPos position, BlockState state, boolean flags) {
        return !isMaxAge(state);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource rng, BlockPos position, BlockState state) {
        return true;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos position, Player player, InteractionHand handIn, BlockHitResult hit) {
        if (!isMaxAge(state) && player.getItemInHand(handIn).getItem() == Items.BONE_MEAL) {
            return InteractionResult.PASS;
        } else if (isMaxAge(state)) {
            popResource(level, position, new ItemStack(SADItems.OLIVES.get(), level.random.nextInt(2)+2));
            level.playSound(null, position, SoundEvents.NETHER_WART_BREAK, SoundSource.BLOCKS, 1.0F, 0.8F + level.random.nextFloat() * 0.4F);
            level.setBlock(position, state.setValue(AGE, 2), 2);
            return InteractionResult.SUCCESS;
        } else {
            return super.use(state, level, position, player, handIn, hit);
        }
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource rng, BlockPos position, BlockState state) {
        int age = getAge(state);
        if (age < getMaxAge() && ForgeHooks.onCropsGrowPre(level, position, state, true)) {
            level.setBlockAndUpdate(position, state.setValue(AGE, age + 1));
            ForgeHooks.onCropsGrowPost(level, position, state);
        }
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos position, RandomSource rng) {
        super.tick(state, level, position, rng);
        int age = state.getValue(AGE);
        if (age < getMaxAge() && level.getRawBrightness(position, 0) >= 3 && ForgeHooks.onCropsGrowPre(level, position, state, rng.nextInt(9) == 0)) {
            level.setBlock(position, state.setValue(AGE, age + 1), 2);
            ForgeHooks.onCropsGrowPost(level, position, state);
        }
    }

    protected boolean isStateValid(Level worldIn, BlockPos pos) {
        BlockState block = worldIn.getBlockState(pos.above());
        return block.is(BlockTags.WART_BLOCKS);
    }

    public Block.OffsetType getOffsetType() {
        return Block.OffsetType.XZ;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level world = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = context.getLevel().getBlockState(context.getClickedPos());
        if (isStateValid(world, pos)) {
            return defaultBlockState();
        }
        return null;
    }
}


