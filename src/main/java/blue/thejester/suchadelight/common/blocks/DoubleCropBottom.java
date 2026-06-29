package blue.thejester.suchadelight.common.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.registries.RegistryObject;

public class DoubleCropBottom extends BushBlock implements BonemealableBlock {
    protected final RegistryObject<Item> seeds;
    protected final RegistryObject<Block> topCrop;


    public DoubleCropBottom(Properties properties, RegistryObject<Block> topCrop, RegistryObject<Item> seeds) {
        super(properties);
        this.topCrop = topCrop;
        this.seeds = seeds;
        this.registerDefaultState(this.stateDefinition.any().setValue(this.getAgeProperty(), Integer.valueOf(0)));
    }
    public static final int MAX_AGE = 2;
    public static final IntegerProperty AGE = BlockStateProperties.AGE_2;

    private static final VoxelShape[] SHAPE_BY_AGE = new VoxelShape[]{
            Block.box(6.0D, 0.0D, 6.0D, 10.0D, 5.0D, 10.0D),
            Block.box(4.0D, 0.0D, 4.0D, 12.0D, 10.0D, 12.0D),
            Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D)};


    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return MAX_AGE;
    }

    protected ItemLike getBaseSeedId() {
        return seeds.get();
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos position, RandomSource rng) {
        if ( ! level.isAreaLoaded(position, 1)) return;
        if ( level.getRawBrightness(position, 0) < 9) return;
        if (rng.nextInt(2) == 0) return;
        int age = getAge(state);
        if (age >= getMaxAge()) {
            placeTopBlockIfPossible(state, level, position.above());
        } else {
            float f = getGrowthSpeed(this, level, position);
            if (ForgeHooks.onCropsGrowPre(level, position, state, rng.nextInt((int)(25.0F / f) + 1) == 0)) {
                level.setBlock(position, this.getStateForAge(age + 1), 2);
                ForgeHooks.onCropsGrowPost(level, position, state);
            }
        }
        ForgeHooks.onCropsGrowPost(level, position, state);
    }

    private void placeTopBlockIfPossible(BlockState state, ServerLevel level, BlockPos position) {
        if(level.getBlockState(position).isAir()) {
            level.setBlock(position, topCrop.get().defaultBlockState(), 2);
        }
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> def) {
        def.add(AGE);
    }

    public VoxelShape getShape(BlockState state, BlockGetter getter, BlockPos position, CollisionContext ctx) {
        return SHAPE_BY_AGE[state.getValue(this.getAgeProperty())];
    }

    protected boolean mayPlaceOn(BlockState groundState, BlockGetter level, BlockPos position) {
        return groundState.is(Blocks.FARMLAND);
    }

    protected int getAge(BlockState state) {
        return state.getValue(this.getAgeProperty());
    }

    public BlockState getStateForAge(int age) {
        return this.defaultBlockState().setValue(this.getAgeProperty(), Integer.valueOf(age));
    }

    public boolean isMaxAge(BlockState state) {
        return state.getValue(this.getAgeProperty()) >= this.getMaxAge();
    }

    public boolean isRandomlyTicking(BlockState state) {
        return this.isRandomlyTicking;
    }

    public void growCrops(Level level, BlockPos position, BlockState state) {
        int i = this.getAge(state) + this.getBonemealAgeIncrease(level);
        int j = this.getMaxAge();
        if (i > j) {
            i = j;
            if (!level.isClientSide() && level.random.nextBoolean()) {
                placeTopBlockIfPossible(state, (ServerLevel) level, position.above());
            }
        }

        level.setBlock(position, this.getStateForAge(i), 2);
    }

    protected int getBonemealAgeIncrease(Level level) {
        return Mth.nextInt(level.random, 1, 2);
    }

    protected static float getGrowthSpeed(Block sameCrop, BlockGetter world, BlockPos position) {
        float chance = 1.0F;
        BlockPos blockpos = position.below();

        for(int i = -1; i <= 1; ++i) {
            for(int j = -1; j <= 1; ++j) {
                float surroundingsAccumulator = 0.0F;
                BlockState blockstate = world.getBlockState(blockpos.offset(i, 0, j));
                if (blockstate.canSustainPlant(world, blockpos.offset(i, 0, j), net.minecraft.core.Direction.UP, (net.minecraftforge.common.IPlantable) sameCrop)) {
                    surroundingsAccumulator = 1.0F;
                    if (blockstate.isFertile(world, position.offset(i, 0, j))) {
                        surroundingsAccumulator = 3.0F;
                    }
                }
                if (i != 0 || j != 0) {
                    surroundingsAccumulator /= 4.0F;
                }
                chance += surroundingsAccumulator;
            }
        }

        BlockPos northPos = position.north();
        BlockPos southPos = position.south();
        BlockPos westPos = position.west();
        BlockPos eastPos = position.east();
        boolean xMatch = world.getBlockState(westPos).is(sameCrop) || world.getBlockState(eastPos).is(sameCrop);
        boolean zMatch = world.getBlockState(northPos).is(sameCrop) || world.getBlockState(southPos).is(sameCrop);
        if (xMatch && zMatch) {
            chance /= 2.0F;
        } else {
            //diagonal match
            if (world.getBlockState(westPos.north()).is(sameCrop) || world.getBlockState(eastPos.north()).is(sameCrop) || world.getBlockState(eastPos.south()).is(sameCrop) || world.getBlockState(westPos.south()).is(sameCrop)) {
                chance /= 2.0F;
            }
        }
        return chance;
    }

    public boolean canSurvive(BlockState state, LevelReader level, BlockPos position) {
        return (level.getRawBrightness(position, 0) >= 8 || level.canSeeSky(position)) && super.canSurvive(state, level, position);
    }

    public void entityInside(BlockState state, Level level, BlockPos position, Entity maybeRavager) {
        if (maybeRavager instanceof Ravager && net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(level, maybeRavager)) {
            level.destroyBlock(position, true, maybeRavager);
        }
        super.entityInside(state, level, position, maybeRavager);
    }

    public ItemStack getCloneItemStack(BlockGetter level, BlockPos position, BlockState state) {
        return new ItemStack(this.getBaseSeedId());
    }

    public boolean isValidBonemealTarget(BlockGetter level, BlockPos position, BlockState state, boolean mysteryBoolean) {
        if (this.isMaxAge(state)) {
            Block aboveBlock = level.getBlockState(position.above()).getBlock();
            if (aboveBlock.defaultBlockState().isAir()) {
                return true;
            }
            if (aboveBlock instanceof BonemealableBlock) {
                return ((BonemealableBlock) aboveBlock).isValidBonemealTarget(level, position, level.getBlockState(position.above()), mysteryBoolean);
            }
            return false;
        } else {
            return true;
        }
    }

    public boolean isBonemealSuccess(Level level, RandomSource rng, BlockPos position, BlockState state) {
        return true;
    }

    public void performBonemeal(ServerLevel level, RandomSource rng, BlockPos position, BlockState state) {
        if (this.isMaxAge(state)) {
            Block aboveBlock = level.getBlockState(position.above()).getBlock();
            if (aboveBlock.defaultBlockState().isAir()) {
                this.growCrops(level, position, state);
            }
            if (aboveBlock instanceof BonemealableBlock) {
                ((BonemealableBlock) aboveBlock).performBonemeal(level, rng, position.above(), level.getBlockState(position.above()));
            }
        } else {
            this.growCrops(level, position, state);
        }
    }
}
