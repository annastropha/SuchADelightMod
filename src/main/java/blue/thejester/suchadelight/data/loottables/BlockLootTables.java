package blue.thejester.suchadelight.data.loottables;

import blue.thejester.suchadelight.common.registry.SADBlocks;
import blue.thejester.suchadelight.common.registry.SADItems;
import com.google.common.collect.ImmutableList;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLoot;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;
import oshi.util.tuples.Pair;

import java.util.List;

public class BlockLootTables extends BlockLoot {

    private final List<Pair<RegistryObject<Block>, LootTable.Builder>> allBlocks = ImmutableList.of(
            singleItemPair(SADBlocks.BEANS_SACK),
            singleItemPair(SADBlocks.CINNAMON_SACK),
            singleItemPair(SADBlocks.PEANUT_SACK),
            singleItemPair(SADBlocks.TEA_SACK),
            singleItemPair(SADBlocks.OLIVES_CASK),
            singleItemPair(SADBlocks.CUCUMBER_CRATE),
            singleItemPair(SADBlocks.EGGPLANT_CRATE),
            singleItemPair(SADBlocks.CORN_CRATE),
            singleItemPair(SADBlocks.PEPPER_CRATE),
            singleItemPair(SADBlocks.PINEAPPLE_CRATE),
            singleItemPair(SADBlocks.CINNAMON_DOOR),
            singleItemPair(SADBlocks.CINNAMON_TRAPDOOR),
            singleItemPair(SADBlocks.CINNAMON_PLANKS),
            singleItemPair(SADBlocks.CINNAMON_LOG),
            singleItemPair(SADBlocks.CINNAMON_WOOD),
            singleItemPair(SADBlocks.CINNAMON_TRAPDOOR),
            singleItemPair(SADBlocks.CINNAMON_BUTTON),
            singleItemPair(SADBlocks.CINNAMON_PRESSURE_PLATE),
            singleItemPair(SADBlocks.CINNAMON_LADDER),
            singleItemPair(SADBlocks.KEG),
            singleItemPair(SADBlocks.LAVA_LILY),
            p(SADBlocks.CINNAMON_DOOR, createDoorTable(SADBlocks.CINNAMON_DOOR.get())),
            singleItemPair(SADBlocks.CINNAMON_SAPLING),
            singleItemPair(SADBlocks.STRIPPED_CINNAMON_LOG),
            singleItemPair(SADBlocks.STRIPPED_CINNAMON_WOOD),
            p(SADBlocks.CORN_CROP_BOTTOM, createSingleItemTable(SADItems.CORN_KERNELS.get()))
    );

    private static Pair<RegistryObject<Block>, LootTable.Builder> singleItemPair(RegistryObject<Block> b) {
        return p(b,createSingleItemTable(b.get()));
    }

    private static Pair<RegistryObject<Block>, LootTable.Builder> p(RegistryObject<Block> r, LootTable.Builder l) {
        return new Pair<>(r, l);
    }

    @Override
    protected void addTables() {
        for(Pair<RegistryObject<Block>, LootTable.Builder> p : allBlocks) {
            this.add(p.getA().get(), p.getB());
        }
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return allBlocks.stream().map((it) -> it.getA().get()).toList();
    }
}
