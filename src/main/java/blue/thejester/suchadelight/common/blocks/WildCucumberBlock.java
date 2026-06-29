package blue.thejester.suchadelight.common.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Property;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.stream.Stream;

public class WildCucumberBlock extends DoublePlantBlock {

    public static final DirectionProperty FACING = DirectionProperty.create("facing", Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST);;

    public WildCucumberBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(HALF, DoubleBlockHalf.LOWER).setValue(FACING, Direction.SOUTH));
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos blockpos = context.getClickedPos();
        Level level = context.getLevel();
        if ( ! (blockpos.getY() < level.getMaxBuildHeight() - 1 && level.getBlockState(blockpos.above()).canBeReplaced(context))) {
            return null;
        }
        Direction direction = findLog(blockpos.above(), level);
        if (direction == null) { return null; }
        return defaultBlockState().setValue(FACING, direction);
    }

    public void setPlacedBy(Level level, BlockPos position, BlockState state, LivingEntity livingEntity, ItemStack stack) {
        BlockPos topPosition = position.above();
        BlockState newState = state.setValue(HALF, DoubleBlockHalf.UPPER);

        level.setBlock(topPosition, copyWaterloggedFrom(level, topPosition, newState), 3);
    }



    public static void placeAt(LevelAccessor level, BlockState state, BlockPos position, int flags) {
        BlockPos above = position.above();

        Direction direction = findLog(above.above(), level);
        if (direction == null) { direction = Direction.SOUTH; }

        level.setBlock(position, copyWaterloggedFrom(level, position, state.setValue(HALF, DoubleBlockHalf.LOWER).setValue(FACING, direction)), flags);
        level.setBlock(above, copyWaterloggedFrom(level, above, state.setValue(HALF, DoubleBlockHalf.UPPER).setValue(FACING, direction)), flags);
    }
    private static Direction findLog(BlockPos above, LevelAccessor level) {
        Stream<Property.Value<Direction>> filtered = FACING.getAllValues().filter(
                it -> level.getBlockState(above.offset(it.value().getNormal())).is(BlockTags.LOGS));
        Optional<Property.Value<Direction>> opt = filtered.findAny();
        if (opt.isPresent()) {
            return opt.get().value();
        }
        return null;
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> p_52901_) {
        p_52901_.add(HALF).add(FACING);
    }
}
