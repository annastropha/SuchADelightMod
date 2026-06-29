package blue.thejester.suchadelight.common.world;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.registry.SADBlocks;
import blue.thejester.suchadelight.common.registry.SADFeatures;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.Vec3i;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.HugeFungusConfiguration;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.AcaciaFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.heightproviders.ConstantHeight;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class SADWildCropGeneration {


    public static final DeferredRegister<PlacedFeature> PLACED_FEATURES =
            DeferredRegister.create(Registry.PLACED_FEATURE_REGISTRY, SuchADelight.MODID);
    public static final DeferredRegister<ConfiguredFeature<?, ?>> CONFIGURED_FEATURES =
            DeferredRegister.create(Registry.CONFIGURED_FEATURE_REGISTRY, SuchADelight.MODID);


    public static final RegistryObject<ConfiguredFeature<?, ?>> WILD_EGGPLANT = CONFIGURED_FEATURES.register("patch_wild_eggplant",
            () -> new ConfiguredFeature<>(Feature.FLOWER,
                    new RandomPatchConfiguration(48, 6, 4, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                            new SimpleBlockConfiguration(BlockStateProvider.simple(SADBlocks.WILD_EGGPLANT.get()))))));
    public static final RegistryObject<PlacedFeature> WILD_EGGPLANT_PLACED = PLACED_FEATURES.register("patch_wild_eggplant",
            () -> new PlacedFeature(WILD_EGGPLANT.getHolder().get(), List.of(RarityFilter.onAverageOnceEvery(25),
                    InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));


    public static final RegistryObject<ConfiguredFeature<?, ?>> WILD_BEANS = CONFIGURED_FEATURES.register("patch_bean_vine",
            () -> new ConfiguredFeature<>(SADFeatures.BEAN_VINE.get(),
                    new NoneFeatureConfiguration()));
    public static final RegistryObject<PlacedFeature> WILD_BEANS_PLACED = PLACED_FEATURES.register("patch_bean_vine",
            () -> new PlacedFeature(WILD_BEANS.getHolder().get(), List.of(
                    RarityFilter.onAverageOnceEvery(5),
                    CountPlacement.of(100),
                    InSquarePlacement.spread(),
                    HeightRangePlacement.uniform(VerticalAnchor.absolute(64), VerticalAnchor.absolute(130)),
                    BiomeFilter.biome())));


    private static final BlockPredicate CUKES_PREDICATE = BlockPredicate.allOf(
            BlockPredicate.matchesBlocks(Vec3i.ZERO, Blocks.AIR),
            BlockPredicate.matchesBlocks(Direction.UP.getNormal(), Blocks.AIR),
            BlockPredicate.matchesTag(Direction.DOWN.getNormal(), BlockTags.DIRT),
            BlockPredicate.anyOf(
                    BlockPredicate.matchesTag(new Vec3i(1, 1, 0), BlockTags.BIRCH_LOGS),
                    BlockPredicate.matchesTag(new Vec3i(-1, 1, 0), BlockTags.BIRCH_LOGS),
                    BlockPredicate.matchesTag(new Vec3i(0, 1, -1), BlockTags.BIRCH_LOGS),
                    BlockPredicate.matchesTag(new Vec3i(0, 1, 1), BlockTags.BIRCH_LOGS)
            )
    );
    public static final RegistryObject<ConfiguredFeature<?, ?>> WILD_CUCUMBER = CONFIGURED_FEATURES.register("patch_wild_cucumber",
            () -> new ConfiguredFeature<>(Feature.FLOWER,
                    new RandomPatchConfiguration(64, 8, 3,
                            PlacementUtils.filtered(SADFeatures.LESS_SIMPLE_BLOCK.get(),
                                    new SimpleBlockConfiguration(BlockStateProvider.simple(SADBlocks.WILD_CUCUMBER.get())),
                                    CUKES_PREDICATE)
                    )));
    public static final RegistryObject<PlacedFeature> WILD_CUCUMBER_PLACED = PLACED_FEATURES.register("patch_wild_cucumber",
            () -> new PlacedFeature(WILD_CUCUMBER.getHolder().get(), List.of(RarityFilter.onAverageOnceEvery(6),
                    InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome())));

    public static final RegistryObject<ConfiguredFeature<?, ?>> CINNAMON_TREE =
            CONFIGURED_FEATURES.register("cinnamon_tree", () ->
                    new ConfiguredFeature<>(Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                            BlockStateProvider.simple(SADBlocks.CINNAMON_LOG.get()),
                            new StraightTrunkPlacer(6, 5, 3),
                            BlockStateProvider.simple(SADBlocks.CINNAMON_LEAVES.get()),
                            new AcaciaFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                            new TwoLayersFeatureSize(1, 0, 2)).build()));
    public static final RegistryObject<PlacedFeature> CINNAMON_TREE_SURVIVABLE = PLACED_FEATURES.register("cinnamon_tree",
            () -> new PlacedFeature(CINNAMON_TREE.getHolder().get(),
                    List.of(PlacementUtils.filteredByBlockSurvival(SADBlocks.CINNAMON_SAPLING.get()))));

    public static final RegistryObject<ConfiguredFeature<?, ?>> CINNAMON_TREE_RANDOM = CONFIGURED_FEATURES.register("cinnamon_tree_place",
            () -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(
                    List.of(new WeightedPlacedFeature(CINNAMON_TREE_SURVIVABLE.getHolder().get(), 0.5f)),
                    CINNAMON_TREE_SURVIVABLE.getHolder().get())));
    public static final RegistryObject<PlacedFeature> CINNAMON_TREE_PATCH = PLACED_FEATURES.register("cinnamon_tree_patch",
            () -> new PlacedFeature(CINNAMON_TREE_RANDOM.getHolder().get(), VegetationPlacements.treePlacement(
                    PlacementUtils.countExtra(1, 0.1f, 2))));


    public static final RegistryObject<ConfiguredFeature<?, ?>> OLIVE_BEARING_TREE = CONFIGURED_FEATURES.register("olive_bearer_tree",
            () -> new ConfiguredFeature<>(Feature.HUGE_FUNGUS, new HugeFungusConfiguration(
                    Blocks.CRIMSON_NYLIUM.defaultBlockState(),
                    Blocks.CRIMSON_STEM.defaultBlockState(),
                    Blocks.NETHER_WART_BLOCK.defaultBlockState(),
                    SADBlocks.OLIVE_VINE.get().defaultBlockState(),
                    false))
    );
    public static final RegistryObject<PlacedFeature> OLIVE_BEARING_TREE_SURVIVABLE = PLACED_FEATURES.register("olive_bearer_tree_survivable",
            () -> new PlacedFeature(OLIVE_BEARING_TREE.getHolder().get(),
                    List.of(PlacementUtils.filteredByBlockSurvival(Blocks.CRIMSON_FUNGUS))));

    public static final RegistryObject<ConfiguredFeature<?, ?>> OLIVE_BEARING_TREE_RANDOM = CONFIGURED_FEATURES.register("olive_bearer_tree_random",
            () -> new ConfiguredFeature<>(Feature.RANDOM_SELECTOR, new RandomFeatureConfiguration(
                    List.of(new WeightedPlacedFeature(OLIVE_BEARING_TREE_SURVIVABLE.getHolder().get(), 0.5f)),
                    OLIVE_BEARING_TREE_SURVIVABLE.getHolder().get())));
    public static final RegistryObject<PlacedFeature> OLIVE_BEARING_TREE_PATCH = PLACED_FEATURES.register("olive_bearer_tree_patch",
            () -> new PlacedFeature(OLIVE_BEARING_TREE_RANDOM.getHolder().get(), List.of(
                    CountOnEveryLayerPlacement.of(8),
                    BiomeFilter.biome(),
                    InSquarePlacement.spread(),
                    PlacementUtils.countExtra(2, 0.1f, 2)
            )));


    public static final RegistryObject<ConfiguredFeature<?, ?>> WILD_PEPPERS = CONFIGURED_FEATURES.register("patch_wild_peppers",
            () -> new ConfiguredFeature<>(Feature.FLOWER,
                    new RandomPatchConfiguration(48, 6, 4, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                            new SimpleBlockConfiguration(BlockStateProvider.simple(SADBlocks.WILD_PEPPERS.get()))))));
    public static final RegistryObject<PlacedFeature> WILD_PEPPERS_PLACED = PLACED_FEATURES.register("patch_wild_peppers",
            () -> new PlacedFeature(WILD_PEPPERS.getHolder().get(), List.of(RarityFilter.onAverageOnceEvery(30),
                    InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));

    public static final RegistryObject<ConfiguredFeature<?, ?>> WILD_PEANUT = CONFIGURED_FEATURES.register("patch_wild_peanut",
            () -> new ConfiguredFeature<>(Feature.FLOWER,
                    new RandomPatchConfiguration(48, 6, 4, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                            new SimpleBlockConfiguration(BlockStateProvider.simple(SADBlocks.WILD_PEANUT.get()))))));
    public static final RegistryObject<PlacedFeature> WILD_PEANUT_PLACED = PLACED_FEATURES.register("patch_wild_peanut",
            () -> new PlacedFeature(WILD_PEANUT.getHolder().get(), List.of(RarityFilter.onAverageOnceEvery(25),
                    InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome())));


    private static final BlockPredicate PINEAPPLE_PREDICATE = BlockPredicate.allOf(
            BlockPredicate.matchesBlocks(Vec3i.ZERO, Blocks.AIR),
            BlockPredicate.matchesBlocks(Direction.UP.getNormal(), Blocks.AIR),
            BlockPredicate.matchesFluids(Direction.DOWN.getNormal(), Fluids.LAVA),
            BlockPredicate.matchesFluids(Direction.DOWN.getNormal().multiply(2), Fluids.LAVA)
    );
    public static final RegistryObject<ConfiguredFeature<?, ?>> WILD_PINEAPPLE = CONFIGURED_FEATURES.register("patch_wild_pineapple",
            () -> new ConfiguredFeature<>(Feature.FLOWER,
                    new RandomPatchConfiguration(48, 6, 4, PlacementUtils.filtered(Feature.SIMPLE_BLOCK,
                            new SimpleBlockConfiguration(BlockStateProvider.simple(SADBlocks.WILD_PINEAPPLE.get())), PINEAPPLE_PREDICATE))));
    public static final RegistryObject<PlacedFeature> WILD_PINEAPPLE_PLACED = PLACED_FEATURES.register("patch_wild_pineapple",
            () -> new PlacedFeature(WILD_PINEAPPLE.getHolder().get(), List.of(
                    RarityFilter.onAverageOnceEvery(50),
                    InSquarePlacement.spread(),
                    HeightRangePlacement.of(ConstantHeight.of(VerticalAnchor.absolute(32))),
                    BiomeFilter.biome())));

    /*
     public static final RegistryObject<ConfiguredFeature<?, ?>> WILD_TEA = CONFIGURED_FEATURES.register("patch_wild_tea",
             () -> new ConfiguredFeature<>(Feature.FLOWER,
                     new RandomPatchConfiguration(48, 6, 4, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                             new SimpleBlockConfiguration(BlockStateProvider.simple(SADBlocks.TEA_SHRUB.get()))))));
     public static final RegistryObject<PlacedFeature> WILD_TEA_PLACED = PLACED_FEATURES.register("patch_wild_tea",
             () -> new PlacedFeature(WILD_TEA.getHolder().get(), List.of(RarityFilter.onAverageOnceEvery(20),
                     InSquarePlacement.spread(),
                     CountOnEveryLayerPlacement.of(1), BiomeFilter.biome())));`
    */
}