package blue.thejester.suchadelight.common.world.tree;

import blue.thejester.suchadelight.common.blocks.OlivesBlock;
import blue.thejester.suchadelight.common.registry.SADBlocks;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.WeepingVinesFeature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.material.Material;

//Nabbed pretty much wholesale from Minecraft code
public class OliveFungusFeature extends Feature<NoneFeatureConfiguration> {
    private static final float HUGE_PROBABILITY = 0.06F;

    public OliveFungusFeature(Codec<NoneFeatureConfiguration> p_65922_) {
        super(p_65922_);
    }

    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> p_159878_) {
        WorldGenLevel worldgenlevel = p_159878_.level();
        BlockPos blockpos = p_159878_.origin();
        RandomSource randomsource = p_159878_.random();
        ChunkGenerator chunkgenerator = p_159878_.chunkGenerator();
        Block block = Blocks.CRIMSON_NYLIUM;
        BlockPos blockpos1 = null;
        BlockState blockstate = worldgenlevel.getBlockState(blockpos.below());
        if (blockstate.is(block)) {
            blockpos1 = blockpos;
        }

        if (blockpos1 == null) {
            return false;
        } else {
            int i = Mth.nextInt(randomsource, 4, 13);
            if (randomsource.nextInt(12) == 0) {
                i *= 2;
            }

            int j = chunkgenerator.getGenDepth();
            if (blockpos1.getY() + i + 1 >= j) {
                return false;
            }

            boolean flag = randomsource.nextFloat() < 0.06F;
            worldgenlevel.setBlock(blockpos, Blocks.AIR.defaultBlockState(), 4);
            this.placeStem(worldgenlevel, randomsource, blockpos1, i, flag);
            this.placeHat(worldgenlevel, randomsource, blockpos1, i, flag);
            return true;
        }
    }

    private static boolean isReplaceable(LevelAccessor p_65924_, BlockPos p_65925_, boolean p_65926_) {
        return p_65924_.isStateAtPosition(p_65925_, (p_65966_) -> {
            Material material = p_65966_.getMaterial();
            return p_65966_.getMaterial().isReplaceable() || p_65926_ && material == Material.PLANT;
        });
    }

    private void placeStem(LevelAccessor p_225058_, RandomSource p_225059_, BlockPos p_225061_, int p_225062_, boolean p_225063_) {
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();
        BlockState blockstate = Blocks.CRIMSON_STEM.defaultBlockState();
        int i = p_225063_ ? 1 : 0;

        for(int j = -i; j <= i; ++j) {
            for(int k = -i; k <= i; ++k) {
                boolean flag = p_225063_ && Mth.abs(j) == i && Mth.abs(k) == i;

                for(int l = 0; l < p_225062_; ++l) {
                    blockpos$mutableblockpos.setWithOffset(p_225061_, j, l, k);
                    if (isReplaceable(p_225058_, blockpos$mutableblockpos, true)) {
                        if (flag) {
                            if (p_225059_.nextFloat() < 0.1F) {
                                this.setBlock(p_225058_, blockpos$mutableblockpos, blockstate);
                            }
                        } else {
                            this.setBlock(p_225058_, blockpos$mutableblockpos, blockstate);
                        }
                    }
                }
            }
        }

    }

    private void placeHat(LevelAccessor level, RandomSource rng, BlockPos position, int treeHeight, boolean randomFlag) {
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();
        int i = Math.min(rng.nextInt(1 + treeHeight / 3) + 5, treeHeight);
        int j = treeHeight - i;

        for(int k = j; k <= treeHeight; ++k) {
            int radius = k < treeHeight - rng.nextInt(3) ? 2 : 1;
            if (i > 8 && k < j + 4) {
                radius = 3;
            }

            if (randomFlag) {
                ++radius;
            }

            for(int i1 = -radius; i1 <= radius; ++i1) {
                for(int j1 = -radius; j1 <= radius; ++j1) {
                    boolean flag1 = i1 == -radius || i1 == radius;
                    boolean flag2 = j1 == -radius || j1 == radius;
                    boolean flag3 = !flag1 && !flag2 && k != treeHeight;
                    boolean flag4 = flag1 && flag2;
                    boolean flag5 = k < j + 3;
                    blockpos$mutableblockpos.setWithOffset(position, i1, k, j1);
                    if (isReplaceable(level, blockpos$mutableblockpos, false)) {

                        if (flag5) {
                            if (!flag3) {
                                this.placeHatDropBlock(level, rng, blockpos$mutableblockpos, Blocks.NETHER_WART_BLOCK.defaultBlockState());
                            }
                        } else if (flag3) {
                            this.placeHatBlock(level, rng, blockpos$mutableblockpos, 0.1F, 0.2F, 0.1F);
                        } else if (flag4) {
                            this.placeHatBlock(level, rng, blockpos$mutableblockpos, 0.01F, 0.7F, 0.083F);
                        } else {
                            this.placeHatBlock(level, rng, blockpos$mutableblockpos, 5.0E-4F, 0.98F, 0.07F);
                        }
                    }
                }
            }
        }

    }

    private void placeHatBlock(LevelAccessor levelAccessor, RandomSource rng, BlockPos.MutableBlockPos position, float p_225054_, float p_225055_, float p_225056_) {
        if (rng.nextFloat() < p_225054_) {
            this.setBlock(levelAccessor, position, Blocks.SHROOMLIGHT.defaultBlockState());
        } else if (rng.nextFloat() < p_225055_) {
            this.setBlock(levelAccessor, position, Blocks.NETHER_WART_BLOCK.defaultBlockState());
            if (rng.nextFloat() < p_225056_) {
                tryPlaceOlives(position, levelAccessor, rng);
            }
        }

    }

    private void placeHatDropBlock(LevelAccessor levelAccessor, RandomSource rng, BlockPos position, BlockState state) {
        if (levelAccessor.getBlockState(position.below()).is(state.getBlock())) {
            this.setBlock(levelAccessor, position, state);
        } else if ((double)rng.nextFloat() < 0.15D) {
            this.setBlock(levelAccessor, position, state);
            if (rng.nextInt(11) == 0) {
                tryPlaceOlives(position, levelAccessor, rng);
            }
        }

    }
    private static void tryPlaceOlives(BlockPos blockPos, LevelAccessor levelAccessor, RandomSource rng) {
        BlockPos below = blockPos.below();
        if (levelAccessor.isEmptyBlock(below)) {
            levelAccessor.setBlock(below,
                    SADBlocks.OLIVE_VINE.get().defaultBlockState()
                            .setValue(OlivesBlock.AGE, rng.nextInt(OlivesBlock.MAX_AGE/2)), 2);
        }
    }
}