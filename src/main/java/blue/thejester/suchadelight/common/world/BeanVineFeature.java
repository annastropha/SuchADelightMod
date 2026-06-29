package blue.thejester.suchadelight.common.world;

import blue.thejester.suchadelight.common.blocks.BeanVineBlock;
import blue.thejester.suchadelight.common.registry.SADBlocks;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class BeanVineFeature extends Feature<NoneFeatureConfiguration> {
        public BeanVineFeature(Codec<NoneFeatureConfiguration> codec) {
            super(codec);
        }

        public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
            WorldGenLevel worldgenlevel = ctx.level();
            BlockPos blockpos = ctx.origin();
            ctx.config();
            if (!worldgenlevel.isEmptyBlock(blockpos)) {
                return false;
            } else {
                for(Direction direction : Direction.values()) {
                    if (direction.getAxis().isHorizontal() && VineBlock.isAcceptableNeighbour(worldgenlevel, blockpos.relative(direction), direction)) {
                        worldgenlevel.setBlock(blockpos, SADBlocks.BEAN_VINE.get().defaultBlockState().setValue(BeanVineBlock.FACING, direction), 2);
                        return true;
                    }
                }

                return false;
            }
        }
    }