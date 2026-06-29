package blue.thejester.suchadelight.common.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.RegistryObject;

public class PepperCropBlock extends SixStageCropBlock{
    public PepperCropBlock(Properties p_52247_, RegistryObject<Item> seed) {
        super(p_52247_, seed);
    }



    public void randomTick(BlockState state, ServerLevel level, BlockPos position, RandomSource rng) {
        if (!level.isAreaLoaded(position, 1)) return; // Forge: prevent loading unloaded chunks when checking neighbor's light
        if (level.getRawBrightness(position, 0) >= 9) {
            int i = this.getAge(state);
            if (i < this.getMaxAge()) {
                float f = getGrowthSpeed(this, level, position);
                if (net.minecraftforge.common.ForgeHooks.onCropsGrowPre(level, position, state, rng.nextInt((int)(25.0F / f) + 1) == 0)) {
                    level.setBlock(position, this.getStateForAge(i + 1), 2);
                    net.minecraftforge.common.ForgeHooks.onCropsGrowPost(level, position, state);
                }
            }
        }
    }

    protected static float getGrowthSpeed(Block block, BlockGetter blockGetter, BlockPos position) {
        BlockPos blockpos = position.below();
        float growChance = (blockGetter.getBlockState(blockpos).isFertile(blockGetter, blockpos)) ? 16f : 8f;
        if ( ! blockGetter.getBlockState(position.north()).isAir()) growChance /= 2;
        if ( ! blockGetter.getBlockState(position.south()).isAir()) growChance /= 2;
        if ( ! blockGetter.getBlockState(position.east()).isAir()) growChance /= 2;
        if ( ! blockGetter.getBlockState(position.west()).isAir()) growChance /= 2;

        return growChance;
    }
}
