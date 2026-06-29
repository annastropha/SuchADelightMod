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

public class SchoolLunchPlatterBlock extends FeastBlock {

    protected static final HashMap<Direction, VoxelShape> SHAPES = new HashMap<>();

    private static final VoxelShape PLATE_SHAPE = Block.box(1.0, 0.0, 1.0, 15.0, 2.0, 15.0);

    public SchoolLunchPlatterBlock(Properties properties, Supplier<Item> servingItem, boolean hasLeftovers) {
        super(properties, servingItem, hasLeftovers);
    }

    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(FACING));
    }

    static {
        SHAPES.put(Direction.EAST, Shapes.joinUnoptimized(
                PLATE_SHAPE,
                Block.box(2.0, 2.0, 9.0, 14.0, 8.0, 14.0), BooleanOp.OR));
        SHAPES.put(Direction.NORTH, Shapes.joinUnoptimized(
                PLATE_SHAPE,
                Block.box(9.0, 2.0, 2.0, 14.0, 8.0, 14.0), BooleanOp.OR));
        SHAPES.put(Direction.WEST, Shapes.joinUnoptimized(
                PLATE_SHAPE,
                Block.box(2.0, 2.0, 2.0, 14.0, 8.0, 7.0), BooleanOp.OR));
        SHAPES.put(Direction.SOUTH, Shapes.joinUnoptimized(
                PLATE_SHAPE,
                Block.box(2.0, 2.0, 2.0, 7.0, 8.0, 14.0), BooleanOp.OR));
    }
}