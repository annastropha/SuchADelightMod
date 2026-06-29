package blue.thejester.suchadelight.common.registry;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.recipe.BrewingRecipe;
import net.minecraft.core.Registry;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static vectorwing.farmersdelight.common.registry.ModRecipeTypes.registerRecipeType;

public class SADRecipeTypes {

    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(ForgeRegistries.RECIPE_TYPES, SuchADelight.MODID);

    public static final RegistryObject<RecipeType<BrewingRecipe>> BREWING = RECIPE_TYPES.register("brewing", () -> registerRecipeType("brewing"));

}
