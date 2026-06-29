package blue.thejester.suchadelight.data.recipes;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.registry.SADItems;
import blue.thejester.suchadelight.common.registry.SADTags;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class CraftingRecipes extends Recipes {
    private CraftingRecipes(DataGenerator p_125973_) {
        super(p_125973_);
    }

    private static final Ingredient air = Ingredient.EMPTY;

    static void register(Consumer<FinishedRecipe> e) {
        planksFromLogs(e, SADItems.CINNAMON_PLANKS.get(), SADTags.CINNAMON_LOGS);
        woodFromLogs(e, SADItems.CINNAMON_WOOD.get(), SADItems.CINNAMON_LOG.get());
        woodFromLogs(e, SADItems.STRIPPED_CINNAMON_WOOD.get(), SADItems.STRIPPED_CINNAMON_LOG.get());
        doorBuilder(SADItems.CINNAMON_DOOR.get(), Ingredient.of(SADItems.CINNAMON_PLANKS.get())).unlockedBy("s", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.CINNAMON_PLANKS.get())).save(e);
        trapdoorBuilder(SADItems.CINNAMON_TRAPDOOR.get(), Ingredient.of(SADItems.CINNAMON_PLANKS.get())).unlockedBy("s", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.CINNAMON_PLANKS.get())).save(e);
        pressurePlate(e, SADItems.CINNAMON_PRESSURE_PLATE.get(), SADItems.CINNAMON_PLANKS.get());
        buttonBuilder(SADItems.CINNAMON_BUTTON.get(), Ingredient.of(SADItems.CINNAMON_PLANKS.get())).unlockedBy("s", ugh(SADItems.CINNAMON_PLANKS.get())).save(e);
        lazyShaped(e, SADItems.CINNAMON_LADDER.get(), 4, stick, air, stick, stick, Ingredient.of(SADItems.CINNAMON_PLANKS.get()), stick, stick, air, stick);

        lazyShaped(e, SADItems.KEG.get(), caskLog, caskSeal, caskLog, caskLog, water, caskLog, caskLog, caskLog, caskLog);

        reconstitutionRecipes(e);

        seedConvertRecipes(e);

        edibleShovelRecipes(e);

        storageRecipes(e);

        shapedCookingRecipes(e);

        shapelessCookingRecipes(e);
    }

    private static void reconstitutionRecipes(Consumer<FinishedRecipe> e) {
        reconstitute(e, SADItems.UPSIDE_DOWN_CAKE.get(), Ingredient.of(SADItems.SLICE_OF_UPSIDE_DOWN_CAKE.get()), 7, "recon_upsidedowncake");
        reconstitute(e, SADItems.BUTTERSCOTCH_PIE.get(), Ingredient.of(SADItems.SLICE_OF_BUTTERSCOTCH_PIE.get()), 4, "recon_buttpie");
        reconstitute(e, SADItems.CHEESE_WHEEL.get(), Ingredient.of(SADItems.CHEESE_SLICE.get()), 4, "recon_cheesea");
        reconstitute(e, SADItems.BLUE_CHEESE_WHEEL.get(), Ingredient.of(SADItems.BLUE_CHEESE_SLICE.get()), 4, "recon_cheeseb");
        reconstitute(e, SADItems.CHORAL_CHEESE_WHEEL.get(), Ingredient.of(SADItems.CHORAL_CHEESE_SLICE.get()), 4, "recon_cheesec");
        reconstitute(e, SADItems.CRIMSON_CHEESE_WHEEL.get(), Ingredient.of(SADItems.CRIMSON_CHEESE_SLICE.get()), 4, "recon_cheesed");
        reconstitute(e, SADItems.PIZZA.get(), Ingredient.of(SADItems.PIZZA_SLICE.get()), 4, "recon_pizz");
    }

    private static void reconstitute(Consumer<FinishedRecipe> e, Item result, Ingredient ingredient, int count, String name) {
        ShapelessRecipeBuilder.shapeless(result).unlockedBy("x", ugh(ingredient)).requires(ingredient, count).save(e, new ResourceLocation(SuchADelight.MODID, name));
    }
    private static void shapedCookingRecipes(Consumer<FinishedRecipe> e) {
        lazyShaped(e, SADItems.BUTTERSCOTCH_PIE.get(), cinnamon, cinnamon, cinnamon, egg, milk, egg, sugar, pie_crust, sugar);
        lazyShaped(e, SADItems.CINNAMON_ROLL.get(), 4, sugar, wheat, cinnamon, wheat, cinnamon, wheat, cinnamon, wheat, sugar);
        lazyShaped(e, SADItems.COFFEE_CAKE.get(), Items.SUGAR, air, wheat, air, sugar, cinnamon, sugar, air, wheat, air);
        lazyShaped(e, SADItems.EGGPLANT_LASAGNA.get(), pasta, tomato_sauce, pasta, eggplant, eggplant, eggplant, pasta, bowl, pasta);
        lazyShaped(e, SADItems.PIZZA_TOWER_BLOCK.get(), shroom_colony, pizza, onion, banana, pizza, salami, iron_bars, pizza, iron_bars);
        lazyShaped(e, SADItems.SCHOOL_LUNCH_PLATTER_BLOCK.get(), milk, chocolate, milk, pbnj, pizza, pbnj, cookie, bowl, cookie);
        lazyShaped(e, SADItems.UPSIDE_DOWN_CAKE.get(), wheat, wheat, wheat, sugar, egg, sugar, pineapple, milk, pineapple);
        lazyShaped(e, SADItems.PIZZA.get(), pineapple, bacon, pepper, cheese, tomato_sauce, cheese, dough, dough, dough);
    }

    private static void shapelessCookingRecipes(Consumer<FinishedRecipe> e) {
        lazyShapeless(e, Items.PUMPKIN_PIE, 0, egg, sugar, pumpkin_slice, pumpkin_slice);

        lazyShapeless(e, SADItems.AUTUMN_ROLLS.get(), 4, cinnamon, cinnamon, pumpkin, wheat, wheat, wheat, milk);
        lazyShapeless(e, SADItems.AUTUMN_ROLLS.get(), 4, "autumn_rolls_slices", cinnamon, cinnamon, pumpkin_slice, pumpkin_slice, wheat, wheat, wheat, milk);
        lazyShapeless(e, SADItems.BEEF_TACO.get(), 0, ground_beef, pepper, onion, tomato, mushroom, cheese, tortilla);
        lazyShapeless(e, SADItems.CHEESE_BALLS.get(), 3, milk, granola, granola, cheese, cheese, cheese);
        lazyShapeless(e, SADItems.CHEESECAKE_EMPANADAS.get(), 2, dough, cheese, sugar, cinnamon, egg, peanut);
        lazyShapeless(e, SADItems.CHICKPEA_CAKES.get(), 2, beans, peanut, egg, milk, wheat, oil);
        lazyShapeless(e, SADItems.CHOCOLATE_BARK.get(), 8, chocolate, peanut, granola, mint);
        lazyShapeless(e, SADItems.CORNBREAD.get(), 0, corn, corn, wheat, wheat, egg, milk);
        lazyShapeless(e, SADItems.EGG_SALAD.get(), 0, egg, egg, mayonnaise, pickles, bowl);
        lazyShapeless(e, SADItems.EGGPLANT_BURGER.get(), 0, bread, tomato, grilled_eggplant, cabbage, onion);
        lazyShapeless(e, SADItems.ELOTES.get(), 0, grilled_corn, mayonnaise, pepper, cheese);
        lazyShapeless(e, SADItems.FAJITAS.get(), 0, steak, pepper, onion, tomato, mushroom, tortilla);
        lazyShapeless(e, SADItems.FISH_TACO.get(), 0, cooked_fish, pepper, onion, tomato, olive_oil, cheese, tortilla);
        lazyShapeless(e, SADItems.FRENCH_TOAST.get(), 2, bread, milk, egg, cinnamon, sugar, vanilla);
        lazyShapeless(e, SADItems.FRUIT_TART.get(), 4, pie_crust, pineapple, berries, milk, sugar);
        lazyShapeless(e, SADItems.GRANOLA.get(), 0, peanut, peanut, wheat, wheat, berries, bowl);
        lazyShapeless(e, SADItems.GYROS.get(), 0, cooked_mutton, tortilla, cucumber, mayonnaise, onion);
        lazyShapeless(e, SADItems.HOT_DOG.get(), 0, bread, cooked_bacon, onion, pickles, saurkraut);
        lazyShapeless(e, SADItems.HUMMUS.get(), 0, pepper, onion, seeds, oil, beans, chips, bowl);
        lazyShapeless(e, SADItems.MOUSSAKA.get(), 0, mutton, beef, onion, cinnamon, baked_potato, egg, eggplant, milk, bowl);
        lazyShapeless(e, SADItems.MUFFULETTA.get(), 0, bread, olive, oil, cooked_bacon, pork, salami);
        lazyShapeless(e, SADItems.PASTA_SALAD.get(), 0, pasta, mayonnaise, pickles, tomato, carrot, bowl);
        lazyShapeless(e, SADItems.PBNJ.get(), 0, bread, berries, berries, sugar, peanut_butter);
        lazyShapeless(e, SADItems.PEANUT_BUTTER_COOKIES.get(), 0, wheat, peanut_butter, wheat);
        lazyShapeless(e, SADItems.PEPPER_POPPER.get(), 2, pepper, bacon, cheese);
        lazyShapeless(e, SADItems.PINEAPPLE_CHICKEN_SKEWER.get(), 0, chicken, pepper, onion, pineapple, stick);
        lazyShapeless(e, SADItems.PINEAPPLE_SALSA.get(), 0, pineapple, sugar, pepper, tomato, chips, bowl);
        lazyShapeless(e, SADItems.SALSA.get(), 0, pepper, tomato, onion, mint, chips, bowl);
        lazyShapeless(e, SADItems.SMOOTHIE_BOWL.get(), 0, pineapple, ice_cube, granola, cinnamon, strawberry, sweet_berries, bowl);
        lazyShapeless(e, SADItems.SNICKERDOODLE.get(), 8, wheat, cinnamon, wheat);
        lazyShapeless(e, SADItems.SUMMER_SALAD.get(), 0, strawberry, melon, corn, cucumber, cabbage, bowl);
        lazyShapeless(e, SADItems.SUPREME_BURGER.get(), 0, burger, cooked_bacon, pickles, cheese);
        lazyShapeless(e, SADItems.TEA_SANDWICHES.get(), 4, bread, sugar, cucumber, cheese);

    }

    private static void lazyShapeless(Consumer<FinishedRecipe> e, Item out, int count, Ingredient... ingredients) {
        ShapelessRecipeBuilder builder = ShapelessRecipeBuilder.shapeless(out, count)
                .unlockedBy("x", ugh(ingredients[0]));
        for(Ingredient in : ingredients) {
            builder.requires(in);
        }
        builder.save(e);
    }
    private static void lazyShapeless(Consumer<FinishedRecipe> e, Item out, int count, String name, Ingredient... ingredients) {
        ShapelessRecipeBuilder builder = ShapelessRecipeBuilder.shapeless(out, count)
                .unlockedBy("x", ugh(ingredients[0]));
        for(Ingredient in : ingredients) {
            builder.requires(in);
        }
        builder.save(e, new ResourceLocation(SuchADelight.MODID, name));
    }

    /*
    Note: Must give a 3x3 square. All our recipes ARE that, so no worries
    If you're stealing this code, though, be aware of it
    Use Ingredient.EMPTY to fill, or make a method that takes 4 and fills out the rest
     */
    private static void lazyShaped(Consumer<FinishedRecipe> e, Item out, Item lock, int count, Ingredient... ingredients) {
        lazyShapedInternal(out, count, ingredients)
                .unlockedBy("x", ugh(lock))
                .save(e);
    }
    private static void lazyShaped(Consumer<FinishedRecipe> e, Item out, int count, Ingredient... ingredients) {
        lazyShapedInternal(out, count, ingredients)
                .unlockedBy("x", ugh(ingredients[0]))
                .save(e);
    }
    private static void lazyShaped(Consumer<FinishedRecipe> e, Item out, Item lock, Ingredient... ingredients) {
        lazyShaped(e, out, lock, 1, ingredients);
    }
    private static void lazyShaped(Consumer<FinishedRecipe> e, Item out, Ingredient... ingredients) {
        lazyShaped(e, out, 1, ingredients);
    }
    private static ShapedRecipeBuilder lazyShapedInternal(Item out, int count, Ingredient... ingredients) {
        Map<Ingredient, Character> map = new HashMap<>();
        char nxchar = 'a';
        for (Ingredient in : ingredients) {
            map.put(in, nxchar++);
        }
        ShapedRecipeBuilder builder = ShapedRecipeBuilder.shaped(out, count);
        for (Map.Entry<Ingredient, Character> entry : map.entrySet()) {
            if(entry.getKey().isEmpty()) continue;
            builder.define(entry.getValue(), entry.getKey());
        }
        String accumulator = "";
        for (Ingredient in : ingredients) {
            accumulator += in.isEmpty() ? " " : map.get(in);
            if ( accumulator.length() == 3 ) {
                builder.pattern(accumulator);
                accumulator = "";
            }
        }
        switch (accumulator.length()) {
            case 2 -> builder.pattern(accumulator + " ");
            case 1 -> builder.pattern(accumulator + "  ");
        }
        return builder;
    }

    private static void edibleShovelRecipes(Consumer<FinishedRecipe> e) {
        edibleShovel(SADItems.MYSTIC_FRUIT_BLUE, SADItems.EDIBLE_SHOVEL_BLUE, e);
        edibleShovel(SADItems.MYSTIC_FRUIT_BLACK, SADItems.EDIBLE_SHOVEL_BLACK, e);
        edibleShovel(SADItems.MYSTIC_FRUIT_RED, SADItems.EDIBLE_SHOVEL_RED, e);
        edibleShovel(SADItems.MYSTIC_FRUIT_GOLD, SADItems.EDIBLE_SHOVEL_GOLD, e);
        edibleShovel(SADItems.MYSTIC_FRUIT_WHITE, SADItems.EDIBLE_SHOVEL_WHITE, e);
    }


    private static void seedConvertRecipes(Consumer<FinishedRecipe> e) {
        convert(SADItems.CORN_KERNELS.get(), SADItems.CORN.get(), e);
        convert(SADItems.CUCUMBER_SEEDS.get(), SADItems.CUCUMBER.get(), e);
        convert(SADItems.EGGPLANT_SEEDS.get(), SADItems.EGGPLANT.get(), e);
        convert(SADItems.PEPPER_SEEDS.get(), SADItems.PEPPER.get(), e);
    }


    protected static void storageRecipes(Consumer<FinishedRecipe> e) {
        nineBlockStorageRecipes(e, SADItems.BEANS.get(), SADItems.BEANS_SACK.get());
        nineBlockStorageRecipes(e, SADItems.CINNAMON.get(), SADItems.CINNAMON_SACK.get());
        nineBlockStorageRecipes(e, SADItems.CORN.get(), SADItems.CORN_CRATE.get());
        nineBlockStorageRecipes(e, SADItems.CUCUMBER.get(), SADItems.CUCUMBER_CRATE.get());
        nineBlockStorageRecipes(e, SADItems.EGGPLANT.get(), SADItems.EGGPLANT_CRATE.get());
        nineBlockStorageRecipes(e, SADItems.OLIVES.get(), SADItems.OLIVES_CASK.get());
        nineBlockStorageRecipes(e, SADItems.PEANUT.get(), SADItems.PEANUT_SACK.get());
        nineBlockStorageRecipes(e, SADItems.PEPPER.get(), SADItems.PEPPER_CRATE.get());
        nineBlockStorageRecipes(e, SADItems.PINEAPPLE.get(), SADItems.PINEAPPLE_CRATE.get());
        nineBlockStorageRecipes(e, SADItems.TEA_LEAVES.get(), SADItems.TEA_SACK.get());

        nineBlockStorageRecipes(e, SADItems.MYSTIC_FRUIT_BLUE.get(), SADItems.MYSTIC_CASK_BLUE.get());
        nineBlockStorageRecipes(e, SADItems.MYSTIC_FRUIT_BLACK.get(), SADItems.MYSTIC_CASK_BLACK.get());
        nineBlockStorageRecipes(e, SADItems.MYSTIC_FRUIT_RED.get(), SADItems.MYSTIC_CASK_RED.get());
        nineBlockStorageRecipes(e, SADItems.MYSTIC_FRUIT_GOLD.get(), SADItems.MYSTIC_CASK_GOLD.get());
        nineBlockStorageRecipes(e, SADItems.MYSTIC_FRUIT_WHITE.get(), SADItems.MYSTIC_CASK_WHITE.get());
    }

    private static void edibleShovel(RegistryObject<Item> mysticFruit, RegistryObject<Item> edibleShovel, Consumer<FinishedRecipe> e) {
        ShapedRecipeBuilder.shaped(edibleShovel.get())
                .unlockedBy("fruit", InventoryChangeTrigger.TriggerInstance.hasItems(mysticFruit.get()))
                .pattern(" SM")
                .pattern(" BS")
                .pattern("B  ")
                .define('M', mysticFruit.get())
                .define('S', Items.STRING)
                .define('B', Items.BONE)
                .save(e);
    }

    private static void convert(ItemLike out, ItemLike in, Consumer<FinishedRecipe> e) {
        ShapelessRecipeBuilder.shapeless(out).requires(in).unlockedBy("s", InventoryChangeTrigger.TriggerInstance.hasItems(in)).save(e);
    }
}
