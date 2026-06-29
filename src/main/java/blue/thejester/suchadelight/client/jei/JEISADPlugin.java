package blue.thejester.suchadelight.client.jei;


import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.recipe.BrewingRecipe;
import blue.thejester.suchadelight.common.registry.SADItems;
import blue.thejester.suchadelight.common.registry.SADRecipeTypes;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeManager;

import java.util.List;
import java.util.Objects;

@JeiPlugin
public class JEISADPlugin implements IModPlugin {
    public static RecipeType<BrewingRecipe> BREWING_TYPE =
            new RecipeType<>(BrewingCategory.UID, BrewingRecipe.class);

    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(SuchADelight.MODID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new
                BrewingCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(SADItems.KEG.get()), BREWING_TYPE);
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager rm = Objects.requireNonNull(Minecraft.getInstance().level).getRecipeManager();

        List<BrewingRecipe> recipesInfusing = rm.getAllRecipesFor(SADRecipeTypes.BREWING.get());
        registration.addRecipes(BREWING_TYPE, recipesInfusing);
    }
}