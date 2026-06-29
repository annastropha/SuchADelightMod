package blue.thejester.suchadelight.common.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Predicate;

public abstract class CustomBushCropBlock extends BushBlock implements BonemealableBlock {
    private final float HURT_SPEED_THRESHOLD = 0.003F;
    private final RegistryObject<Item> berry;
    private final BushProperties bushProperties;
    private static final VoxelShape SAPLING_SHAPE = Block.box(3.0D, 0.0D, 3.0D, 13.0D, 8.0D, 13.0D);
    private static final VoxelShape MID_GROWTH_SHAPE = Block.box(1.0D, 0.0D, 1.0D, 15.0D, 16.0D, 15.0D);

    public CustomBushCropBlock(Properties properties, RegistryObject<Item> berry, BushProperties bushProperties) {
        super(properties);
        this.berry = berry;
        this.bushProperties = bushProperties;
    }
    public CustomBushCropBlock(Properties properties, RegistryObject<Item> berry) {
        this(properties, berry, BushProperties.builder().make());
    }

    public ItemStack getCloneItemStack(BlockGetter blockGetter, BlockPos blockPos, BlockState state) {
        return new ItemStack(berry.get());
    }

    public abstract IntegerProperty getAgeProperty();
    public abstract int getMaxAge();

    public BlockState setAge(BlockState s, int b) { return s.setValue(getAgeProperty(), b); }
    public boolean isMaxAge(BlockState b) { return getAge(b) >= getMaxAge(); }
    public int getAge(BlockState b) { return b.getValue(getAgeProperty()); }



    public VoxelShape getShape(BlockState state, BlockGetter blockGetter, BlockPos blockPos, CollisionContext ctx) {
        if (getAge(state) == 0) {
            return SAPLING_SHAPE;
        } else {
            return getAge(state) < getMaxAge() ? MID_GROWTH_SHAPE : super.getShape(state, blockGetter, blockPos, ctx);
        }
    }

    public boolean isRandomlyTicking(BlockState state) {
        return !isMaxAge(state);
    }

    public void randomTick(BlockState state, ServerLevel level, BlockPos position, RandomSource rng) {
        int age = getAge(state);
        if (!isMaxAge(state) && level.getRawBrightness(position.above(), 0) >= getLightMinimum()
                && net.minecraftforge.common.ForgeHooks.onCropsGrowPre(level, position, state, rng.nextInt(getGrowChance()) == 0)) {
            BlockState blockstate = setAge(state, Integer.valueOf(age + 1));
            level.setBlock(position, blockstate, 2);
            net.minecraftforge.common.ForgeHooks.onCropsGrowPost(level, position, state);
        }
    }

    public void entityInside(BlockState state, Level level, BlockPos position, Entity entity) {
        if (getDamageSourge() != null && entity instanceof LivingEntity && entity.getType() != EntityType.BEE) {
            entity.makeStuckInBlock(state, new Vec3((double)0.8F, 0.75D, (double)0.8F));
            if (!level.isClientSide && getAge(state) > 0 && (entity.xOld != entity.getX() || entity.zOld != entity.getZ())) {
                double d0 = Math.abs(entity.getX() - entity.xOld);
                double d1 = Math.abs(entity.getZ() - entity.zOld);
                if (d0 >= (double)0.003F || d1 >= (double)0.003F) {
                    entity.hurt(getDamageSourge(), 1.0F);
                }
            }

        }
    }

    protected boolean mayPlaceOn(BlockState state, BlockGetter getter, BlockPos position) {
        return matchesSoilTag(state);
    }
    public boolean canSurvive(BlockState p_51028_, LevelReader p_51029_, BlockPos p_51030_) {
        BlockPos blockpos = p_51030_.below();
        if (p_51028_.getBlock() == this) //Forge: This function is called during world gen and placement, before this block is set, so if we are not 'here' then assume it's the pre-check.
            return p_51029_.getBlockState(blockpos).canSustainPlant(p_51029_, blockpos, Direction.UP, this);
        return this.mayPlaceOn(p_51029_.getBlockState(blockpos), p_51029_, blockpos);
    }

    public InteractionResult use(BlockState state, Level level, BlockPos position, Player player, InteractionHand hand, BlockHitResult hitResult) {
        int age = getAge(state);
        boolean fullyGrown = isMaxAge(state);
        boolean fruiting = age >= getAgeStartHarvest();
        if (!fullyGrown && player.getItemInHand(hand).is(Items.BONE_MEAL)) {
            return InteractionResult.PASS;
        } else if (fruiting) {
            int dropCount = getResourcesBaseline()
                    + level.random.nextInt(1 + getPotentialExtraResources())
                    + (fullyGrown ? getFullGrownBonusResources() : 0);
            popResource(level, position, new ItemStack(berry.get(), dropCount));
            level.playSound(player, position, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1.0F, 0.8F + level.random.nextFloat() * 0.4F);
            BlockState blockstate = setAge(state, Integer.valueOf(getAgeResetAfterHarvest()));
            level.setBlock(position, blockstate, 2);
            return InteractionResult.sidedSuccess(level.isClientSide);
        } else {
            return super.use(state, level, position, player, hand, hitResult);
        }
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> p_57282_) {
        p_57282_.add(getAgeProperty());
    }

    public boolean isValidBonemealTarget(BlockGetter blockGetter, BlockPos position, BlockState state, boolean flag) {
        return !isMaxAge(state);
    }

    public boolean isBonemealSuccess(Level level, RandomSource randomSource, BlockPos position, BlockState state) {
        return true;
    }

    public void performBonemeal(ServerLevel level, RandomSource rng, BlockPos position, BlockState state) {
        int i = Math.min(getMaxAge(), state.getValue(getAgeProperty()) + 1);
        level.setBlock(position, state.setValue(getAgeProperty(), Integer.valueOf(i)), 2);
    }

    public DamageSource getDamageSourge() { return bushProperties.damageSource; }
    public int getLightMinimum() { return bushProperties.lightMinimum; }
    public int getGrowChance() { return bushProperties.growChance; }

    public int getAgeStartHarvest() { return bushProperties.matureAge; }
    public int getResourcesBaseline() { return bushProperties.baseResource; }
    public int getPotentialExtraResources() { return bushProperties.randomExtra; }
    public int getFullGrownBonusResources() { return bushProperties.fullBonus; }
    public int getAgeResetAfterHarvest() { return bushProperties.resetAge; }

    public List<TagKey<Block>> getSoilTags() { return bushProperties.soil; }
    public boolean matchesSoilTag(BlockState s) { return getSoilTags().stream().anyMatch(s::is); }

    public static class BushProperties {
        private final int growChance;
        private final int lightMinimum;
        private final DamageSource damageSource;
        private final int matureAge;
        private final int baseResource;
        private final int randomExtra;
        private final int fullBonus;
        private final int resetAge;
        private final List<TagKey<Block>> soil;

        private BushProperties(int growChance, int lightMinimum, DamageSource damageSource, int matureAge, int baseResource, int randomExtra, int fullBonus, int resetAge, List<TagKey<Block>> soil) {
            this.growChance = growChance;
            this.lightMinimum = lightMinimum;
            this.damageSource = damageSource;
            this.matureAge = matureAge;
            this.baseResource = baseResource;
            this.randomExtra = randomExtra;
            this.fullBonus = fullBonus;
            this.resetAge = resetAge;
            this.soil = soil;
        }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private int growChance = 5;
            private int lightMinimum = 9;
            private DamageSource damageSource = DamageSource.SWEET_BERRY_BUSH;
            private int matureAge = 2;
            private int baseResource = 1;
            private int randomExtra = 1;
            private int fullBonus = 1;
            private int resetAge = 1;
            private List<TagKey<Block>> soils = List.of(BlockTags.DIRT);

            private Builder(){
            }

            public Builder setDamageSource(@Nullable DamageSource b) { damageSource = b; return this; }
            public Builder setMinLight(int b) { lightMinimum = b; return this; }
            public Builder setGrowChance(int b) { growChance = b; return this; }
            public Builder setMatureAge(int b) { matureAge = b; return this; }
            public Builder setBaseResource(int b) { baseResource = b; return this; }
            public Builder setRandomExtra(int b) { randomExtra = b; return this; }
            public Builder setFullBonus(int b) { fullBonus = b; return this; }
            public Builder setResetAge(int b) { resetAge = b; return this; }
            public Builder setSoilTag(TagKey<Block> b) { return setSoilTags(List.of(b));}
            public Builder setSoilTags(List<TagKey<Block>> b) { soils = b; return this; }
            public BushProperties make() { return new BushProperties(growChance, lightMinimum, damageSource, matureAge, baseResource, randomExtra, fullBonus, resetAge, soils); };

        }
    }

    public static class Age3 extends CustomBushCropBlock {
        private static final int MAX_AGE = 3;
        public static final IntegerProperty AGE = BlockStateProperties.AGE_3;
        public Age3(Properties properties, RegistryObject<Item> berry, BushProperties bushProperties) { super(properties, berry, bushProperties); }
        public Age3(Properties properties, RegistryObject<Item> berry) { super(properties, berry); }
        public IntegerProperty getAgeProperty() { return AGE; }
        public int getMaxAge() { return MAX_AGE; }
    }

    public static class Age5 extends CustomBushCropBlock {
        private static final int MAX_AGE = 5;
        public static final IntegerProperty AGE = BlockStateProperties.AGE_5;
        public Age5(Properties properties, RegistryObject<Item> berry, BushProperties bushProperties) { super(properties, berry, bushProperties); }
        public Age5(Properties properties, RegistryObject<Item> berry) { super(properties, berry); }
        public IntegerProperty getAgeProperty() { return AGE; }
        public int getMaxAge() { return MAX_AGE; }
    }
}
