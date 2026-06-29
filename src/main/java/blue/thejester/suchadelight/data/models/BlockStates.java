package blue.thejester.suchadelight.data.models;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.blocks.*;
import blue.thejester.suchadelight.common.blocks.keg.KegBlock;
import blue.thejester.suchadelight.common.registry.SADBlocks;
import com.google.common.collect.Lists;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import vectorwing.farmersdelight.common.block.FeastBlock;
import vectorwing.farmersdelight.common.block.PieBlock;

import java.util.List;

public class BlockStates extends BlockStateProvider implements ModelGenerationUtils {

    public BlockStates(DataGenerator gen, ExistingFileHelper exFileHelper) {
        super(gen, SuchADelight.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        crateBlockModel(SADBlocks.EGGPLANT_CRATE.get(), "eggplant");
        crateBlockModel(SADBlocks.CORN_CRATE.get(), "corn");
        crateBlockModel(SADBlocks.CUCUMBER_CRATE.get(), "cucumber");
        crateBlockModel(SADBlocks.PEPPER_CRATE.get(), "pepper");
        crateBlockModel(SADBlocks.PINEAPPLE_CRATE.get(), "pineapple");
        caskBlockModel(SADBlocks.OLIVES_CASK.get(), "olives");
        caskBlockModel(SADBlocks.MYSTIC_CASK_BLUE.get(), "mystic_blue");
        caskBlockModel(SADBlocks.MYSTIC_CASK_BLACK.get(), "mystic_black");
        caskBlockModel(SADBlocks.MYSTIC_CASK_WHITE.get(), "mystic_white");
        caskBlockModel(SADBlocks.MYSTIC_CASK_RED.get(), "mystic_red");
        caskBlockModel(SADBlocks.MYSTIC_CASK_GOLD.get(), "mystic_gold");
        sackBlockModel(SADBlocks.BEANS_SACK.get(), "beans");
        sackBlockModel(SADBlocks.CINNAMON_SACK.get(), "cinnamon");
        sackBlockModel(SADBlocks.TEA_SACK.get(), "tea");
        sackBlockModel(SADBlocks.PEANUT_SACK.get(), "peanut");
        agedCrossBlockModel(SADBlocks.EGGPLANT_CROP_BOTTOM.get(), DoubleCropBottom.AGE, "eggplant");
        lowFidelityAgedCrossBlockModel(SADBlocks.BABY_CUCUMBER_VINE.get(), BabyCucumberVineBlock.AGE, "cucumber_baby", Lists.newArrayList(0,1,2,3,3));
        simpleCross(SADBlocks.WILD_EGGPLANT.get());
        logBlock((RotatedPillarBlock) SADBlocks.CINNAMON_LOG.get());
        logBlock((RotatedPillarBlock) SADBlocks.STRIPPED_CINNAMON_LOG.get());
        ResourceLocation logTex = blockResourcePath(SADBlocks.CINNAMON_LOG.get());
        axisBlock((RotatedPillarBlock) SADBlocks.CINNAMON_WOOD.get(), logTex, logTex);
        logTex = blockResourcePath(SADBlocks.STRIPPED_CINNAMON_LOG.get());
        axisBlock((RotatedPillarBlock) SADBlocks.STRIPPED_CINNAMON_WOOD.get(), logTex, logTex);
        simpleBlock(SADBlocks.CINNAMON_PLANKS.get());
        simpleClear(SADBlocks.CINNAMON_LEAVES.get());
        simpleCross(SADBlocks.CINNAMON_SAPLING.get());
        doorBlockWithRenderType((DoorBlock) SADBlocks.CINNAMON_DOOR.get(),
                new ResourceLocation(SuchADelight.MODID, "block/cinnamon_door_bottom"),
                new ResourceLocation(SuchADelight.MODID, "block/cinnamon_door_top"),
                "cutout");
        trapdoorBlockWithRenderType((TrapDoorBlock) SADBlocks.CINNAMON_TRAPDOOR.get(),
                blockTexture(SADBlocks.CINNAMON_TRAPDOOR.get()),
                true, "cutout");
        buttonBlock((ButtonBlock) SADBlocks.CINNAMON_BUTTON.get(), blockTexture(SADBlocks.CINNAMON_PLANKS.get()));
        pressurePlateBlock((PressurePlateBlock) SADBlocks.CINNAMON_PRESSURE_PLATE.get(), blockTexture(SADBlocks.CINNAMON_PLANKS.get()));
        agedCrossBlockModel(SADBlocks.CORN_CROP_BOTTOM.get(), DoubleCropBottom.AGE, "corn");
        lowFidelityAgedCrossBlockModel(SADBlocks.CORN_CROP_TOP.get(), CornTopBlock.AGE, "corn_top", Lists.newArrayList(0,0,0,1,1,2));
        agedCrossBlockModel(SADBlocks.OLIVE_VINE.get(), OlivesBlock.AGE);
        agedCrossBlockModel(SADBlocks.PEANUT_CROP.get(), SixStageCropBlock.AGE);
        simpleCross(SADBlocks.WILD_PEPPERS.get());
        simpleCross(SADBlocks.WILD_PEANUT.get());
        agedCrossBlockModel(SADBlocks.PINEAPPLE_SHRUB.get(), CustomBushCropBlock.Age5.AGE);
        agedCrossBlockModel(SADBlocks.TEA_SHRUB.get(), CustomBushCropBlock.Age3.AGE);
        agedCrossBlockModel(SADBlocks.MYSTIC_FRUIT.get(), UndeterminedMysticFruitBlock.AGE);
        agedCrossBlockModel(SADBlocks.MYSTIC_FRUIT_BLACK.get(), MysticFruitBlock.AGE);
        agedCrossBlockModel(SADBlocks.MYSTIC_FRUIT_BLUE.get(), MysticFruitBlock.AGE);
        agedCrossBlockModel(SADBlocks.MYSTIC_FRUIT_GOLD.get(), MysticFruitBlock.AGE);
        agedCrossBlockModel(SADBlocks.MYSTIC_FRUIT_RED.get(), MysticFruitBlock.AGE);
        agedCrossBlockModel(SADBlocks.MYSTIC_FRUIT_WHITE.get(), MysticFruitBlock.AGE);

        this.feastBlock((FeastBlock) SADBlocks.FRIED_CHICKEN_DINNER_BLOCK.get());
        this.feastBlock((FeastBlock) SADBlocks.SALMON_EN_CROUTE_BLOCK.get());
        this.feastBlock((FeastBlock) SADBlocks.ENCHILADAS_BLOCK.get());
        this.feastBlock((FeastBlock) SADBlocks.SCHOOL_LUNCH_PLATTER_BLOCK.get());
        this.feastBlock((FeastBlock) SADBlocks.PIZZA_TOWER_BLOCK.get());
        this.feastBlock((FeastBlock) SADBlocks.PINEAPPLE_CURRY_RICE_BLOCK.get());

        pieBlock(SADBlocks.BUTTERSCOTCH_PIE.get());
        pieBlock(SADBlocks.CHEESE_WHEEL.get());
        pieBlock(SADBlocks.CHORAL_CHEESE_WHEEL.get());
        pieBlock(SADBlocks.BLUE_CHEESE_WHEEL.get());
        pieBlock(SADBlocks.CRIMSON_CHEESE_WHEEL.get());

        //Keg

        getVariantBuilder(SADBlocks.KEG.get())
                .forAllStates(state -> {
                    String kegState = state.getValue(KegBlock.STATE).getSerializedName();
                    boolean open = state.getValue(KegBlock.OPEN);
                    int facing = state.getValue(KegBlock.FACING).get2DDataValue() * 90;
                    ResourceLocation parentName = new ResourceLocation(SuchADelight.MODID, "keg" + (open ? "_open" : ""));
                    String stageName = parentName.getPath() + "_" + kegState;
                    ResourceLocation texKey = new ResourceLocation(SuchADelight.MODID, BLOCK_PATH + "keg_side_" + kegState);
                    ResourceLocation goopKey = new ResourceLocation(SuchADelight.MODID, BLOCK_PATH + "keg_goop_" + kegState);
                    return ConfiguredModel.builder()
                            .modelFile(models().withExistingParent(stageName, parentName)
                                    .texture("stagetex", texKey)
                                    .texture("gooptex", goopKey))
                            .rotationY(facing).build();
                });
    }
    public void pieBlock(Block block) {
        getVariantBuilder(block)
                .forAllStates(state -> {
                            int bites = state.getValue(PieBlock.BITES);
                            String suffix = bites > 0 ? "_slice" + bites : "";
                            return ConfiguredModel.builder()
                                    .modelFile(existingModel(getBlockName(block) + suffix))
                                    .rotationY(((int) state.getValue(PieBlock.FACING).toYRot() + 180) % 360)
                                    .build();
                        }
                );
    }

    public ModelFile existingModel(Block block) {
        return new ModelFile.ExistingModelFile(blockResourcePath(block), models().existingFileHelper);
    }

    public ModelFile existingModel(String path) {
        return new ModelFile.ExistingModelFile(blockResourcePath(path), models().existingFileHelper);
    }

    private void feastBlock(FeastBlock block) {
        getVariantBuilder(block)
                .forAllStates(state -> {
                    IntegerProperty servingsProperty = block.getServingsProperty();
                    int servings = state.getValue(servingsProperty);

                    String suffix = "_stage" + (block.getMaxServings() - servings);

                    if (servings == 0) {
                        suffix = block.hasLeftovers ? "_leftover" : "_stage" + (servingsProperty.getPossibleValues().toArray().length - 2);
                    }

                    return ConfiguredModel.builder()
                            .modelFile(existingModel(getBlockName(block) + suffix))
                            .rotationY(((int) state.getValue(FeastBlock.FACING).toYRot() + 180) % 360)
                            .build();
                });
    }

    private void simpleCross(Block block) {
        this.simpleBlock(block, models().cross(getBlockName(block), blockResourcePath(block)).renderType("cutout"));
    }
    private void simpleClear(Block block) {
        this.simpleBlock(block, models().cubeAll(getBlockName(block), blockResourcePath(block)).renderType("cutout"));
    }

    private void doublePlant(Block block, EnumProperty half) {
        getVariantBuilder(block)
                .forAllStates(state -> {
                    String suffix = state.getValue(half).toString();
                    String stageName = getBlockName(block) + "_" + suffix;
                    return ConfiguredModel.builder()
                            .modelFile(models().cross(stageName, blockResourcePath(stageName)).renderType("cutout")).build();
                });
    }
    private void caskBlockModel(Block block, String crop) {
        this.simpleBlock(block, models().cubeBottomTop(getBlockName(block),
                blockResourcePath("cask_side"),
                blockResourcePath("cask_bottom"),
                blockResourcePath("cask_" + crop + "_top")));
    }
    private void crateBlockModel(Block block, String crop) {
        this.simpleBlock(block, models().cubeBottomTop(getBlockName(block),
                blockResourcePath("crate_" + crop + "_side"),
                blockResourcePath("crate_bottom"),
                blockResourcePath("crate_" + crop + "_top")));
    }
    private void sackBlockModel(Block block, String crop) {
        this.simpleBlock(block, models().cubeBottomTop(getBlockName(block),
                blockResourcePath("sack_side"),
                blockResourcePath("sack_bottom"),
                blockResourcePath("sack_" + crop + "_top")));
    }

    private void agedCrossBlockModel(Block block, IntegerProperty age) {
        getVariantBuilder(block)
                .forAllStates(state -> {
                    int ageSuffix = state.getValue(age);
                    String stageName = getBlockName(block) + "_stage" + ageSuffix;
                    return ConfiguredModel.builder()
                            .modelFile(models().cross(stageName, blockResourcePath(stageName)).renderType("cutout")).build();
                });
    }
    private void agedCrossBlockModel(Block block, IntegerProperty age, String textureKey) {
        getVariantBuilder(block)
                .forAllStates(state -> {
                    int ageValue = state.getValue(age);
                    String stageName = getBlockName(block) + "_stage" + ageValue;
                    String stageTexture = textureKey + "_stage" + ageValue;
                    return ConfiguredModel.builder()
                            .modelFile(models().cross(stageName, blockResourcePath(stageTexture)).renderType("cutout")).build();
                });
    }

    //For an aged cross block (a 'crop' usually) that has unrepresented stages by reusing textures
    private void lowFidelityAgedCrossBlockModel(Block block, IntegerProperty age, String textureKey, List<Integer> spriteNums) {
        getVariantBuilder(block)
                .forAllStates(state -> {
                    int ageValue = state.getValue(age);
                    if ( ageValue < spriteNums.size()) ageValue = spriteNums.get(ageValue);
                    String stageName = getBlockName(block) + "_stage" + ageValue;
                    String stageTexture = textureKey + "_stage" + ageValue;
                    return ConfiguredModel.builder()
                            .modelFile(models().cross(stageName, blockResourcePath(stageTexture)).renderType("cutout")).build();
                });
    }
}
