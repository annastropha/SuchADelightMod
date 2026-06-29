package blue.thejester.suchadelight.data.recipes;

import blue.thejester.suchadelight.common.registry.SADItems;
import blue.thejester.suchadelight.data.recipes.builders.BrewingRecipeBuilder;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.function.Consumer;

public class BrewingRecipes extends Recipes{

    private static final int MINUTE = 32 * 20 * 60;
    private static final int HOUR = MINUTE * 60;
    private static final int DAY = MINUTE * 20;
    private static final int TIME_TEA = MINUTE * 5;
    private static final int TIME_PICKLE = MINUTE * 15;
    private static final int TIME_CHEESE = MINUTE * 40;
    private static final int TIME_MYSTIC = HOUR;
    private static final int TIME_EGG = DAY * 30; //A MONTH

    private BrewingRecipes(DataGenerator p_125973_) {
        super(p_125973_);
    }

    static void register(Consumer<FinishedRecipe> consumer) {
        brew(consumer, 1, TIME_TEA, 0f, SADItems.BLACK_TEA.get(), tea_leaves);
        brew(consumer, 1, TIME_CHEESE, 0f, SADItems.BLUE_CHEESE_WHEEL.get(), milk, milk, milk, glow_lichen);
        brew(consumer, 1, TIME_EGG, 0f, SADItems.CENTURY_EGG.get(), egg, gunpowder, clay_ball, rice_panicle);
        brew(consumer, 1, TIME_CHEESE, 0f, SADItems.CHEESE_WHEEL.get(), milk, milk, milk, milk);
        brew(consumer, 1, TIME_CHEESE, 0f, SADItems.CHORAL_CHEESE_WHEEL.get(), milk, milk, milk, chorus_flower);
        brew(consumer, 1, TIME_TEA, 0f, SADItems.COFFEE.get(), tea_leaves, beans);
        brew(consumer, 1, TIME_PICKLE, 0f, SADItems.CORNED_BEEF.get(), raw_beef, sugar, sugar);
        brew(consumer, 1, TIME_CHEESE, 0f, SADItems.CRIMSON_CHEESE_WHEEL.get(), milk, milk, milk, crimson_fungus);
        brew(consumer, 1, TIME_TEA, 0f, SADItems.CRIMSON_TEA.get(), tea_leaves, rose);
        brew(consumer, 1, TIME_TEA, 0f, SADItems.GILDED_TEA.get(), tea_leaves, gold_nug, gold_nug, gold_nug);
        brew(consumer, 1, TIME_TEA, 0f, SADItems.HONEY_TEA.get(), tea_leaves, honey_bottle);
        brew(consumer, 1, TIME_PICKLE, 0f, SADItems.KIMCHI.get(), cabbage, carrot, onion, beetroot);
        brew(consumer, 1, TIME_PICKLE, 0f, SADItems.KIPPERS.get(), raw_fish, raw_fish);
        brew(consumer, 1, TIME_PICKLE, 0f, SADItems.NATTO.get(), beans, beans);
        brew(consumer, 1, TIME_PICKLE, 0f, SADItems.PICKLED_BEETS.get(), beetroot, beetroot, beetroot, beetroot);
        brew(consumer, 1, TIME_PICKLE, 0f, SADItems.PICKLED_CORN.get(), corn_kernels, corn_kernels, sugar, pepper_seeds);
        brew(consumer, 1, TIME_PICKLE, 0f, SADItems.PICKLED_PEPPERS.get(), pepper, pepper, sugar);
        brew(consumer, 1, TIME_PICKLE, 0f, SADItems.PICKLES.get(), sliced_cucumber, sugar, seeds);
        brew(consumer, 1, TIME_TEA, 0f, SADItems.PINA_COLADA.get(), pineapple, sugarcane, milk);
        brew(consumer, 1, TIME_PICKLE, 0f, SADItems.SALAMI.get(), pork, beef, Ingredient.of(Items.BEEF, Items.PORKCHOP, Items.MUTTON), pepper);
        brew(consumer, 1, TIME_TEA, 0f, SADItems.SALT_TEA.get(), tea_leaves, dried_kelp);
        brew(consumer, 1, TIME_PICKLE, 0f, SADItems.SAUERKRAUT.get(), cabbage, cabbage, cabbage, cabbage);
        brew(consumer, 1, TIME_TEA, 0f, SADItems.SPICED_TEA.get(), tea_leaves, cinnamon);
        brew(consumer, 1, TIME_TEA, 0f, SADItems.SUNSHINE_TEA.get(), tea_leaves, sunflower);
        brew(consumer, 1, TIME_TEA, 0f, SADItems.TEA_OF_THE_SEA.get(), tea_leaves, dried_kelp, pufferfish, seagrass);

        brew(consumer, 1, TIME_MYSTIC, 0f, SADItems.MYSTIC_JAM_BLUE.get(), mystic_fruit_blue, mystic_fruit_blue, sugar, sugar);
        brew(consumer, 1, TIME_MYSTIC, 0f, SADItems.MYSTIC_WINE_BLUE.get(), mystic_fruit_blue, mystic_fruit_blue);
        brew(consumer, 1, TIME_MYSTIC, 0f, SADItems.MYSTIC_JAM_BLACK.get(), mystic_fruit_black, mystic_fruit_black, sugar, sugar);
        brew(consumer, 1, TIME_MYSTIC, 0f, SADItems.MYSTIC_WINE_BLACK.get(), mystic_fruit_black, mystic_fruit_black);
        brew(consumer, 1, TIME_MYSTIC, 0f, SADItems.MYSTIC_JAM_GOLD.get(), mystic_fruit_gold, mystic_fruit_gold, sugar, sugar);
        brew(consumer, 1, TIME_MYSTIC, 0f, SADItems.MYSTIC_WINE_GOLD.get(), mystic_fruit_gold, mystic_fruit_gold);
        brew(consumer, 1, TIME_MYSTIC, 0f, SADItems.MYSTIC_JAM_RED.get(), mystic_fruit_red, mystic_fruit_red, sugar, sugar);
        brew(consumer, 1, TIME_MYSTIC, 0f, SADItems.MYSTIC_WINE_RED.get(), mystic_fruit_red, mystic_fruit_red);
        brew(consumer, 1, TIME_MYSTIC, 0f, SADItems.MYSTIC_JAM_WHITE.get(), mystic_fruit_white, mystic_fruit_white, sugar, sugar);
        brew(consumer, 1, TIME_MYSTIC, 0f, SADItems.MYSTIC_WINE_WHITE.get(), mystic_fruit_white, mystic_fruit_white);

    }

    private static void brew(Consumer<FinishedRecipe> e, int count, int time, float exp, Item out, Ingredient... in) {
        BrewingRecipeBuilder b = BrewingRecipeBuilder.brewingRecipe(out, count, time, exp);
        for (Ingredient item : in) {
            b.addIngredient(item);
        }
        b.unlockedByAnyIngredient(in[0].getItems()[0].getItem());
        b.build(e);
    }
}
