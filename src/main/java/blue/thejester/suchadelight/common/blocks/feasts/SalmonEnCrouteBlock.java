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

public class SalmonEnCrouteBlock extends FeastBlock {

    protected static final HashMap<Direction, HashMap<Integer, VoxelShape>> SHAPES = new HashMap<>();

    private static final VoxelShape PLATE_SHAPE = Block.box(1.0, 0.0, 1.0, 15.0, 2.0, 15.0);

    public SalmonEnCrouteBlock(Properties properties, Supplier<Item> servingItem, boolean hasLeftovers) {
        super(properties, servingItem, hasLeftovers);
    }

    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(FACING)).get(state.getValue(SERVINGS));
    }

    static {
        SHAPES.put(Direction.EAST, new HashMap<>());
        SHAPES.put(Direction.WEST, new HashMap<>());
        SHAPES.put(Direction.NORTH, new HashMap<>());
        SHAPES.put(Direction.SOUTH, new HashMap<>());
        SHAPES.get(Direction.EAST).put(0, PLATE_SHAPE);
        SHAPES.get(Direction.EAST).put(1, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(3.0, 2.0, 11.0, 13.0, 5.0, 14.0), BooleanOp.OR));
        SHAPES.get(Direction.EAST).put(2, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(3.0, 2.0, 8.0, 13.0, 5.0, 14.0), BooleanOp.OR));
        SHAPES.get(Direction.EAST).put(3, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(3.0, 2.0, 5.0, 13.0, 5.0, 14.0), BooleanOp.OR));
        SHAPES.get(Direction.EAST).put(4, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(3.0, 2.0, 2.0, 13.0, 5.0, 14.0), BooleanOp.OR));
        SHAPES.get(Direction.WEST).put(0, PLATE_SHAPE);
        SHAPES.get(Direction.WEST).put(1, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(3.0, 2.0, 2.0, 13.0, 5.0, 5.0), BooleanOp.OR));
        SHAPES.get(Direction.WEST).put(2, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(3.0, 2.0, 2.0, 13.0, 5.0, 8.0), BooleanOp.OR));
        SHAPES.get(Direction.WEST).put(3, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(3.0, 2.0, 2.0, 13.0, 5.0, 11.0), BooleanOp.OR));
        SHAPES.get(Direction.WEST).put(4, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(3.0, 2.0, 2.0, 13.0, 5.0, 14.0), BooleanOp.OR));
        SHAPES.get(Direction.NORTH).put(0, PLATE_SHAPE);
        SHAPES.get(Direction.NORTH).put(1, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(11.0, 2.0, 3.0, 14.0, 5.0, 13.0), BooleanOp.OR));
        SHAPES.get(Direction.NORTH).put(2, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(8.0, 2.0, 3.0, 14.0, 5.0, 13.0), BooleanOp.OR));
        SHAPES.get(Direction.NORTH).put(3, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(5.0, 2.0, 3.0, 14.0, 5.0, 13.0), BooleanOp.OR));
        SHAPES.get(Direction.NORTH).put(4, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(2.0, 2.0, 3.0, 14.0, 5.0, 13.0), BooleanOp.OR));
        SHAPES.get(Direction.SOUTH).put(0, PLATE_SHAPE);
        SHAPES.get(Direction.SOUTH).put(1, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(2.0, 2.0, 3.0, 5.0, 5.0, 13.0), BooleanOp.OR));
        SHAPES.get(Direction.SOUTH).put(2, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(2.0, 2.0, 3.0, 8.0, 5.0, 13.0), BooleanOp.OR));
        SHAPES.get(Direction.SOUTH).put(3, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(2.0, 2.0, 3.0, 11.0, 5.0, 13.0), BooleanOp.OR));
        SHAPES.get(Direction.SOUTH).put(4, Shapes.joinUnoptimized(PLATE_SHAPE,
                Block.box(2.0, 2.0, 3.0, 14.0, 5.0, 13.0), BooleanOp.OR));
    }
}