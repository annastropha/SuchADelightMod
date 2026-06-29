package blue.thejester.suchadelight.data.recipes;

import blue.thejester.suchadelight.common.registry.SADItems;
import blue.thejester.suchadelight.common.registry.SADTags;
import com.teamabnormals.neapolitan.core.other.tags.NeapolitanItemTags;
import com.teamabnormals.neapolitan.core.registry.NeapolitanItems;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.Tags;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.ForgeTags;

import java.util.function.Consumer;

public class Recipes extends RecipeProvider {
    public Recipes(DataGenerator p_125973_) {
        super(p_125973_);
    }
    static Ingredient apple = Ingredient.of(Items.APPLE);
    static Ingredient bacon = Ingredient.of(ModItems.BACON.get());
    static Ingredient baked_beans = Ingredient.of(SADItems.BAKED_BEANS.get());
    static Ingredient baked_potato = Ingredient.of(Items.BAKED_POTATO);
    static Ingredient banana = Ingredient.of(NeapolitanItems.BANANA.get());
    static Ingredient beans = Ingredient.of(SADItems.BEANS.get());
    static Ingredient beef = Ingredient.of(Items.BEEF);
    static Ingredient beetroot = Ingredient.of(Items.BEETROOT);
    static Ingredient blue_cheese_wheel = Ingredient.of(SADItems.BLUE_CHEESE_WHEEL.get());
    static Ingredient bone = Ingredient.of(Items.BONE);
    static Ingredient bowl = Ingredient.of(Items.BOWL);
    static Ingredient bread = Ingredient.of(Items.BREAD);
    static Ingredient broth = Ingredient.of(ModItems.BONE_BROTH.get());
    static Ingredient burger = Ingredient.of(ModItems.HAMBURGER.get());
    static Ingredient butterscotch_pie = Ingredient.of(SADItems.BUTTERSCOTCH_PIE.get());
    static Ingredient cabbage = Ingredient.of(ModItems.CABBAGE.get());
    static Ingredient carrot = Ingredient.of(Items.CARROT);
    static Ingredient cheese_wheel = Ingredient.of(SADItems.CHEESE_WHEEL.get());
    static Ingredient chips = Ingredient.of(SADItems.CORN_CHIPS.get());
    static Ingredient chocolate = Ingredient.of(NeapolitanItems.CHOCOLATE_BAR.get());
    static Ingredient choral_cheese_wheel = Ingredient.of(SADItems.CHORAL_CHEESE_WHEEL.get());
    static Ingredient chorus_flower = Ingredient.of(Items.CHORUS_FLOWER);
    static Ingredient cinnamon = Ingredient.of(SADItems.CINNAMON.get());
    static Ingredient clay_ball = Ingredient.of(Items.CLAY_BALL);
    static Ingredient cooked_bacon = Ingredient.of(ModItems.COOKED_BACON.get());
    static Ingredient cooked_mutton = Ingredient.of(Items.COOKED_MUTTON);
    static Ingredient cookie = Ingredient.of(Items.COOKIE);
    static Ingredient corn = Ingredient.of(SADItems.CORN.get());
    static Ingredient corn_kernels = Ingredient.of(SADItems.CORN_KERNELS.get());
    static Ingredient crimson_cheese_wheel = Ingredient.of(SADItems.CRIMSON_CHEESE_WHEEL.get());
    static Ingredient crimson_fungus = Ingredient.of(Items.CRIMSON_FUNGUS);
    static Ingredient dough = Ingredient.of(ModItems.WHEAT_DOUGH.get());
    static Ingredient dried_kelp = Ingredient.of(Items.DRIED_KELP);
    static Ingredient eggplant = Ingredient.of(SADItems.EGGPLANT.get());
    static Ingredient glow_lichen = Ingredient.of(Items.GLOW_LICHEN);
    static Ingredient gold_nug = Ingredient.of(Items.GOLD_NUGGET);
    static Ingredient granola = Ingredient.of(SADItems.GRANOLA.get());
    static Ingredient grilled_corn = Ingredient.of(SADItems.GRILLED_CORN.get());
    static Ingredient grilled_eggplant = Ingredient.of(SADItems.GRILLED_EGGPLANT.get());
    static Ingredient ground_beef = Ingredient.of(ModItems.MINCED_BEEF.get());
    static Ingredient gunpowder = Ingredient.of(Items.GUNPOWDER);
    static Ingredient honey_bottle = Ingredient.of(Items.HONEY_BOTTLE);
    static Ingredient ice_cube = Ingredient.of(NeapolitanItems.ICE_CUBES.get());
    static Ingredient iron_bars = Ingredient.of(Items.IRON_BARS);
    static Ingredient mayonnaise = Ingredient.of(SADItems.MAYONNAISE.get());
    static Ingredient melon = Ingredient.of(Items.MELON_SLICE);
    static Ingredient mint = Ingredient.of(NeapolitanItems.MINT_LEAVES.get());
    static Ingredient mutton = Ingredient.of(Items.MUTTON);
    static Ingredient mystic_fruit_black = Ingredient.of(SADItems.MYSTIC_FRUIT_BLACK.get());
    static Ingredient mystic_fruit_blue = Ingredient.of(SADItems.MYSTIC_FRUIT_BLUE.get());
    static Ingredient mystic_fruit_gold = Ingredient.of(SADItems.MYSTIC_FRUIT_GOLD.get());
    static Ingredient mystic_fruit_red = Ingredient.of(SADItems.MYSTIC_FRUIT_RED.get());
    static Ingredient mystic_fruit_white = Ingredient.of(SADItems.MYSTIC_FRUIT_WHITE.get());
    static Ingredient oil = Ingredient.of(SADItems.OIL.get());
    static Ingredient olive = Ingredient.of(SADItems.OLIVES.get());
    static Ingredient olive_oil = Ingredient.of(SADItems.OIL.get());
    static Ingredient onion = Ingredient.of(ModItems.ONION.get());
    static Ingredient pasta = Ingredient.of(ModItems.RAW_PASTA.get());
    static Ingredient pasta_salad = Ingredient.of(SADItems.PASTA_SALAD.get());
    static Ingredient pbnj = Ingredient.of(SADItems.PBNJ.get());
    static Ingredient peanut = Ingredient.of(SADItems.PEANUT.get());
    static Ingredient peanut_butter = Ingredient.of(SADItems.PEANUT_BUTTER.get());
    static Ingredient pepper = Ingredient.of(SADItems.PEPPER.get());
    static Ingredient pepper_seeds = Ingredient.of(SADItems.PEPPER_SEEDS.get());
    static Ingredient peppers = Ingredient.of(SADItems.PEPPER.get());
    static Ingredient pickles = Ingredient.of(SADItems.PICKLES.get());
    static Ingredient pie_crust = Ingredient.of(ModItems.PIE_CRUST.get());
    static Ingredient pineapple = Ingredient.of(SADTags.PINEAPPLE);
    static Ingredient pineapple_husk = Ingredient.of(SADItems.PINEAPPLE_HUSK.get());
    static Ingredient pizza = Ingredient.of(SADItems.PIZZA.get());
    static Ingredient pork = Ingredient.of(Items.PORKCHOP);
    static Ingredient potato = Ingredient.of(Items.POTATO);
    static Ingredient pufferfish = Ingredient.of(Items.PUFFERFISH);
    static Ingredient pumpkin = Ingredient.of(Items.PUMPKIN);
    static Ingredient pumpkin_slice = Ingredient.of(ModItems.PUMPKIN_SLICE.get());
    static Ingredient rice = Ingredient.of(ModItems.RICE.get());
    static Ingredient rice_panicle = Ingredient.of(ModItems.RICE_PANICLE.get());
    static Ingredient rose = Ingredient.of(Items.ROSE_BUSH);
    static Ingredient saurkraut = Ingredient.of(SADItems.SAUERKRAUT.get());
    static Ingredient whole_salami = Ingredient.of(SADItems.SALAMI.get());
    static Ingredient seagrass = Ingredient.of(Items.SEAGRASS);
    static Ingredient shroom_colony = Ingredient.of(ModItems.BROWN_MUSHROOM_COLONY.get());
    static Ingredient sliced_cucumber = Ingredient.of(SADItems.CHOPPED_CUCUMBER.get());
    static Ingredient steak = Ingredient.of(Items.COOKED_BEEF);
    static Ingredient stick = Ingredient.of(Items.STICK);
    static Ingredient strawberry = Ingredient.of(NeapolitanItemTags.FRUITS_STRAWBERRY);
    static Ingredient sugar = Ingredient.of(Items.SUGAR);
    static Ingredient sugarcane = Ingredient.of(Items.SUGAR_CANE);
    static Ingredient sunflower = Ingredient.of(Items.SUNFLOWER);
    static Ingredient sweet_berries = Ingredient.of(Items.SWEET_BERRIES);
    static Ingredient tea_leaves = Ingredient.of(SADItems.TEA_LEAVES.get());
    static Ingredient tomato = Ingredient.of(ModItems.TOMATO.get());
    static Ingredient tomato_sauce = Ingredient.of(ModItems.TOMATO_SAUCE.get());
    static Ingredient tortilla = Ingredient.of(SADItems.TORTILLA.get());
    static Ingredient vanilla = Ingredient.of(NeapolitanItems.DRIED_VANILLA_PODS.get());
    static Ingredient wheat = Ingredient.of(Items.WHEAT);
    static Ingredient berries = Ingredient.of(ForgeTags.BERRIES);
    static Ingredient cheese = Ingredient.of(SADTags.CHEESE);
    static Ingredient chicken = Ingredient.of(ForgeTags.RAW_CHICKEN);
    static Ingredient cooked_fish = Ingredient.of(ForgeTags.COOKED_FISHES);
    static Ingredient egg = Ingredient.of(ForgeTags.EGGS);
    static Ingredient milk = Ingredient.of(ForgeTags.MILK);
    static Ingredient mushroom = Ingredient.of(Tags.Items.MUSHROOMS);
    static Ingredient raw_beef = Ingredient.of(ForgeTags.RAW_BEEF);
    static Ingredient raw_fish = Ingredient.of(ForgeTags.RAW_FISHES);
    static Ingredient salmon = Ingredient.of(ForgeTags.RAW_FISHES_SALMON);
    static Ingredient seeds = Ingredient.of(Tags.Items.SEEDS);
    static Ingredient cucumber = Ingredient.of(SADTags.CUCUMBER);
    static Ingredient salami = Ingredient.of(SADTags.SALAMI);
    static Ingredient wool = Ingredient.of(ItemTags.create(new ResourceLocation("minecraft", "wool")));

    static Ingredient caskLog = Ingredient.of(Items.STRIPPED_OAK_LOG, Items.STRIPPED_DARK_OAK_LOG);
    static Ingredient caskSeal = Ingredient.of(Items.HONEYCOMB, SADItems.OIL.get());
    static Ingredient water = Ingredient.of(Items.WATER_BUCKET);


    @Override
    protected void buildCraftingRecipes(Consumer<FinishedRecipe> e) {
        BrewingRecipes.register(e);
        CraftingRecipes.register(e);
        CuttingBoardRecipes.register(e);
        PotRecipes.register(e);
        SmeltingRecipes.register(e);
    }




    static CriterionTriggerInstance ugh(Ingredient in) {
        return ugh(in.getItems()[0].getItem());
    }
    static CriterionTriggerInstance ugh(ItemLike in) {
        return InventoryChangeTrigger.TriggerInstance.hasItems(in);
    }
}
