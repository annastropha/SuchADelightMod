package blue.thejester.suchadelight.common.blocks;

import blue.thejester.suchadelight.common.registry.SADBlocks;
import blue.thejester.suchadelight.common.registry.SADItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.common.ForgeHooks;

public class CornTopBlock extends CropBlock {
    public CornTopBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(this.getAgeProperty(),0));
    }
    public static final int MAX_AGE = 5;
    public static final IntegerProperty AGE = BlockStateProperties.AGE_5;

    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return MAX_AGE;
    }

    public boolean isMaxAge(BlockState state) {
        return state.getValue(this.getAgeProperty()) >= this.getMaxAge();
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return this.isRandomlyTicking;
    }
    private static final VoxelShape[] SHAPE_BY_AGE = new VoxelShape[]{
            Block.box(4.0D, 0.0D, 4.0D, 12.0D, 10.0D, 12.0D),
            Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D)};


    protected ItemLike getBaseSeedId() {
        return SADItems.CORN_KERNELS.get();
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos position, RandomSource rng) {
        if ( ! level.isAreaLoaded(position, 1)) return;
        if ( level.getRawBrightness(position, 0) < 9) return;
        if (rng.nextInt(2) != 0) return;
        int age = getAge(state);
        float f = getGrowthSpeed(this, level, position.below());
        if (ForgeHooks.onCropsGrowPre(level, position, state, rng.nextInt((int)(25.0F / f) + 1) == 0)) {
            if (age < getMaxAge()) {
                level.setBlock(position, this.getStateForAge(age + 1), 2);
            }
        }
        ForgeHooks.onCropsGrowPost(level, position, state);
    }

    @Override
    protected int getBonemealAgeIncrease(Level level) {
        return Math.max(0, level.random.nextInt(4)-1);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader worldIn, BlockPos pos) {
        BlockState downState = worldIn.getBlockState(pos.below());
        return downState.is(SADBlocks.CORN_CROP_BOTTOM.get());
    }

    public VoxelShape getShape(BlockState p_49672_, BlockGetter p_49673_, BlockPos p_49674_, CollisionContext p_49675_) {
        return SHAPE_BY_AGE[Math.min(1, p_49672_.getValue(this.getAgeProperty()))];
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> def) {
        def.add(AGE);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos position, Player player, InteractionHand hand, BlockHitResult hitRes) {
        int age = getAge(state);
        boolean mature = age == getMaxAge();
        if (!mature && player.getItemInHand(hand).getItem() == Items.BONE_MEAL) {
            return InteractionResult.PASS;
        } else if (mature) {
            int dropCount = 1 + level.random.nextInt(2);
            popResource(level, position, new ItemStack(SADItems.CORN.get(), dropCount));
            level.playSound(null, position, SoundEvents.CROP_BREAK, SoundSource.BLOCKS, 1.0F, 0.8F + level.random.nextFloat() * 0.4F);
            level.setBlock(position, state.setValue(AGE, 0), 2);
            return InteractionResult.sidedSuccess(level.isClientSide);
        } else {
            return super.use(state, level, position, player, hand, hitRes);
        }
    }
}
