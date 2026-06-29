package blue.thejester.suchadelight.common.blocks.feasts;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import vectorwing.farmersdelight.common.block.FeastBlock;

import java.util.HashMap;
import java.util.function.Supplier;

public class PineappleCurryRiceBlock extends FeastBlock {


    protected static final VoxelShape[] SHAPES;

    public PineappleCurryRiceBlock(Properties properties, Supplier<Item> servingItem, boolean hasLeftovers) {
        super(properties, servingItem, hasLeftovers);
    }

    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[(Integer)state.getValue(SERVINGS)];
    }

    static {
        SHAPES = new VoxelShape[]{
                Block.box(2.0, 0.0, 2.0, 14.0, 5.0, 14.0),
                Block.box(2.0, 0.0, 2.0, 14.0, 5.0, 14.0),
                Block.box(2.0, 0.0, 2.0, 14.0, 5.0, 14.0),
                Block.box(2.0, 0.0, 2.0, 14.0, 6.0, 14.0),
                Block.box(2.0, 0.0, 2.0, 14.0, 8.0, 14.0)};
    }
}