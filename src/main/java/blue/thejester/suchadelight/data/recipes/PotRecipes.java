package blue.thejester.suchadelight.data.recipes;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.registry.SADItems;
import blue.thejester.suchadelight.data.recipes.builders.BrewingRecipeBuilder;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.ForgeTags;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;
import vectorwing.farmersdelight.data.recipe.CookingRecipes;

import java.util.function.Consumer;

public class PotRecipes extends Recipes {
    public static final int FAST_COOKING = CookingRecipes.FAST_COOKING;      // 5 seconds
    public static final int NORMAL_COOKING = CookingRecipes.NORMAL_COOKING;    // 10 seconds
    public static final int SLOW_COOKING = CookingRecipes.SLOW_COOKING;      // 20 seconds

    public static final float SMALL_EXP = CookingRecipes.SMALL_EXP;
    public static final float MEDIUM_EXP = CookingRecipes.MEDIUM_EXP;
    public static final float LARGE_EXP = CookingRecipes.LARGE_EXP;

    private PotRecipes(DataGenerator p_125973_) {
        super(p_125973_);
    }
    static void register(Consumer<FinishedRecipe> e) {
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.APPLESAUCE.get(), apple, apple, cinnamon, sugar);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.BAKED_APPLES.get(), apple, cinnamon, sugar, milk, vanilla);
        pot(e, 1, NORMAL_COOKING, SMALL_EXP, CookingPotRecipeBookTab.MEALS, SADItems.BAKED_BEANS.get(), beans);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.CHILI.get(), beans, peppers, tomato, ground_beef, onion);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.CORN_CHOWDER.get(), onion, potato, corn, mushroom, bacon, milk);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.CORN_PUDDING.get(), corn, corn, corn, milk, wheat);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.EGGPLANT_BOLOGNESE.get(), pasta, tomato_sauce, eggplant, carrot, onion);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.EGGPLANT_PARMESAN.get(), pasta, tomato_sauce, grilled_eggplant, cheese);
        pot(e, 1, SLOW_COOKING, LARGE_EXP, CookingPotRecipeBookTab.MEALS, SADItems.ENCHILADAS_BLOCK.get(), Items.BOWL, tomato_sauce, onion, beef, tortilla, peppers, beans);
        pot(e, 2, FAST_COOKING, SMALL_EXP, CookingPotRecipeBookTab.MEALS, SADItems.FALAFEL.get(), beans, onion, oil);
        pot(e, 1, SLOW_COOKING, LARGE_EXP, CookingPotRecipeBookTab.MEALS, SADItems.FRIED_CHICKEN_DINNER_BLOCK.get(), chicken, oil, pickles, baked_potato, pasta_salad, baked_beans);
        pot(e, 1, FAST_COOKING, SMALL_EXP, CookingPotRecipeBookTab.MEALS, SADItems.MAYONNAISE.get(), oil, egg);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.MINESTRONE_SOUP.get(), beans, oil, onion, cabbage, tomato, carrot);
        pot(e, 1, SLOW_COOKING, SMALL_EXP, CookingPotRecipeBookTab.MEALS, SADItems.OIL.get(), "olive_oil", olive, olive);
        pot(e, 1, SLOW_COOKING, SMALL_EXP, CookingPotRecipeBookTab.MEALS, SADItems.OIL.get(), "vegetable_oil", corn, corn, corn, corn, corn, corn);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.OLIVE_TAPENADE.get(), Items.BREAD, olive, tomato, onion, oil, oil);
        pot(e, 1, NORMAL_COOKING, SMALL_EXP, CookingPotRecipeBookTab.MEALS, SADItems.PEANUT_BUTTER.get(), peanut, oil, sugar);
        pot(e, 1, SLOW_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.PEANUT_MILK.get(), peanut, peanut, peanut, sugar, vanilla, wool);
        pot(e, 1, SLOW_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.EGG_SUBSTITUTE.get(), peanut_butter, potato, potato, banana, beans, bone);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.PEPPER_STEAK.get(), tomato, rice, pepper, steak, onion);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.PINEAPPLE_CURRY_RICE_BLOCK.get(), SADItems.PINEAPPLE_HUSK.get(), rice, pepper, carrot, egg, cinnamon, pineapple);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.PUMPKIN_BEAN_SOUP.get(), beans, broth, pumpkin_slice, pumpkin_slice, milk);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.QUICHE.get(), ModItems.WHEAT_DOUGH.get(), egg, egg, cheese, olive, mushroom, bacon);
        pot(e, 1, SLOW_COOKING, LARGE_EXP, CookingPotRecipeBookTab.MEALS, SADItems.SALMON_EN_CROUTE_BLOCK.get(), Items.BOWL, salmon, salmon, dough, dough, pickles, onion);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.SLOPPY_JOE.get(), Items.BREAD, pepper, tomato_sauce, ground_beef, onion);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.STUFFED_PEPPERS.get(), pepper, rice, ground_beef, onion, tomato_sauce, cabbage);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.TABBOULEH.get(), rice, mint, tomato, oil);
        pot(e, 1, NORMAL_COOKING, MEDIUM_EXP, CookingPotRecipeBookTab.MEALS, SADItems.THREE_BEAN_SOUP.get(), beans, beans, beans, broth);
        pot(e, 8, FAST_COOKING, SMALL_EXP, CookingPotRecipeBookTab.MEALS, SADItems.TORTILLA.get(), corn, corn, corn, oil);
        pot(e, 2, FAST_COOKING, SMALL_EXP, CookingPotRecipeBookTab.MEALS, SADItems.PICKLE_CHIPS.get(), pickles, pickles, oil);

    }

    private static void pot(Consumer<FinishedRecipe> e, int count, int time, float exp, CookingPotRecipeBookTab tab, Item out, Ingredient... in) {
        CookingPotRecipeBuilder b = CookingPotRecipeBuilder.cookingPotRecipe(out, count, time, exp);
        potInner(e, tab, b, null, in);
    }
    private static void pot(Consumer<FinishedRecipe> e, int count, int time, float exp, CookingPotRecipeBookTab tab, Item out, String name, Ingredient... in) {
        CookingPotRecipeBuilder b = CookingPotRecipeBuilder.cookingPotRecipe(out, count, time, exp);
        potInner(e, tab, b, name, in);
    }
    private static void pot(Consumer<FinishedRecipe> e, int count, int time, float exp, CookingPotRecipeBookTab tab, Item out, ItemLike container, Ingredient... in) {
        CookingPotRecipeBuilder b = CookingPotRecipeBuilder.cookingPotRecipe(out, count, time, exp, container);
        potInner(e, tab, b, null, in);
    }

    private static void potInner(Consumer<FinishedRecipe> e, CookingPotRecipeBookTab tab, CookingPotRecipeBuilder b, String name, Ingredient[] in) {
        for (Ingredient item : in) {
            b.addIngredient(item);
        }
        b.unlockedByAnyIngredient(in[0].getItems()[0].getItem());
        b.setRecipeBookTab(tab);
        if (name != null) {
            b.build(e, new ResourceLocation(SuchADelight.MODID, name));
        } else {
            b.build(e);
        }
    }

}
