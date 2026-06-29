package blue.thejester.suchadelight.common.blocks;

import blue.thejester.suchadelight.common.registry.SADBlocks;
import blue.thejester.suchadelight.common.registry.SADItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.common.ForgeHooks;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.block.TomatoVineBlock;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModSounds;
import vectorwing.farmersdelight.common.tag.ModTags;

import javax.annotation.Nullable;
import java.util.Random;

public class CucumberVineBlock extends TomatoVineBlock {
    public CucumberVineBlock(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        int age = state.getValue(getAgeProperty());
        boolean isMature = age == getMaxAge();
        if (!isMature && player.getItemInHand(hand).is(Items.BONE_MEAL)) {
            return InteractionResult.PASS;
        } else if (isMature) {
            int quantity = 1 + level.random.nextInt(2);
            popResource(level, pos, new ItemStack(SADItems.CUCUMBER.get(), quantity));

            level.playSound(null, pos, ModSounds.ITEM_TOMATO_PICK_FROM_BUSH.get(), SoundSource.BLOCKS, 1.0F, 0.8F + level.random.nextFloat() * 0.4F);
            level.setBlock(pos, state.setValue(getAgeProperty(), 0), 2);
            return InteractionResult.SUCCESS;
        } else {
            return super.use(state, level, pos, player, hand, hit);
        }
    }

    @Override
    public void attemptRopeClimb(ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextFloat() < 0.3F) {
            BlockPos posAbove = pos.above();
            BlockState stateAbove = level.getBlockState(posAbove);
            boolean canClimb = canClimb(stateAbove);
            if (canClimb) {
                int vineHeight;
                for (vineHeight = 1; level.getBlockState(pos.below(vineHeight)).is(this); ++vineHeight) {
                }
                if (vineHeight < 5) {
                    level.setBlockAndUpdate(posAbove, defaultBlockState().setValue(ROPELOGGED, true));
                }
            }
        }

    }

    @Override
    protected ItemLike getBaseSeedId() {
        return SADItems.CUCUMBER_SEEDS.get();
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos belowPos = pos.below();
        BlockState belowState = level.getBlockState(belowPos);

        if (state.getValue(TomatoVineBlock.ROPELOGGED)) {
            return belowState.is(SADBlocks.CUCUMBER_VINE.get()) && hasGoodCropConditions(level, pos);
        }

        return super.canSurvive(state, level, pos);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack stack) {
        boolean isRopelogged = state.getValue(TomatoVineBlock.ROPELOGGED);
        super.playerDestroy(level, player, pos, state, blockEntity, stack);

        if (isRopelogged) {
            destroyAndPlaceRope(level, pos);
        }
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.canSurvive(level, pos)) {
            level.destroyBlock(pos, true);
            if (state.getValue(TomatoVineBlock.ROPELOGGED)) {
                destroyAndPlaceRope(level, pos);
            }
        }
    }

    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.isAreaLoaded(pos, 1)) {
            if (level.getRawBrightness(pos, 0) >= 9) {
                int age = this.getAge(state);
                if (age < this.getMaxAge()) {
                    float speed = getGrowthSpeed(this, level, pos) ;
                    BlockState aboveBlock = level.getBlockState(pos.above());
                    boolean canClimb = canClimb(aboveBlock);
                    boolean bottom = ! state.getValue(ROPELOGGED);
                    if (bottom) {
                        if (canClimb) {
                            this.attemptRopeClimb(level, pos, random);
                            return;
                        }
                        speed /= 100f;
                    } else {
                        speed *= 2.5;
                    }
                    if (ForgeHooks.onCropsGrowPre(level, pos, state, random.nextInt((int)(25.0F / speed) + 1) == 0)) {
                        level.setBlock(pos, state.setValue(this.getAgeProperty(), age + 1), 2);
                        ForgeHooks.onCropsGrowPost(level, pos, state);
                    }
                }

                this.attemptRopeClimb(level, pos, random);
            }

        }
    }

    private static boolean canClimb(BlockState aboveBlock) {
        return Configuration.ENABLE_TOMATO_VINE_CLIMBING_TAGGED_ROPES.get() ? aboveBlock.is(ModTags.ROPES) : aboveBlock.is(ModBlocks.ROPE.get());
    }
}
