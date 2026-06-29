package blue.thejester.suchadelight.data;

import com.teamabnormals.neapolitan.core.registry.NeapolitanMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.registry.ModEffects;

import java.util.function.Supplier;

import static vectorwing.farmersdelight.common.FoodValues.*;

public class FoodValues {

    private static final float LIGHT_SNACK = 0.1f;
    private static final float SNACK = 0.3f;
    private static final float MEAL = 0.6f;
    private static final float HEARTY_MEAL = 0.8f;
    private static final float SUPERNATURAL = 1.2f;

    private static FoodProperties.Builder simpleFood(int shanks, float sat) {
        return new FoodProperties.Builder().nutrition(shanks).saturationMod(sat);
    }
    private static FoodProperties.Builder nourishing(int shanks, float sat, int dur) {
        return simpleFood(shanks, sat)
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), dur, 0), 1.0F);
    }

    private static Supplier<MobEffectInstance> effs(MobEffect effect, int duration, int amp) {
        return () -> new MobEffectInstance(effect, duration, amp);
    }
    private static Supplier<MobEffectInstance> effs(RegistryObject<MobEffect> effect, int duration, int amp) {
        return () -> new MobEffectInstance(effect.get(), duration, amp);
    }

    public static FoodProperties BEANS = simpleFood(1, LIGHT_SNACK).build();
    public static FoodProperties CORN = simpleFood(2, SNACK).build();
    public static FoodProperties CUCUMBER = simpleFood(3, SNACK).build();
    public static FoodProperties EGGPLANT = simpleFood(4, SNACK).build();
    public static FoodProperties OLIVES = simpleFood(2, MEAL).build();
    public static FoodProperties PEANUT = simpleFood(2, MEAL).build();
    public static FoodProperties PEPPER = simpleFood(3, SNACK).build();
    public static FoodProperties PINEAPPLE = simpleFood(3, MEAL).build();
    public static FoodProperties PINEAPPLE_SLICES = simpleFood(2, SNACK).build();
    public static FoodProperties MYSTIC_FRUIT = simpleFood(6, MEAL).build();

    public static final FoodProperties EDIBLE_SHOVEL = simpleFood(1, LIGHT_SNACK).fast().alwaysEat().build();

    public static FoodProperties CHOPPED_CUCUMBER = simpleFood(1, LIGHT_SNACK).build();
    public static FoodProperties BLUE_CHEESE_SLICE = simpleFood(1, SNACK).build();
    public static FoodProperties SLICE_OF_BUTTERSCOTCH_PIE = simpleFood(3, LIGHT_SNACK).build();
    public static FoodProperties CHEESE_SLICE = simpleFood(1, SNACK).build();
    public static FoodProperties CHORAL_CHEESE_SLICE = simpleFood(1, SNACK).build();
    public static FoodProperties CRIMSON_CHEESE_SLICE = simpleFood(1, SNACK).build();
    public static FoodProperties PIZZA_SLICE = simpleFood(6, HEARTY_MEAL).build();
    public static FoodProperties SALAMI_SLICES = simpleFood(2, HEARTY_MEAL).build();
    public static FoodProperties KIMCHI = simpleFood(6, MEAL).build();
    public static FoodProperties PICKLED_CORN = simpleFood(4, SNACK).build();
    public static FoodProperties MYSTIC_JAM = simpleFood(6, SUPERNATURAL).fast()
            .effect(effs(MobEffects.REGENERATION, 10*20, 0), 1f)
            .effect(effs(MobEffects.MOVEMENT_SPEED, 10*20, 2), 1f).build();

    public static FoodProperties MYSTIC_WINE = simpleFood(9, SUPERNATURAL)
            .effect(effs(MobEffects.REGENERATION, 20*20, 0), 1f)
            .effect(effs(MobEffects.MOVEMENT_SPEED, 30*20, 0), 1f).build();
    public static FoodProperties PINA_COLADA = simpleFood(3, SNACK)
            .effect(effs(MobEffects.CONDUIT_POWER, 60*5*20, 0), 1f).build();
    public static FoodProperties CORNED_BEEF = simpleFood(12, HEARTY_MEAL).build();
    public static FoodProperties KIPPERS = simpleFood(9, HEARTY_MEAL).build();
    public static FoodProperties SALAMI = simpleFood(8, HEARTY_MEAL).build();
    public static FoodProperties CENTURY_EGG = simpleFood(12, SUPERNATURAL).build();
    public static FoodProperties PICKLED_BEETS = simpleFood(4, SNACK).build();
    public static FoodProperties PICKLED_PEPPERS = simpleFood(5, MEAL).build();
    public static FoodProperties PICKLES = simpleFood(4, SNACK).build();
    public static FoodProperties SAUERKRAUT = simpleFood(4, SNACK).build();
    public static FoodProperties NATTO = simpleFood(4, MEAL).build();
    public static FoodProperties APPLESAUCE = simpleFood(5, SNACK)
            .effect(effs(MobEffects.REGENERATION, 10*20, 0), 1f).build();
    public static FoodProperties BAKED_APPLES = simpleFood(7, SNACK)
            .effect(effs(MobEffects.REGENERATION, 7*20, 0), 1f).build();
    public static FoodProperties BAKED_BEANS = simpleFood(4, MEAL).build();
    public static FoodProperties CHILI = nourishing(8, HEARTY_MEAL, MEDIUM_DURATION).build();
    public static FoodProperties CORN_CHOWDER = nourishing(9, HEARTY_MEAL, SHORT_DURATION).build();
    public static FoodProperties CORN_PUDDING = simpleFood(7, MEAL).build();
    public static FoodProperties EGGPLANT_BOLOGNESE = nourishing(9, HEARTY_MEAL, SHORT_DURATION).build();
    public static FoodProperties EGGPLANT_PARMESAN = nourishing(12, HEARTY_MEAL, MEDIUM_DURATION).build();
    public static FoodProperties MAYONNAISE = simpleFood(2, LIGHT_SNACK).build();
    public static FoodProperties MINESTRONE_SOUP = simpleFood(9, MEAL).effect(effs(ModEffects.COMFORT, LONG_DURATION, 0), 1f).build();
    public static FoodProperties PEANUT_BUTTER = simpleFood(4, LIGHT_SNACK).build();
    public static FoodProperties PEPPER_STEAK = nourishing(12, HEARTY_MEAL, LONG_DURATION).build();
    public static FoodProperties PUMPKIN_BEAN_SOUP = simpleFood(10, MEAL).effect(effs(ModEffects.COMFORT, LONG_DURATION, 0), 1f).build();
    public static FoodProperties TABBOULEH = simpleFood(7, SNACK).effect(effs(NeapolitanMobEffects.BERSERKING, 45*20, 0), 1f).build();
    public static FoodProperties THREE_BEAN_SOUP = simpleFood(9, MEAL).effect(effs(ModEffects.COMFORT, MEDIUM_DURATION, 0), 1f).build();
    public static FoodProperties FRIED_CHICKEN_DINNER_PLATE = nourishing(16, HEARTY_MEAL, LONG_DURATION).build();
    public static FoodProperties SALMON_EN_CROUTE_PLATE = nourishing(14, HEARTY_MEAL, LONG_DURATION).build();
    public static FoodProperties OLIVE_TAPENADE = simpleFood(8, MEAL)
            .effect(effs(MobEffects.DAMAGE_RESISTANCE, 12*20, 0), 1f).build();
    public static FoodProperties SLOPPY_JOE = simpleFood(9, HEARTY_MEAL).build();
    public static FoodProperties QUICHE = nourishing(11, HEARTY_MEAL, MEDIUM_DURATION).build();
    public static FoodProperties FALAFEL = nourishing(5, MEAL, BRIEF_DURATION).build();
    public static FoodProperties TORTILLA = simpleFood(2, LIGHT_SNACK).build();
    public static FoodProperties PINEAPPLE_CURRY_RICE_SERVING = nourishing(15, MEAL, MEDIUM_DURATION).build();
    public static FoodProperties ENCHILADA = nourishing(15, HEARTY_MEAL, LONG_DURATION).build();
    public static FoodProperties STUFFED_PEPPERS = simpleFood(11, HEARTY_MEAL).build();
    public static FoodProperties SLICE_OF_UPSIDE_DOWN_CAKE = simpleFood(2, LIGHT_SNACK).build();
    public static FoodProperties EGGPLANT_LASAGNA = nourishing(13, HEARTY_MEAL, SHORT_DURATION).build();
    public static FoodProperties SCHOOL_LUNCH = simpleFood(14, HEARTY_MEAL)
            .effect(effs(MobEffects.MOVEMENT_SPEED, 15*20, 1), 1f).build();
    public static FoodProperties PIZZA_TOWER_TAKE = simpleFood(16, HEARTY_MEAL)
            .effect(effs(MobEffects.DAMAGE_BOOST, 10*20, 0), 1f)
            .effect(effs(MobEffects.DAMAGE_RESISTANCE, 10*20, 0), 1f)
            .effect(effs(MobEffects.REGENERATION, 10*20, 0), 1f).build();
    public static FoodProperties CINNAMON_ROLL = simpleFood(4, SNACK).build();
    public static FoodProperties COFFEE_CAKE = simpleFood(7, SNACK).build();
    public static FoodProperties FRUIT_TART = simpleFood(3, SNACK).build();
    public static FoodProperties EGG_SALAD = simpleFood(8, SNACK).build();
    public static FoodProperties GRANOLA = simpleFood(5, SNACK).build();
    public static FoodProperties HUMMUS = simpleFood(9, SNACK).build();
    public static FoodProperties MOUSSAKA = nourishing(12, HEARTY_MEAL, LONG_DURATION).build();
    public static FoodProperties PASTA_SALAD = simpleFood(8, MEAL).build();
    public static FoodProperties PINEAPPLE_SALSA = simpleFood(9, SNACK).build();
    public static FoodProperties SALSA = simpleFood(7, SNACK)
            .effect(effs(NeapolitanMobEffects.BERSERKING, 8*20, 0), 1f).build();
    public static FoodProperties SMOOTHIE_BOWL = simpleFood(7, SNACK)
            .effect(effs(MobEffects.REGENERATION, 8*20, 0), 1f).build();
    public static FoodProperties SUMMER_SALAD = simpleFood(6, MEAL)
            .effect(effs(MobEffects.REGENERATION, 5*20, 0), 1f).build();
    public static FoodProperties CHEESECAKE_EMPANADAS = simpleFood(7, MEAL).build();
    public static FoodProperties CHICKPEA_CAKES = simpleFood(6, MEAL).build();
    public static FoodProperties FRENCH_TOAST = simpleFood(7, SNACK).build();
    public static FoodProperties CHEESE_BALLS = simpleFood(7, MEAL).build();
    public static FoodProperties AUTUMN_ROLLS = simpleFood(5, SNACK).build();
    public static FoodProperties TEA_SANDWICHES = simpleFood(6, MEAL).build();
    public static FoodProperties CHOCOLATE_BARK = simpleFood(4, LIGHT_SNACK)
            .effect(effs(NeapolitanMobEffects.SUGAR_RUSH, 60*20, 0), 1f).build();
    public static FoodProperties SNICKERDOODLE = simpleFood(2, LIGHT_SNACK).build();
    public static FoodProperties BEEF_TACO = nourishing(12, HEARTY_MEAL, SHORT_DURATION).build();
    public static FoodProperties CORNBREAD = simpleFood(8, MEAL).build();
    public static FoodProperties EGGPLANT_BURGER = simpleFood(10, HEARTY_MEAL).build();
    public static FoodProperties ELOTES = simpleFood(11, MEAL).build();
    public static FoodProperties FAJITAS = simpleFood(12, HEARTY_MEAL).build();
    public static FoodProperties FISH_TACO = simpleFood(13, HEARTY_MEAL).build();
    public static FoodProperties GYROS = simpleFood(12, HEARTY_MEAL).build();
    public static FoodProperties HOT_DOG = simpleFood(9, MEAL).build();
    public static FoodProperties MUFFULETTA = simpleFood(15, HEARTY_MEAL).build();
    public static FoodProperties PBNJ = simpleFood(7, MEAL).build();
    public static FoodProperties PEANUT_BUTTER_COOKIES = simpleFood(2, LIGHT_SNACK).build();
    public static FoodProperties PEPPER_POPPER = simpleFood(6, SNACK).build();
    public static FoodProperties PINEAPPLE_CHICKEN_SKEWER = simpleFood(9, MEAL).build();
    public static FoodProperties SUPREME_BURGER = simpleFood(15, HEARTY_MEAL).build();
    public static FoodProperties CORN_CHIPS = simpleFood(2, LIGHT_SNACK).build();
    public static FoodProperties GRILLED_CORN = simpleFood(6, MEAL).build();
    public static FoodProperties GRILLED_EGGPLANT_ = simpleFood(5, MEAL).build();
    public static FoodProperties PICKLE_CHIPS = simpleFood(4, MEAL).build();
    public static FoodProperties POPCORN = simpleFood(5, SNACK).fast().build();
}
