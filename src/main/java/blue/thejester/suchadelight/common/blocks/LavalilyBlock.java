package blue.thejester.suchadelight.common.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WaterlilyBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

public class LavalilyBlock extends WaterlilyBlock {
    private boolean allowWaterToo;

    public LavalilyBlock(Properties p_58162_, boolean allowWaterToo) {
        super(p_58162_);
        this.allowWaterToo = allowWaterToo;
    }

    protected boolean mayPlaceOn(BlockState state, BlockGetter blockGetter, BlockPos position) {
        FluidState fluidstate = blockGetter.getFluidState(position);
        FluidState fluidstate1 = blockGetter.getFluidState(position.above());
        return (
                fluidstate.getType() == Fluids.LAVA
                        || state.is(Blocks.MAGMA_BLOCK)
                        || (allowWaterToo && super.mayPlaceOn(state, blockGetter, position)))
                && fluidstate1.getType() == Fluids.EMPTY;
    }
}
