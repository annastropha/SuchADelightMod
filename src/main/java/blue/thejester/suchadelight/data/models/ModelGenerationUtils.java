package blue.thejester.suchadelight.data.models;

import blue.thejester.suchadelight.SuchADelight;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;

public interface ModelGenerationUtils {

    static final String ITEM_PATH = "item/";
    static final String BLOCK_PATH = "block/";

    default ResourceLocation itemResourcePath(String itemname) {
        return new ResourceLocation(SuchADelight.MODID, ITEM_PATH + itemname);
    }
    default ResourceLocation CookedItemResourcePath(String itemname) {
        return new ResourceLocation(SuchADelight.MODID, ITEM_PATH + "cooked/" + itemname);
    }

    default ResourceLocation itemResourcePath(Item item) {
        return itemResourcePath(getItemName(item));
    }

    default ResourceLocation blockResourcePath(String name) {
        return new ResourceLocation(SuchADelight.MODID, BLOCK_PATH + name);
    }

    default ResourceLocation blockResourcePath(Block block) {
        return blockResourcePath(getBlockName(block));
    }

    default String getItemName(Item item) {
        return ForgeRegistries.ITEMS.getKey(item).getPath();
    }

    default String getBlockName(Block b) {
        return ForgeRegistries.BLOCKS.getKey(b).getPath();
    }

}
