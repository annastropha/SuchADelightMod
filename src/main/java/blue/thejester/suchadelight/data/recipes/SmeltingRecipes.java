package blue.thejester.suchadelight.data.recipes;

import blue.thejester.suchadelight.common.registry.SADItems;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;
import vectorwing.farmersdelight.data.recipe.CookingRecipes;

import java.util.function.Consumer;

import static blue.thejester.suchadelight.data.recipes.CraftingRecipes.ugh;

public class SmeltingRecipes extends Recipes {
    public static final float SMALL_EXP = CookingRecipes.SMALL_EXP;
    public static final float MEDIUM_EXP = CookingRecipes.MEDIUM_EXP;
    public static final float LARGE_EXP = CookingRecipes.LARGE_EXP;

    private SmeltingRecipes(DataGenerator p_125973_) {
        super(p_125973_);
    }
    static void register(Consumer<FinishedRecipe> e) {
        foodSmeltingRecipes(e, corn_kernels, "popcorn", SADItems.POPCORN.get(), SMALL_EXP);
        foodSmeltingRecipes(e, tortilla, "_chips", SADItems.CORN_CHIPS.get(), SMALL_EXP);
        foodSmeltingRecipes(e, eggplant, "grill_eggplant", SADItems.GRILLED_EGGPLANT.get(), SMALL_EXP);
        foodSmeltingRecipes(e, corn, "grill_corn", SADItems.GRILLED_CORN.get(), SMALL_EXP);
    }

    private static void foodSmeltingRecipes(Consumer<FinishedRecipe> e, Ingredient ingredient, String name,  Item result, float experience) {
        SimpleCookingRecipeBuilder.smelting(ingredient, result, experience, 200).unlockedBy("x", ugh(ingredient)).save(e);
        SimpleCookingRecipeBuilder.cooking(ingredient, result, experience, 600, RecipeSerializer.CAMPFIRE_COOKING_RECIPE).unlockedBy("x'", ugh(ingredient)).save(e, name + "_campfire_cooking");
        SimpleCookingRecipeBuilder.cooking(ingredient, result, experience, 100, RecipeSerializer.SMOKING_RECIPE).unlockedBy("x", ugh(ingredient)).save(e, name + "_smoking");
    }

}
