package blue.thejester.suchadelight.data.models;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.registry.SADBlocks;
import blue.thejester.suchadelight.common.registry.SADItems;
import com.google.common.collect.Sets;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import vectorwing.farmersdelight.common.block.FeastBlock;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Items extends ItemModelProvider implements ModelGenerationUtils{

    public static final String GENERATED = "item/generated";

    public Items(DataGenerator generator, ExistingFileHelper existingFileHelper) {
        super(generator, SuchADelight.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        Set<Item> items = ForgeRegistries.ITEMS.getValues().stream().filter(item -> SuchADelight.MODID.equals(ForgeRegistries.ITEMS.getKey(item).getNamespace()))
                .collect(Collectors.toSet());

        //Sometimes manual is easier :)
        Set<Item> weball = Sets.newHashSet(
                SADItems.WILD_CUCUMBER.get(),
                SADItems.CINNAMON_TRAPDOOR.get(),
                SADItems.CINNAMON_LADDER.get(),
                SADItems.LAVA_PAD.get(),
                SADItems.KEG.get()
        );
        removeMatching(items, weball::contains);

        // Blocks with special item sprites
        Set<Item> spriteBlockItems = Sets.newHashSet(
                SADItems.WILD_EGGPLANT.get(),
                SADItems.CINNAMON_SAPLING.get(),
                SADItems.WILD_PEPPERS.get(),
                SADItems.WILD_PEANUT.get(),
                SADItems.WILD_PINEAPPLE.get()
        );
        removeMatching(items, spriteBlockItems::contains).forEach(item -> itemGeneratedModel(item, blockResourcePath(getItemName(item))));

        //Cooked food in a subdir
        Set<Item> foodCooked = Sets.newHashSet(
                SADItems.FRIED_CHICKEN_DINNER_BLOCK.get(),
                SADItems.SALMON_EN_CROUTE_BLOCK.get(),
                SADItems.ENCHILADAS_BLOCK.get(),
                SADItems.SCHOOL_LUNCH_PLATTER_BLOCK.get(),
                SADItems.PIZZA_TOWER_BLOCK.get(),
                SADItems.PINEAPPLE_CURRY_RICE_BLOCK.get(),
                SADItems.BLUE_CHEESE_SLICE.get(),
                SADItems.SLICE_OF_BUTTERSCOTCH_PIE.get(),
                SADItems.SLICE_OF_UPSIDE_DOWN_CAKE.get(),
                SADItems.CHEESE_SLICE.get(),
                SADItems.CHORAL_CHEESE_SLICE.get(),
                SADItems.CRIMSON_CHEESE_SLICE.get(),
                SADItems.PIZZA_SLICE.get(),
                SADItems.SALAMI_SLICES.get(),
                SADItems.KIMCHI.get(),
                SADItems.PICKLED_CORN.get(),
                SADItems.MYSTIC_JAM_BLUE.get(),
                SADItems.MYSTIC_WINE_BLUE.get(),
                SADItems.MYSTIC_JAM_BLACK.get(),
                SADItems.MYSTIC_WINE_BLACK.get(),
                SADItems.MYSTIC_JAM_GOLD.get(),
                SADItems.MYSTIC_WINE_GOLD.get(),
                SADItems.MYSTIC_JAM_RED.get(),
                SADItems.MYSTIC_WINE_RED.get(),
                SADItems.MYSTIC_JAM_WHITE.get(),
                SADItems.MYSTIC_WINE_WHITE.get(),
                SADItems.PINA_COLADA.get(),
                SADItems.BLACK_TEA.get(),
                SADItems.COFFEE.get(),
                SADItems.CRIMSON_TEA.get(),
                SADItems.GILDED_TEA.get(),
                SADItems.HONEY_TEA.get(),
                SADItems.SALT_TEA.get(),
                SADItems.SPICED_TEA.get(),
                SADItems.SUNSHINE_TEA.get(),
                SADItems.TEA_OF_THE_SEA.get(),
                SADItems.CORNED_BEEF.get(),
                SADItems.KIPPERS.get(),
                SADItems.SALAMI.get(),
                SADItems.CENTURY_EGG.get(),
                SADItems.BLUE_CHEESE_WHEEL.get(),
                SADItems.CHEESE_WHEEL.get(),
                SADItems.CHORAL_CHEESE_WHEEL.get(),
                SADItems.CRIMSON_CHEESE_WHEEL.get(),
                SADItems.PICKLED_BEETS.get(),
                SADItems.PICKLED_PEPPERS.get(),
                SADItems.PICKLES.get(),
                SADItems.SAUERKRAUT.get(),
                SADItems.NATTO.get(),
                SADItems.APPLESAUCE.get(),
                SADItems.BAKED_APPLES.get(),
                SADItems.BAKED_BEANS.get(),
                SADItems.CHILI.get(),
                SADItems.CORN_CHOWDER.get(),
                SADItems.CORN_PUDDING.get(),
                SADItems.EGGPLANT_BOLOGNESE.get(),
                SADItems.EGGPLANT_PARMESAN.get(),
                SADItems.MAYONNAISE.get(),
                SADItems.MINESTRONE_SOUP.get(),
                SADItems.PEANUT_BUTTER.get(),
                SADItems.PEPPER_STEAK.get(),
                SADItems.PUMPKIN_BEAN_SOUP.get(),
                SADItems.TABBOULEH.get(),
                SADItems.THREE_BEAN_SOUP.get(),
                SADItems.FRIED_CHICKEN_DINNER_PLATE.get(),
                SADItems.SALMON_EN_CROUTE_PLATE.get(),
                SADItems.OLIVE_TAPENADE.get(),
                SADItems.SLOPPY_JOE.get(),
                SADItems.QUICHE.get(),
                SADItems.OIL.get(),
                SADItems.PEANUT_MILK.get(),
                SADItems.FALAFEL.get(),
                SADItems.TORTILLA.get(),
                SADItems.PINEAPPLE_CURRY_RICE_SERVING.get(),
                SADItems.ENCHILADA.get(),
                SADItems.STUFFED_PEPPERS.get(),
                SADItems.UPSIDE_DOWN_CAKE.get(),
                SADItems.EGGPLANT_LASAGNA.get(),
                SADItems.SCHOOL_LUNCH.get(),
                SADItems.PIZZA_TOWER_TAKE.get(),
                SADItems.CINNAMON_ROLL.get(),
                SADItems.BUTTERSCOTCH_PIE.get(),
                SADItems.COFFEE_CAKE.get(),
                SADItems.FRUIT_TART.get(),
                SADItems.EGG_SALAD.get(),
                SADItems.GRANOLA.get(),
                SADItems.HUMMUS.get(),
                SADItems.MOUSSAKA.get(),
                SADItems.PASTA_SALAD.get(),
                SADItems.PINEAPPLE_SALSA.get(),
                SADItems.SALSA.get(),
                SADItems.SMOOTHIE_BOWL.get(),
                SADItems.SUMMER_SALAD.get(),
                SADItems.CHEESECAKE_EMPANADAS.get(),
                SADItems.CHICKPEA_CAKES.get(),
                SADItems.FRENCH_TOAST.get(),
                SADItems.CHEESE_BALLS.get(),
                SADItems.AUTUMN_ROLLS.get(),
                SADItems.TEA_SANDWICHES.get(),
                SADItems.CHOCOLATE_BARK.get(),
                SADItems.SNICKERDOODLE.get(),
                SADItems.BEEF_TACO.get(),
                SADItems.CORNBREAD.get(),
                SADItems.EGGPLANT_BURGER.get(),
                SADItems.ELOTES.get(),
                SADItems.FAJITAS.get(),
                SADItems.FISH_TACO.get(),
                SADItems.GYROS.get(),
                SADItems.HOT_DOG.get(),
                SADItems.MUFFULETTA.get(),
                SADItems.PBNJ.get(),
                SADItems.PEANUT_BUTTER_COOKIES.get(),
                SADItems.PEPPER_POPPER.get(),
                SADItems.PINEAPPLE_CHICKEN_SKEWER.get(),
                SADItems.PIZZA.get(),
                SADItems.SUPREME_BURGER.get(),
                SADItems.CORN_CHIPS.get(),
                SADItems.GRILLED_CORN.get(),
                SADItems.GRILLED_EGGPLANT.get(),
                SADItems.PICKLE_CHIPS.get(),
                SADItems.POPCORN.get(),
                SADItems.EGG_SUBSTITUTE.get()
                );
        removeMatching(items, foodCooked::contains).forEach(item -> itemGeneratedModel(item, CookedItemResourcePath(getItemName(item))));

        // Buttons
        Set<Item> buttons = Sets.newHashSet(
                SADItems.CINNAMON_BUTTON.get()
        );
        removeMatching(items, buttons::contains).forEach(item -> buttonInventory("cinnamon_button", blockResourcePath(SADBlocks.CINNAMON_PLANKS.get())));

        Set<Item> seeds = Sets.newHashSet(
                SADItems.EGGPLANT_SEEDS.get(),
                SADItems.CUCUMBER_SEEDS.get(),
                SADItems.CORN_KERNELS.get(),
                SADItems.BEANS.get(),
                SADItems.PEANUT.get(),
                SADItems.CINNAMON_DOOR.get(),
                SADItems.OLIVES.get(),
                SADItems.PEPPER_SEEDS.get(),
                SADItems.PINEAPPLE_HUSK.get(),
                SADItems.TEA_LEAVES.get(),
                SADItems.ANCIENT_SEED.get(),
                SADItems.MYSTIC_SEED_BLACK.get(),
                SADItems.MYSTIC_SEED_BLUE.get(),
                SADItems.MYSTIC_SEED_GOLD.get(),
                SADItems.MYSTIC_SEED_RED.get(),
                SADItems.MYSTIC_SEED_WHITE.get()
        );
        removeMatching(items, seeds::contains).forEach(item -> itemGeneratedModel(item, itemResourcePath(getItemName(item))));

        //Basic blocks
        removeMatching(items, i -> i instanceof BlockItem).forEach(item -> simpleBlockItemModel(item, ""));

        items.forEach(item -> itemGeneratedModel(item, itemResourcePath(getItemName(item))));
    }


    public static <T> Collection<T> removeMatching(Set<T> src, Predicate<T> pred) {
        List<T> ret = new ArrayList<>();

        src.forEach(it -> {
            if (pred.test(it)) ret.add(it);
        });
        src.removeIf(pred);

        if (ret.isEmpty()) {
            SuchADelight.LOGGER.warn("removeMatching predicate matched no items", new Throwable());
        }
        return ret;
    }

    public void simpleBlockItemModel(Item item, String suffix) {
        withExistingParent(getItemName(item), blockResourcePath(getItemName(item) + suffix));
    }

    private void itemGeneratedModel(Item item, ResourceLocation texturePath) {
        withExistingParent(getItemName(item), GENERATED).texture("layer0", texturePath);
    }
}
