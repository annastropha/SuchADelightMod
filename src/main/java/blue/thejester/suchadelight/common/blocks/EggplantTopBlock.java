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
import net.minecraft.world.item.Item;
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

import java.util.function.Supplier;

public class EggplantTopBlock extends CropBlock {
    public EggplantTopBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(this.getAgeProperty(),0)
                .setValue(this.getRotProperty(), 0));
    }
    public static final int MAX_AGE = 3;
    public static final IntegerProperty AGE = BlockStateProperties.AGE_3;
    public static final int MAX_ROT = 5;
    public static final IntegerProperty ROT = IntegerProperty.create("rot", 0, MAX_ROT);

    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return MAX_AGE;
    }

    public boolean isMaxAge(BlockState state) {
        return state.getValue(this.getAgeProperty()) >= this.getMaxAge();
    }

    public IntegerProperty getRotProperty() {
        return ROT;
    }

    public int getMaxRot() {
        return MAX_ROT;
    }

    protected int getRot(BlockState state) {
        return state.getValue(getRotProperty());
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return this.isRandomlyTicking;
    }
    private static final VoxelShape[] SHAPE_BY_AGE = new VoxelShape[]{
            Block.box(4.0D, 0.0D, 4.0D, 12.0D, 10.0D, 12.0D),
            Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D)};


    protected ItemLike getBaseSeedId() {
        return SADItems.EGGPLANT_SEEDS.get();
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos position, RandomSource rng) {
        if ( ! level.isAreaLoaded(position, 1)) return;
        if ( level.getRawBrightness(position, 0) < 9) return;
        if (rng.nextInt(2) == 0) return;
        int rot = getRot(state);
        if (rot == getMaxRot()) return;
        int age = getAge(state);
        float f = getGrowthSpeed(this, level, position.below());
        if (ForgeHooks.onCropsGrowPre(level, position, state, rng.nextInt((int)(25.0F / f) + 1) == 0)) {
            if (age >= getMaxAge()) {
                if (rot >= getMaxRot() - 1) {
                    level.setBlock(position, state.setValue(getRotProperty(), getMaxRot()), 2);
                    dropEggplantSeeds(level, position);
                } else {
                    level.setBlock(position, this.getStateForAge(getMaxAge()).setValue(getRotProperty(), rot + 1), 2);
                }
            } else {
                level.setBlock(position, this.getStateForAge(age + 1), 2);
            }
            ForgeHooks.onCropsGrowPost(level, position, state);
        }
        ForgeHooks.onCropsGrowPost(level, position, state);
    }

    private void dropEggplantSeeds(ServerLevel level, BlockPos position) {
        ItemStack drop = new ItemStack(SADItems.EGGPLANT_SEEDS.get());
        float f = EntityType.ITEM.getHeight() / 2.0F;
        double d0 = (double)((float)position.getX() + 0.5F) + Mth.nextDouble(level.random, -0.25D, 0.25D);
        double d1 = (double)((float)position.getY() + 0.5F) + Mth.nextDouble(level.random, -0.25D, 0.25D) - (double)f;
        double d2 = (double)((float)position.getZ() + 0.5F) + Mth.nextDouble(level.random, -0.25D, 0.25D);
        if (!level.isClientSide && !drop.isEmpty() && level.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS) && !level.restoringBlockSnapshots) {
            ItemEntity entity = new ItemEntity(level, d0, d1, d2, drop);
            entity.lifespan = 600;
            entity.setDefaultPickUpDelay();
            level.addFreshEntity(entity);
        }
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader worldIn, BlockPos pos) {
        BlockState downState = worldIn.getBlockState(pos.below());
        return downState.is(SADBlocks.EGGPLANT_CROP_BOTTOM.get());
    }

    public VoxelShape getShape(BlockState p_49672_, BlockGetter p_49673_, BlockPos p_49674_, CollisionContext p_49675_) {
        return SHAPE_BY_AGE[Math.min(1, p_49672_.getValue(this.getAgeProperty()))];
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> def) {
        def.add(AGE);
        def.add(ROT);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos position, Player player, InteractionHand hand, BlockHitResult hitRes) {
        int age = getAge(state);
        int rot = getRot(state);
        boolean mature = age == getMaxAge();
        boolean rotted = rot == getMaxRot();
        if (!rotted && !mature && player.getItemInHand(hand).getItem() == Items.BONE_MEAL) {
            return InteractionResult.PASS;
        } else if (!rotted && mature) {
            int dropCount = 5 + level.random.nextInt(2) - rot;
            popResource(level, position, new ItemStack(SADItems.EGGPLANT.get(), dropCount));
            level.playSound(null, position, SoundEvents.CROP_BREAK, SoundSource.BLOCKS, 1.0F, 0.8F + level.random.nextFloat() * 0.4F);
            level.setBlock(position, state.setValue(AGE, 0).setValue(ROT, 0), 2);
            return InteractionResult.sidedSuccess(level.isClientSide);
        } else {
            return super.use(state, level, position, player, hand, hitRes);
        }
    }
}
