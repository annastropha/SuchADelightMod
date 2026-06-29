package blue.thejester.suchadelight.common.registry;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.recipe.BrewingRecipe;
import net.minecraft.core.Registry;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static vectorwing.farmersdelight.common.registry.ModRecipeTypes.registerRecipeType;

public class SADRecipeSerializers {


    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, SuchADelight.MODID);
    public static final RegistryObject<RecipeSerializer<BrewingRecipe>> BREWING = RECIPE_SERIALIZERS.register("brewing", BrewingRecipe.Serializer::new);
}
