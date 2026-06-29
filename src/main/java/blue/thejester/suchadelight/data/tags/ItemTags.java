package blue.thejester.suchadelight.data.tags;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.registry.SADItems;
import blue.thejester.suchadelight.common.registry.SADTags;
import com.teamabnormals.neapolitan.core.registry.NeapolitanItems;
import net.minecraft.core.Registry;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.tags.BlockTagsProvider;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.tag.ForgeTags;

public class ItemTags extends ItemTagsProvider
{

    public ItemTags(DataGenerator p_126530_, BlockTagsProvider p_126531_, @Nullable ExistingFileHelper existingFileHelper) {
        super(p_126530_, p_126531_, SuchADelight.MODID, existingFileHelper);
    }

    @Override
    protected void addTags() {
        this.registerModTags();
        this.registerMinecraftTags();
        this.registerForgeTags();
        this.registerOtherTags();
    }

    private void registerModTags() {
        tag(SADTags.CINNAMON_LOGS).add(
                SADItems.CINNAMON_LOG.get(),
                SADItems.CINNAMON_WOOD.get(),
                SADItems.STRIPPED_CINNAMON_LOG.get(),
                SADItems.STRIPPED_CINNAMON_WOOD.get());
        tag(SADTags.PINEAPPLE).add(
                SADItems.PINEAPPLE.get(),
                SADItems.PINEAPPLE_SLICES.get());
        tag(SADTags.CUCUMBER).add(
                SADItems.CUCUMBER.get(),
                SADItems.CHOPPED_CUCUMBER.get());
        tag(SADTags.SALAMI).add(
                SADItems.SALAMI.get(),
                SADItems.SALAMI_SLICES.get());
        tag(SADTags.JAM_FRUIT).add(
                Items.SWEET_BERRIES,
                Items.GLOW_BERRIES,
                Items.APPLE,
                NeapolitanItems.STRAWBERRIES.get());
        tag(SADTags.CHEESE).add(
                SADItems.CHEESE_WHEEL.get(),
                SADItems.CHEESE_SLICE.get(),
                SADItems.CRIMSON_CHEESE_WHEEL.get(),
                SADItems.CRIMSON_CHEESE_SLICE.get(),
                SADItems.CHORAL_CHEESE_SLICE.get(),
                SADItems.CHORAL_CHEESE_SLICE.get(),
                SADItems.BLUE_CHEESE_WHEEL.get(),
                SADItems.BLUE_CHEESE_SLICE.get());
    }


    protected void registerMinecraftTags() {
        tag(net.minecraft.tags.ItemTags.PLANKS).add(
                SADItems.CINNAMON_PLANKS.get());
        tag(net.minecraft.tags.ItemTags.WOODEN_BUTTONS).add(
                SADItems.CINNAMON_BUTTON.get());
        tag(net.minecraft.tags.ItemTags.WOODEN_DOORS).add(
                SADItems.CINNAMON_DOOR.get());
        tag(net.minecraft.tags.ItemTags.WOODEN_TRAPDOORS).add(
                SADItems.CINNAMON_TRAPDOOR.get());
        tag(net.minecraft.tags.ItemTags.WOODEN_PRESSURE_PLATES).add(
                SADItems.CINNAMON_PRESSURE_PLATE.get());
        tag(net.minecraft.tags.ItemTags.SAPLINGS).add(
                SADItems.CINNAMON_SAPLING.get());
        tag(net.minecraft.tags.ItemTags.LOGS).addTag(SADTags.CINNAMON_LOGS);
        tag(net.minecraft.tags.ItemTags.PIGLIN_LOVED).add(SADItems.GILDED_TEA.get());
    }

    protected void registerOtherTags() {
        tag(TagKey.create(Registry.ITEM_REGISTRY,
                new ResourceLocation("sapience", "piglin_barter"))
        ).add(SADItems.GILDED_TEA.get());
        tag(TagKey.create(Registry.ITEM_REGISTRY,
                new ResourceLocation("quark", "ladders"))
        ).add(SADItems.CINNAMON_LADDER.get());
    }
    protected void registerForgeTags() {

        tag(ForgeTags.BREAD).add(SADItems.CORNBREAD.get());
        tag(ForgeTags.EGGS).add(SADItems.EGG_SUBSTITUTE.get());
        tag(SADTags.Forge.CROP_BEAN).add(SADItems.BEANS.get());
        tag(SADTags.Forge.CROP_CORN).add(SADItems.CORN.get());
        tag(SADTags.Forge.CROP_CUCUMBER).add(SADItems.CUCUMBER.get());
        tag(SADTags.Forge.CROP_EGGPLANT).add(SADItems.EGGPLANT.get());
        tag(SADTags.Forge.CROP_OLIVE).add(SADItems.OLIVES.get());
        tag(SADTags.Forge.CROP_PEANUT).add(SADItems.PEANUT.get());
        tag(SADTags.Forge.CROP_PEPPER).add(SADItems.PEPPER.get());
        tag(SADTags.Forge.CROP_PINEAPPLE).add(SADItems.PINEAPPLE.get());
        tag(SADTags.Forge.CROP_TEA).add(SADItems.TEA_LEAVES.get());
        tag(ForgeTags.CROPS).addTags(
                SADTags.Forge.CROP_BEAN,
                SADTags.Forge.CROP_CORN,
                SADTags.Forge.CROP_CUCUMBER,
                SADTags.Forge.CROP_EGGPLANT,
                SADTags.Forge.CROP_OLIVE,
                SADTags.Forge.CROP_PEANUT,
                SADTags.Forge.CROP_PEPPER,
                SADTags.Forge.CROP_PINEAPPLE,
                SADTags.Forge.CROP_TEA
        );
        tag(ForgeTags.GRAIN).add(SADItems.CORN.get());
        tag(ForgeTags.MILK).add(SADItems.PEANUT_MILK.get());
        tag(ForgeTags.MILK_BOTTLE).add(SADItems.PEANUT_MILK.get());
        tag(SADTags.Forge.SEEDS_CORN).add(SADItems.CORN_KERNELS.get());
        tag(SADTags.Forge.SEEDS_CUCUMBER).add(SADItems.CUCUMBER_SEEDS.get());
        tag(SADTags.Forge.SEEDS_EGGPLANT).add(SADItems.EGGPLANT_SEEDS.get());
        tag(SADTags.Forge.SEEDS_PEPPER).add(SADItems.PEPPER_SEEDS.get());
        tag(ForgeTags.SEEDS).addTags(
                SADTags.Forge.SEEDS_CORN,
                SADTags.Forge.SEEDS_CUCUMBER,
                SADTags.Forge.SEEDS_EGGPLANT,
                SADTags.Forge.SEEDS_PEPPER
        );
        tag(SADTags.Forge.VEGETABLE_CORN).add(SADItems.CORN.get());
        tag(SADTags.Forge.VEGETABLE_CUCUMBER).add(SADItems.CUCUMBER.get());
        tag(SADTags.Forge.VEGETABLE_EGGPLANT).add(SADItems.EGGPLANT.get());
        tag(SADTags.Forge.VEGETABLE_PEPPER).add(SADItems.PEPPER.get());
        tag(ForgeTags.VEGETABLES).addTags(
                SADTags.Forge.VEGETABLE_CORN,
                SADTags.Forge.VEGETABLE_CUCUMBER,
                SADTags.Forge.VEGETABLE_EGGPLANT,
                SADTags.Forge.VEGETABLE_PEPPER
        );
        tag(ForgeTags.TOOLS_SHOVELS).add(
                SADItems.EDIBLE_SHOVEL_BLACK.get(),
                SADItems.EDIBLE_SHOVEL_BLUE.get(),
                SADItems.EDIBLE_SHOVEL_GOLD.get(),
                SADItems.EDIBLE_SHOVEL_RED.get(),
                SADItems.EDIBLE_SHOVEL_WHITE.get()
        );
    }
}
