package blue.thejester.suchadelight.common.blocks;

import blue.thejester.suchadelight.common.registry.SADBlocks;
import blue.thejester.suchadelight.common.registry.SADItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.block.BuddingBushBlock;

public class UndeterminedMysticFruitBlock extends BuddingBushBlock implements BonemealableBlock {

    public UndeterminedMysticFruitBlock(Properties p_52247_) {
        super(p_52247_);
    }

    public static final int MAX_AGE = 5;
    public static final IntegerProperty AGE = BlockStateProperties.AGE_5;
    private static final VoxelShape[] SHAPE_BY_AGE = new VoxelShape[]{
            Block.box(1.0D, 0.0D, 1.0D, 15.0D, 3.0D, 15.0D),
            Block.box(1.0D, 0.0D, 1.0D, 15.0D, 4.0D, 15.0D),
            Block.box(1.0D, 0.0D, 1.0D, 15.0D, 5.0D, 15.0D),
            Block.box(1.0D, 0.0D, 1.0D, 15.0D, 6.0D, 15.0D),
            Block.box(1.0D, 0.0D, 1.0D, 15.0D, 6.0D, 15.0D),
            Block.box(1.0D, 0.0D, 1.0D, 15.0D, 6.0D, 15.0D)};

    public VoxelShape getShape(BlockState p_52297_, BlockGetter p_52298_, BlockPos p_52299_, CollisionContext p_52300_) {
        return SHAPE_BY_AGE[p_52297_.getValue(this.getAgeProperty())];
    }

    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return MAX_AGE;
    }

    protected ItemLike getBaseSeedId() {
        return SADItems.ANCIENT_SEED.get();
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> p_52286_) {
        p_52286_.add(AGE);
    }

    protected int getBonemealAgeIncrease(Level level) {
        return level.random.nextInt(20) == 0 ? 1 : 0;
    }
    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos position, BlockState state) {
        int maxAge = getMaxAge();
        int ageGrowth = Math.min(getAge(state) + getBonemealAgeIncrease(level), MAX_AGE);
        if (ageGrowth <= maxAge) {
            level.setBlockAndUpdate(position, state.setValue(AGE, ageGrowth));
        } else {
            growPastMaxAge(state, level, position, random);
        }
    }
    public boolean canGrowPastMaxAge() {
        return true;
    }
    @Override
    public void growPastMaxAge(BlockState state, ServerLevel level, BlockPos position, RandomSource random) {
        switch (level.random.nextInt(5)) {
            case 0 -> level.setBlockAndUpdate(position, SADBlocks.MYSTIC_FRUIT_BLACK.get().defaultBlockState());
            case 1 -> level.setBlockAndUpdate(position, SADBlocks.MYSTIC_FRUIT_RED.get().defaultBlockState());
            case 2 -> level.setBlockAndUpdate(position, SADBlocks.MYSTIC_FRUIT_GOLD.get().defaultBlockState());
            case 3 -> level.setBlockAndUpdate(position, SADBlocks.MYSTIC_FRUIT_BLUE.get().defaultBlockState());
            case 4 -> level.setBlockAndUpdate(position, SADBlocks.MYSTIC_FRUIT_WHITE.get().defaultBlockState());
        }
    }
    public boolean isValidBonemealTarget(BlockGetter level, BlockPos pos, BlockState state, boolean isClient) {
        return true;
    }
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    public void randomTick(BlockState state, ServerLevel level, BlockPos position, RandomSource rng) {
        if (level.isAreaLoaded(position, 1)) {
            if (level.getRawBrightness(position, 0) >= 9) {
                int age = this.getAge(state);
                if (age <= this.getMaxAge()) {
                    float growthSpeed = getGrowthSpeed(this, level, position);
                    if (ForgeHooks.onCropsGrowPre(level, position, state, rng.nextInt((int)(250.0F / growthSpeed) + 1) == 0)) {
                        if (this.isMaxAge(state)) {
                            this.growPastMaxAge(state, level, position, rng);
                        } else {
                            level.setBlockAndUpdate(position, this.getStateForAge(age + 1));
                        }

                        ForgeHooks.onCropsGrowPost(level, position, state);
                    }
                }
            }

        }
    }
}
