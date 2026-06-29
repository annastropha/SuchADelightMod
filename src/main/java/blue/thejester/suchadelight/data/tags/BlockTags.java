package blue.thejester.suchadelight.data.tags;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.registry.SADBlocks;
import blue.thejester.suchadelight.common.registry.SADItems;
import blue.thejester.suchadelight.common.registry.SADTags;
import net.minecraft.core.Registry;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.tags.BlockTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.data.ExistingFileHelper;
import vectorwing.farmersdelight.common.tag.ModTags;

import javax.annotation.Nullable;

public class BlockTags extends BlockTagsProvider
{
    public BlockTags(DataGenerator generatorIn, @Nullable ExistingFileHelper existingFileHelper) {
        super(generatorIn, SuchADelight.MODID, existingFileHelper);
    }

    @Override
    protected void addTags() {
        this.registerModTags();
        this.registerBlockMineables();
        this.registerMinecraftTags();
        this.registerFDTags();
        this.registerOtherTags();
    }

    private void registerModTags() {
        tag(SADTags.PINEAPPLE_SOIL).addTag(net.minecraft.tags.BlockTags.NYLIUM).add(Blocks.MAGMA_BLOCK);
        tag(SADTags.MINEABLE_WITH_HOVEL)
                .addTag(net.minecraft.tags.BlockTags.MINEABLE_WITH_HOE)
                .addTag(net.minecraft.tags.BlockTags.MINEABLE_WITH_SHOVEL);
    }

    private void registerOtherTags() {
        tag(TagKey.create(Registry.BLOCK_REGISTRY,
                new ResourceLocation("quark", "ladders"))
        ).add(SADBlocks.CINNAMON_LADDER.get());
    }

    protected void registerBlockMineables() {
        tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_AXE).add(
                SADBlocks.CORN_CRATE.get(),
                SADBlocks.CUCUMBER_CRATE.get(),
                SADBlocks.EGGPLANT_CRATE.get(),
                SADBlocks.PEPPER_CRATE.get(),
                SADBlocks.PINEAPPLE_CRATE.get(),
                SADBlocks.OLIVES_CASK.get(),
                SADBlocks.MYSTIC_CASK_BLACK.get(),
                SADBlocks.MYSTIC_CASK_WHITE.get(),
                SADBlocks.MYSTIC_CASK_RED.get(),
                SADBlocks.MYSTIC_CASK_GOLD.get(),
                SADBlocks.MYSTIC_CASK_BLUE.get(),
                SADBlocks.BEAN_VINE.get(),
                SADBlocks.CINNAMON_LOG.get(),
                SADBlocks.CINNAMON_DOOR.get(),
                SADBlocks.CINNAMON_WOOD.get(),
                SADBlocks.CINNAMON_PLANKS.get(),
                SADBlocks.CINNAMON_TRAPDOOR.get(),
                SADBlocks.CINNAMON_BUTTON.get(),
                SADBlocks.CINNAMON_LADDER.get(),
                SADBlocks.STRIPPED_CINNAMON_LOG.get(),
                SADBlocks.STRIPPED_CINNAMON_WOOD.get(),
                SADBlocks.KEG.get()
        );
        tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_HOE).add(
                SADBlocks.BEANS_SACK.get(),
                SADBlocks.CINNAMON_SACK.get(),
                SADBlocks.PEANUT_SACK.get(),
                SADBlocks.TEA_SACK.get(),
                SADBlocks.CINNAMON_LEAVES.get()
        );
    }

    protected void registerMinecraftTags() {
        tag(net.minecraft.tags.BlockTags.CLIMBABLE).add(
                SADBlocks.CUCUMBER_VINE.get(),
                SADBlocks.BEAN_VINE.get(),
                SADBlocks.CINNAMON_LADDER.get());
        tag(net.minecraft.tags.BlockTags.LOGS).add(
                SADBlocks.CINNAMON_LOG.get(),
                SADBlocks.CINNAMON_WOOD.get(),
                SADBlocks.STRIPPED_CINNAMON_LOG.get(),
                SADBlocks.STRIPPED_CINNAMON_WOOD.get());
        tag(net.minecraft.tags.BlockTags.CROPS).add(
                SADBlocks.EGGPLANT_CROP_TOP.get(),
                SADBlocks.CUCUMBER_VINE.get(),
                SADBlocks.CORN_CROP_TOP.get(),
                SADBlocks.PEPPER_CROP.get(),
                SADBlocks.PEANUT_CROP.get(),
                SADBlocks.PINEAPPLE_SHRUB.get(),
                SADBlocks.TEA_SHRUB.get(),
                SADBlocks.OLIVE_VINE.get(),
                SADBlocks.MYSTIC_FRUIT.get(),
                SADBlocks.MYSTIC_FRUIT_RED.get(),
                SADBlocks.MYSTIC_FRUIT_WHITE.get(),
                SADBlocks.MYSTIC_FRUIT_BLACK.get(),
                SADBlocks.MYSTIC_FRUIT_GOLD.get(),
                SADBlocks.MYSTIC_FRUIT_BLUE.get());
        tag(net.minecraft.tags.BlockTags.SMALL_FLOWERS).add(
                SADBlocks.WILD_EGGPLANT.get(),
                SADBlocks.WILD_PEPPERS.get(),
                SADBlocks.WILD_PINEAPPLE.get(),
                SADBlocks.WILD_PEANUT.get());
        tag(net.minecraft.tags.BlockTags.TALL_FLOWERS).add(
                SADBlocks.WILD_CUCUMBER.get());
        tag(net.minecraft.tags.BlockTags.PLANKS).add(
                SADBlocks.CINNAMON_PLANKS.get());
        tag(net.minecraft.tags.BlockTags.WOODEN_BUTTONS).add(
                SADBlocks.CINNAMON_BUTTON.get());
        tag(net.minecraft.tags.BlockTags.WOODEN_DOORS).add(
                SADBlocks.CINNAMON_DOOR.get());
        tag(net.minecraft.tags.BlockTags.WOODEN_TRAPDOORS).add(
                SADBlocks.CINNAMON_TRAPDOOR.get());
        tag(net.minecraft.tags.BlockTags.WOODEN_PRESSURE_PLATES).add(
                SADBlocks.CINNAMON_PRESSURE_PLATE.get());
        tag(net.minecraft.tags.BlockTags.SAPLINGS).add(
                SADBlocks.CINNAMON_SAPLING.get());
        tag(net.minecraft.tags.BlockTags.LOGS).add(
                SADBlocks.CINNAMON_LOG.get(),
                SADBlocks.CINNAMON_WOOD.get(),
                SADBlocks.STRIPPED_CINNAMON_LOG.get(),
                SADBlocks.STRIPPED_CINNAMON_WOOD.get());
        tag(net.minecraft.tags.BlockTags.LEAVES).add(
                SADBlocks.CINNAMON_LEAVES.get());
    }

    protected void registerFDTags() {
        tag(ModTags.WILD_CROPS).add(
                SADBlocks.WILD_EGGPLANT.get(),
                SADBlocks.WILD_CUCUMBER.get(),
                SADBlocks.WILD_PINEAPPLE.get(),
                SADBlocks.WILD_PEANUT.get(),
                SADBlocks.WILD_PEPPERS.get());
    }
}
