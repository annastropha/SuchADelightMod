package blue.thejester.suchadelight.data.recipes;

import blue.thejester.suchadelight.common.registry.SADItems;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import vectorwing.farmersdelight.common.tag.ForgeTags;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;

import java.util.function.Consumer;

public class CuttingBoardRecipes extends Recipes {

    private CuttingBoardRecipes(DataGenerator p_125973_) {
        super(p_125973_);
    }
    static void register(Consumer<FinishedRecipe> e) {
        chopWildCropRecipes(e);

        chopToMultiplyRecipes(e);

        slices(e);

        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(SADItems.LAVA_PAD.get()), Ingredient.of(ForgeTags.TOOLS_KNIVES), Items.CYAN_DYE, 3).build(e);
    }

    private static void chopWildCropRecipes(Consumer<FinishedRecipe> e) {
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(SADItems.WILD_CUCUMBER.get()), Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.CUCUMBER_SEEDS.get(), 2)
                .addResult(Items.YELLOW_DYE)
                .build(e);

        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(SADItems.WILD_EGGPLANT.get()), Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.EGGPLANT_SEEDS.get(), 2)
                .addResult(Items.PURPLE_DYE)
                .build(e);

        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(SADItems.WILD_PEPPERS.get()), Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.PEPPER_SEEDS.get(), 2)
                .addResultWithChance(Items.RED_DYE, 0.5f)
                .addResultWithChance(Items.YELLOW_DYE, 0.5f)
                .build(e);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(SADItems.WILD_PEANUT.get()), Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.PEANUT.get(), 2)
                .addResultWithChance(Items.YELLOW_DYE, 0.5f)
                .build(e);

        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(SADItems.WILD_PINEAPPLE.get()), Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.PINEAPPLE.get(), 1)
                .addResult(SADItems.LAVA_PAD.get())
                .build(e);
    }

    private static void chopToMultiplyRecipes(Consumer<FinishedRecipe> e) {
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(SADItems.PINEAPPLE.get()), Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.PINEAPPLE_HUSK.get(), 1)
                .addResult(SADItems.PINEAPPLE_SLICES.get(), 2)
                .build(e);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(SADItems.CORN.get()), Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.CORN_KERNELS.get(), 2)
                .build(e);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(SADItems.CUCUMBER.get()), Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.CHOPPED_CUCUMBER.get(), 2)
                .build(e);
    }

    private static void slices(Consumer<FinishedRecipe> e) {
        CuttingBoardRecipeBuilder.cuttingRecipe(blue_cheese_wheel, Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.BLUE_CHEESE_SLICE.get(), 4)
                .build(e);
        CuttingBoardRecipeBuilder.cuttingRecipe(cheese_wheel, Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.CHEESE_SLICE.get(), 4)
                .build(e);
        CuttingBoardRecipeBuilder.cuttingRecipe(crimson_cheese_wheel, Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.CRIMSON_CHEESE_SLICE.get(), 4)
                .build(e);
        CuttingBoardRecipeBuilder.cuttingRecipe(choral_cheese_wheel, Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.CHORAL_CHEESE_SLICE.get(), 4)
                .build(e);
        CuttingBoardRecipeBuilder.cuttingRecipe(pizza, Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.PIZZA_SLICE.get(), 4)
                .build(e);
        CuttingBoardRecipeBuilder.cuttingRecipe(whole_salami, Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.SALAMI_SLICES.get(), 4)
                .build(e);
        CuttingBoardRecipeBuilder.cuttingRecipe(butterscotch_pie, Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.SLICE_OF_BUTTERSCOTCH_PIE.get(), 4)
                .build(e);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(SADItems.UPSIDE_DOWN_CAKE.get()), Ingredient.of(ForgeTags.TOOLS_KNIVES), SADItems.SLICE_OF_UPSIDE_DOWN_CAKE.get(), 7)
                .build(e);
    }
}
