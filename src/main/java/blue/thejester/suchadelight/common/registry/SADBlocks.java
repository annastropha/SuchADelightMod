package blue.thejester.suchadelight.common.registry;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.blocks.*;
import blue.thejester.suchadelight.common.blocks.feasts.*;
import blue.thejester.suchadelight.common.blocks.keg.KegBlock;
import blue.thejester.suchadelight.common.world.tree.CinnamonTreeGrower;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.block.FeastBlock;
import vectorwing.farmersdelight.common.block.PieBlock;
import vectorwing.farmersdelight.common.registry.ModBlocks;

public class SADBlocks {

    // Create a Deferred Register to hold Blocks which will all be registered under the "suchadelight" namespace
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, SuchADelight.MODID);


    public static final RegistryObject<Block> KEG = BLOCKS.register("keg",
            () -> new KegBlock(BlockBehaviour.Properties.copy(Blocks.BARREL)));

    public static final RegistryObject<Block> EGGPLANT_CRATE = BLOCKS.register("eggplant_crate", () -> new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2, 3).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> CORN_CRATE = BLOCKS.register("corn_crate", () -> new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2, 3).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> CUCUMBER_CRATE = BLOCKS.register("cucumber_crate", () -> new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2, 3).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> PEPPER_CRATE = BLOCKS.register("pepper_crate", () -> new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2, 3).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> PINEAPPLE_CRATE = BLOCKS.register("pineapple_crate", () -> new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2, 3).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> OLIVES_CASK = BLOCKS.register("olive_cask", () -> new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2, 3).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> MYSTIC_CASK_BLUE = BLOCKS.register("mystic_fruit_cask_blue", () -> new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2, 3).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> MYSTIC_CASK_BLACK = BLOCKS.register("mystic_fruit_cask_black", () -> new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2, 3).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> MYSTIC_CASK_WHITE = BLOCKS.register("mystic_fruit_cask_white", () -> new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2, 3).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> MYSTIC_CASK_RED = BLOCKS.register("mystic_fruit_cask_red", () -> new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2, 3).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> MYSTIC_CASK_GOLD = BLOCKS.register("mystic_fruit_cask_gold", () -> new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2, 3).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> BEANS_SACK = BLOCKS.register("beans_sack", () -> new Block(BlockBehaviour.Properties.of(Material.WOOL).strength(2, 3).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> CINNAMON_SACK = BLOCKS.register("cinnamon_sack", () -> new Block(BlockBehaviour.Properties.of(Material.WOOL).strength(2, 3).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> TEA_SACK = BLOCKS.register("tea_sack", () -> new Block(BlockBehaviour.Properties.of(Material.WOOL).strength(2, 3).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> PEANUT_SACK = BLOCKS.register("peanut_sack", () -> new Block(BlockBehaviour.Properties.of(Material.WOOL).strength(2, 3).sound(SoundType.WOOL)));


    public static final RegistryObject<Block> EGGPLANT_CROP_TOP = BLOCKS.register("eggplant_top",
            () -> new EggplantTopBlock(Block.Properties.copy(Blocks.CARROTS)));
    public static final RegistryObject<Block> EGGPLANT_CROP_BOTTOM = BLOCKS.register("eggplant",
            () -> new DoubleCropBottom(Block.Properties.copy(Blocks.CARROTS), EGGPLANT_CROP_TOP, SADItems.EGGPLANT_SEEDS));
    public static final RegistryObject<Block> WILD_EGGPLANT = BLOCKS.register("wild_eggplant",
            () -> new BushBlock(Block.Properties.copy(Blocks.GRASS)));


    public static final RegistryObject<Block> BABY_CUCUMBER_VINE = BLOCKS.register("cucumber_baby",
            () -> new BabyCucumberVineBlock(BlockBehaviour.Properties.copy(ModBlocks.BUDDING_TOMATO_CROP.get())));
    public static final RegistryObject<Block> CUCUMBER_VINE = BLOCKS.register("cucumber_vine",
            () -> new CucumberVineBlock(BlockBehaviour.Properties.copy(ModBlocks.TOMATO_CROP.get())));
    public static final RegistryObject<Block> WILD_CUCUMBER = BLOCKS.register("wild_cucumber",
            () -> new WildCucumberBlock(BlockBehaviour.Properties.copy(Blocks.TALL_GRASS).sound(SoundType.VINE).offsetType(BlockBehaviour.OffsetType.NONE)));

    public static final RegistryObject<Block> BEAN_VINE = BLOCKS.register("bean_vine",
            () -> new BeanVineBlock(BlockBehaviour.Properties.copy(Blocks.VINE)));

    public static final RegistryObject<Block> CINNAMON_LOG = BLOCKS.register("cinnamon_log",
            () -> new CinnamonLogBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG)));
    public static final RegistryObject<Block> STRIPPED_CINNAMON_LOG = BLOCKS.register("stripped_cinnamon_log",
            () -> new CinnamonLogBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final RegistryObject<Block> CINNAMON_WOOD = BLOCKS.register("cinnamon_wood",
            () -> new CinnamonLogBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD)));
    public static final RegistryObject<Block> STRIPPED_CINNAMON_WOOD = BLOCKS.register("stripped_cinnamon_wood",
            () -> new CinnamonLogBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final RegistryObject<Block> CINNAMON_LEAVES = BLOCKS.register("cinnamon_leaves",
            () -> new ModLeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)));
    public static final RegistryObject<Block> CINNAMON_PLANKS = BLOCKS.register("cinnamon_planks",
            () -> new ModLeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
    public static final RegistryObject<Block> CINNAMON_SAPLING = BLOCKS.register("cinnamon_sapling",
            () -> new SaplingBlock(new CinnamonTreeGrower(), BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));
    public static final RegistryObject<Block> CINNAMON_TRAPDOOR = BLOCKS.register("cinnamon_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_TRAPDOOR)));
    public static final RegistryObject<Block> CINNAMON_PRESSURE_PLATE = BLOCKS.register("cinnamon_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, BlockBehaviour.Properties.copy(Blocks.OAK_PRESSURE_PLATE)));
    public static final RegistryObject<Block> CINNAMON_BUTTON = BLOCKS.register("cinnamon_button",
            () -> new WoodButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_BUTTON)));
    public static final RegistryObject<Block> CINNAMON_DOOR = BLOCKS.register("cinnamon_door",
            () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_DOOR)));
    public static final RegistryObject<Block> CINNAMON_LADDER = BLOCKS.register("cinnamon_ladder",
            () -> new LadderBlock(BlockBehaviour.Properties.copy(Blocks.LADDER)));
    //this is a lot of effort and I just. don't care.
    // public static final RegistryObject<Block> CINNAMON_CHEST = BLOCKS.register("cinnamon_chest",
    //         () -> new ChestBlock(BlockBehaviour.Properties.copy(Blocks.OAK_DOOR), () -> BlockEntityType.CHEST));

    public static final RegistryObject<Block> CORN_CROP_TOP = BLOCKS.register("corn_top",
            () -> new CornTopBlock(Block.Properties.copy(Blocks.BEETROOTS)));
    public static final RegistryObject<Block> CORN_CROP_BOTTOM = BLOCKS.register("corn",
            () -> new DoubleCropBottom(Block.Properties.copy(Blocks.BEETROOTS), CORN_CROP_TOP, SADItems.CORN_KERNELS));

    public static final RegistryObject<Block> OLIVE_VINE = BLOCKS.register("olives",
            () -> new OlivesBlock(BlockBehaviour.Properties.copy(Blocks.NETHER_WART)));

    public static final RegistryObject<Block> PEPPER_CROP = BLOCKS.register("peppers",
            () -> new PepperCropBlock(BlockBehaviour.Properties.copy(Blocks.CARROTS), SADItems.PEPPER_SEEDS));
    public static final RegistryObject<Block> WILD_PEPPERS = BLOCKS.register("wild_peppers",
            () -> new BushBlock(Block.Properties.copy(Blocks.GRASS)));

    public static final RegistryObject<Block> PEANUT_CROP = BLOCKS.register("peanut",
            () -> new SixStageCropBlock(BlockBehaviour.Properties.copy(Blocks.CARROTS), SADItems.PEANUT));
    public static final RegistryObject<Block> WILD_PEANUT = BLOCKS.register("wild_peanut",
            () -> new BushBlock(Block.Properties.copy(Blocks.GRASS)));

    public static final RegistryObject<Block> PINEAPPLE_SHRUB = BLOCKS.register("pineapple",
            () -> new CustomBushCropBlock.Age5(Block.Properties.copy(Blocks.SWEET_BERRY_BUSH),
                    SADItems.PINEAPPLE,
                    CustomBushCropBlock.BushProperties.builder()
                            .setMinLight(12)
                            .setGrowChance(3)
                            .setMatureAge(5)
                            .setFullBonus(0)
                            .setRandomExtra(0)
                            .setResetAge(0)
                            .setSoilTag(SADTags.PINEAPPLE_SOIL)
                            .make()));
    public static final RegistryObject<Block> WILD_PINEAPPLE = BLOCKS.register("wild_pineapple",
            () -> new LavalilyBlock(Block.Properties.copy(Blocks.LILY_PAD).sound(SoundType.WOOD), false));
    public static final RegistryObject<Block> LAVA_LILY = BLOCKS.register("lava_lily",
            () -> new LavalilyBlock(Block.Properties.copy(Blocks.LILY_PAD), true));

    public static final RegistryObject<Block> TEA_SHRUB = BLOCKS.register("tea_shrub",
            () -> new CustomBushCropBlock.Age3(Block.Properties.copy(Blocks.SWEET_BERRY_BUSH).sound(SoundType.AZALEA_LEAVES),
                    SADItems.TEA_LEAVES,
                    CustomBushCropBlock.BushProperties.builder()
                            .setDamageSource(null)
                            .setResetAge(1)
                            .setMinLight(0)
                            .setBaseResource(0)
                            .setSoilTag(BlockTags.SOUL_SPEED_BLOCKS)
                            .make()));

    public static final RegistryObject<Block> MYSTIC_FRUIT = BLOCKS.register("mystic",
            () -> new UndeterminedMysticFruitBlock(BlockBehaviour.Properties.copy(Blocks.POTATOES)));
    public static final RegistryObject<Block> MYSTIC_FRUIT_BLACK = BLOCKS.register("mystic_black",
            () -> new MysticFruitBlock(BlockBehaviour.Properties.copy(Blocks.POTATOES), SADItems.MYSTIC_SEED_BLACK));
    public static final RegistryObject<Block> MYSTIC_FRUIT_BLUE = BLOCKS.register("mystic_blue",
            () -> new MysticFruitBlock(BlockBehaviour.Properties.copy(Blocks.POTATOES), SADItems.MYSTIC_SEED_BLUE));
    public static final RegistryObject<Block> MYSTIC_FRUIT_GOLD = BLOCKS.register("mystic_gold",
            () -> new MysticFruitBlock(BlockBehaviour.Properties.copy(Blocks.POTATOES), SADItems.MYSTIC_SEED_GOLD));
    public static final RegistryObject<Block> MYSTIC_FRUIT_RED = BLOCKS.register("mystic_red",
            () -> new MysticFruitBlock(BlockBehaviour.Properties.copy(Blocks.POTATOES), SADItems.MYSTIC_SEED_RED));
    public static final RegistryObject<Block> MYSTIC_FRUIT_WHITE = BLOCKS.register("mystic_white",
            () -> new MysticFruitBlock(BlockBehaviour.Properties.copy(Blocks.POTATOES), SADItems.MYSTIC_SEED_WHITE));



    public static final RegistryObject<Block> CHEESE_WHEEL = BLOCKS.register("cheese_wheel",
            () -> new PieBlock(Block.Properties.copy(Blocks.SPONGE), SADItems.CHEESE_SLICE));
    public static final RegistryObject<Block> CHORAL_CHEESE_WHEEL = BLOCKS.register("choral_cheese_wheel",
            () -> new PieBlock(Block.Properties.copy(Blocks.SPONGE), SADItems.CHORAL_CHEESE_SLICE));
    public static final RegistryObject<Block> CRIMSON_CHEESE_WHEEL = BLOCKS.register("crimson_cheese_wheel",
            () -> new PieBlock(Block.Properties.copy(Blocks.SPONGE), SADItems.CRIMSON_CHEESE_WHEEL));
    public static final RegistryObject<Block> BLUE_CHEESE_WHEEL = BLOCKS.register("blue_cheese_wheel",
            () -> new PieBlock(Block.Properties.copy(Blocks.SPONGE), SADItems.BLUE_CHEESE_SLICE));

    public static final RegistryObject<Block> UPSIDE_DOWN_CAKE = BLOCKS.register("upside_down_cake",
            () -> new CakeBlock(Block.Properties.copy(Blocks.CAKE)));
    public static final RegistryObject<Block> BUTTERSCOTCH_PIE = BLOCKS.register("butterscotch_pie",
            () -> new PieBlock(Block.Properties.copy(Blocks.CAKE), SADItems.SLICE_OF_BUTTERSCOTCH_PIE));
    public static final RegistryObject<Block> PIZZA = BLOCKS.register("pizza",
            () -> new PieBlock(Block.Properties.copy(Blocks.CAKE), SADItems.PIZZA_SLICE));


    public static final RegistryObject<Block> FRIED_CHICKEN_DINNER_BLOCK = BLOCKS.register("fried_chicken_dinner",
            () -> new ChickenDinnerBlock(Block.Properties.copy(Blocks.CAKE), SADItems.FRIED_CHICKEN_DINNER_PLATE, true));
    public static final RegistryObject<Block> ENCHILADAS_BLOCK = BLOCKS.register("enchiladas",
            () -> new EnchiladasBlock(Block.Properties.copy(Blocks.CAKE), SADItems.ENCHILADA, true));
    public static final RegistryObject<Block> PINEAPPLE_CURRY_RICE_BLOCK = BLOCKS.register("pineapple_curry_rice",
            () -> new PineappleCurryRiceBlock(Block.Properties.copy(Blocks.CAKE), SADItems.PINEAPPLE_CURRY_RICE_SERVING, true));
    public static final RegistryObject<Block> PIZZA_TOWER_BLOCK = BLOCKS.register("pizza_tower",
            () -> new PizzaTowerBlock(Block.Properties.copy(Blocks.CAKE), SADItems.PIZZA_TOWER_TAKE, true));
    public static final RegistryObject<Block> SALMON_EN_CROUTE_BLOCK = BLOCKS.register("salmon_en_croute",
            () -> new SalmonEnCrouteBlock(Block.Properties.copy(Blocks.CAKE), SADItems.SALMON_EN_CROUTE_PLATE, true));
    public static final RegistryObject<Block> SCHOOL_LUNCH_PLATTER_BLOCK = BLOCKS.register("school_lunch_platter",
            () -> new SchoolLunchPlatterBlock(Block.Properties.copy(Blocks.CAKE), SADItems.SCHOOL_LUNCH, true));
}
