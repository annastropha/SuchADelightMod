package blue.thejester.suchadelight.data;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.registry.SADBlocks;
import blue.thejester.suchadelight.common.registry.SADItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.FrameType;
import net.minecraft.advancements.critereon.*;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.FarmersDelight;

import java.util.Map;
import java.util.function.Consumer;

public class ExtraDelightAdvancements implements Consumer<Consumer<Advancement>> {
    private final String BG_TEXTURE = "suchadelight:textures/block/cinnamon_log.png";

    public void accept(Consumer<Advancement> advConsumer) {
        // Root: get any seed or selfseed from the mod, or a keg, or a cinnasapling
        Advancement root = Advancement.Builder.advancement()
                .display(SADItems.EGGPLANT_SEEDS.get(),
                        Component.translatable("advancements.root.title"),
                        Component.translatable("advancements.root.description"),
                        new ResourceLocation(BG_TEXTURE),
                        FrameType.TASK, false, false, false)
                .addCriterion("root", InventoryChangeTrigger.TriggerInstance.hasItems(
                        ItemPredicate.Builder.item().of(SADItems.KEG.get(),
                                SADItems.CINNAMON.get(),
                                SADItems.BEANS.get(),
                                SADItems.CORN_KERNELS.get(),
                                SADItems.CORN.get(),
                                SADItems.CUCUMBER_SEEDS.get(),
                                SADItems.CUCUMBER.get(),
                                SADItems.EGGPLANT_SEEDS.get(),
                                SADItems.EGGPLANT.get(),
                                SADItems.OLIVES.get(),
                                SADItems.PEANUT.get(),
                                SADItems.PEPPER.get(),
                                SADItems.PEPPER_SEEDS.get(),
                                SADItems.PINEAPPLE_HUSK.get(),
                                SADItems.PINEAPPLE.get(),
                                SADItems.TEA_LEAVES.get(),
                                SADItems.CINNAMON_SAPLING.get()).build()
                ))
                .save(advConsumer, SuchADelight.MODID + ":root");
        // Nut: Get Peanut
        Advancement nut = Advancement.Builder.advancement()
                .display(SADItems.PEANUT.get(),
                        Component.translatable("advancements.nut.title"),
                        Component.translatable("advancements.nut.description"),
                        new ResourceLocation(BG_TEXTURE),
                        FrameType.TASK, true, true, false)
                .parent(root)
                .addCriterion("getnut", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.PEANUT.get()))
                .save(advConsumer, SuchADelight.MODID + ":nut");
        // Leaving the Farm: Get all the new normal overworld crops
        Advancement leavingTheFarm = Advancement.Builder.advancement()
                .parent(nut)
                .display(SADItems.EGGPLANT.get(),
                        Component.translatable("advancements.leaving_the_farm.title"),
                        Component.translatable("advancements.leaving_the_farm.description"),
                        new ResourceLocation(BG_TEXTURE),
                        FrameType.TASK, false, false, false)
                .addCriterion("corn", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.CORN_KERNELS.get()))
                .addCriterion("cuke", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.CUCUMBER_SEEDS.get()))
                .addCriterion("egpl", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.EGGPLANT_SEEDS.get()))
                .addCriterion("bean", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.BEANS.get()))
                .addCriterion("peen", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.PEANUT.get()))
                .addCriterion("pepp", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.PEPPER_SEEDS.get()))
                .addCriterion("cinn", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.CINNAMON_SAPLING.get()))
                .save(advConsumer, SuchADelight.MODID + ":leaving_the_farm");
        // Invasive Species: Get all the nether crops
        Advancement invasiveSpecies = Advancement.Builder.advancement()
                .parent(leavingTheFarm)
                .display(SADItems.PINEAPPLE.get(),
                        Component.translatable("advancements.invasive_species.title"),
                        Component.translatable("advancements.invasive_species.description"),
                        new ResourceLocation(BG_TEXTURE),
                        FrameType.TASK, false, false, false)
                .addCriterion("olive", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.OLIVES.get()))
                .addCriterion("tleav", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.TEA_LEAVES.get()))
                .addCriterion("phusk", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.PINEAPPLE_HUSK.get()))
                .save(advConsumer, SuchADelight.MODID + ":invasive_species");
        // Crop Quaternion: Plant all the new crops
        Advancement cropQuaternion = Advancement.Builder.advancement()
                .parent(invasiveSpecies)
                .display(SADItems.TEA_LEAVES.get(),
                        Component.translatable("advancements.crop_quaternion.title"),
                        Component.translatable("advancements.crop_quaternion.description"),
                        new ResourceLocation(BG_TEXTURE),
                        FrameType.CHALLENGE, true, true, false)
                .addCriterion("bean", net.minecraft.advancements.critereon.PlacedBlockTrigger.TriggerInstance.placedBlock((Block) SADBlocks.BEAN_VINE.get()))
                .addCriterion("cinn", net.minecraft.advancements.critereon.PlacedBlockTrigger.TriggerInstance.placedBlock((Block) SADBlocks.CINNAMON_SAPLING.get()))
                .addCriterion("cor", net.minecraft.advancements.critereon.PlacedBlockTrigger.TriggerInstance.placedBlock((Block) SADBlocks.CORN_CROP_BOTTOM.get()))
                .addCriterion("cuc", net.minecraft.advancements.critereon.PlacedBlockTrigger.TriggerInstance.placedBlock((Block) SADBlocks.BABY_CUCUMBER_VINE.get()))
                .addCriterion("eg", net.minecraft.advancements.critereon.PlacedBlockTrigger.TriggerInstance.placedBlock((Block) SADBlocks.EGGPLANT_CROP_BOTTOM.get()))
                .addCriterion("ol", net.minecraft.advancements.critereon.PlacedBlockTrigger.TriggerInstance.placedBlock((Block) SADBlocks.OLIVE_VINE.get()))
                .addCriterion("pea", net.minecraft.advancements.critereon.PlacedBlockTrigger.TriggerInstance.placedBlock((Block) SADBlocks.PEANUT_CROP.get()))
                .addCriterion("pep", net.minecraft.advancements.critereon.PlacedBlockTrigger.TriggerInstance.placedBlock((Block) SADBlocks.PEPPER_CROP.get()))
                .addCriterion("pi", net.minecraft.advancements.critereon.PlacedBlockTrigger.TriggerInstance.placedBlock((Block) SADBlocks.PINEAPPLE_SHRUB.get()))
                .addCriterion("tea", net.minecraft.advancements.critereon.PlacedBlockTrigger.TriggerInstance.placedBlock((Block) SADBlocks.TEA_SHRUB.get()))
                .rewards(net.minecraft.advancements.AdvancementRewards.Builder.experience(100))
                .save(advConsumer, SuchADelight.MODID + ":crop_quaternion");
        // Starseeds: get Ancient seeds
        Advancement starseeds = Advancement.Builder.advancement()
                .parent(cropQuaternion)
                .display(SADItems.ANCIENT_SEED.get(),
                        Component.translatable("advancements.starseeds.title"),
                        Component.translatable("advancements.starseeds.description"),
                        new ResourceLocation(BG_TEXTURE),
                        FrameType.CHALLENGE, true, true, false)
                .addCriterion("W", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.ANCIENT_SEED.get()))
                .save(advConsumer, SuchADelight.MODID + ":starseeds");
        // Prismatic Morning Dew: get Ancient fruit of each color
        Advancement prismatic = Advancement.Builder.advancement()
                .parent(starseeds)
                .display(SADItems.MYSTIC_WINE_WHITE.get(),
                        Component.translatable("advancements.prismatic_morning_dew.title"),
                        Component.translatable("advancements.prismatic_morning_dew.description"),
                        new ResourceLocation(BG_TEXTURE),
                        FrameType.CHALLENGE, true, true, false)
                .addCriterion("W", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.MYSTIC_FRUIT_WHITE.get()))
                .addCriterion("U", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.MYSTIC_FRUIT_BLUE.get()))
                .addCriterion("B", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.MYSTIC_FRUIT_BLACK.get()))
                .addCriterion("R", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.MYSTIC_FRUIT_RED.get()))
                .addCriterion("G", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.MYSTIC_FRUIT_GOLD.get()))
                .save(advConsumer, SuchADelight.MODID + ":prismatic_morning_dew");
        // Keggers Bro: Get a keg
        Advancement keg = Advancement.Builder.advancement().display(SADItems.KEG.get(),
                        Component.translatable("advancements.placekeg.title"),
                        Component.translatable("advancements.placekeg.description"),
                        new ResourceLocation(BG_TEXTURE),
                        FrameType.TASK, false, false, false)
                .parent(root)
                .addCriterion("placekeg", PlacedBlockTrigger.TriggerInstance.placedBlock(SADBlocks.KEG.get()))
                .save(advConsumer, SuchADelight.MODID + ":placekeg");
        // After Dark: Close a keg in darkness
        Advancement darkKeg = Advancement.Builder.advancement().display(SADItems.KEG.get(),
                        Component.translatable("advancements.darkkeg.title"),
                        Component.translatable("advancements.darkkeg.description"),
                        new ResourceLocation("minecraft:textures/block/nether_bricks.png"),
                        FrameType.TASK, false, false, false)
                .parent(keg)
                .addCriterion("darkKeg",
                        ItemInteractWithBlockTrigger.TriggerInstance.itemUsedOnBlock(
                                LocationPredicate.Builder.location()
                                        .setBlock(BlockPredicate.Builder.block().of(SADBlocks.KEG.get()).build())
                                        .setLight(LightPredicate.Builder.light().setComposite(MinMaxBounds.Ints.atMost(2)).build()),
                                ItemPredicate.Builder.item().hasDurability(MinMaxBounds.Ints.ANY).withCount(MinMaxBounds.Ints.ANY))
                )
                .save(advConsumer, SuchADelight.MODID + ":darkkeg");
        // Toothless: Drink every tea
        Advancement toothless = Advancement.Builder.advancement()
                .parent(keg)
                .display(SADItems.BLACK_TEA.get(),
                        Component.translatable("advancements.toothless.title"),
                        Component.translatable("advancements.toothless.description"),
                        new ResourceLocation(BG_TEXTURE),
                        FrameType.CHALLENGE, true, true, false)
                .addCriterion("b", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.BLACK_TEA.get()))
                .addCriterion("c", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.CRIMSON_TEA.get()))
                .addCriterion("g", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.GILDED_TEA.get()))
                .addCriterion("h", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.HONEY_TEA.get()))
                .addCriterion("s", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.SALT_TEA.get()))
                .addCriterion("sp", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.SPICED_TEA.get()))
                .addCriterion("cr", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.CRIMSON_TEA.get()))
                .addCriterion("ts", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.TEA_OF_THE_SEA.get()))
                .save(advConsumer, SuchADelight.MODID + ":toothless");
        // Good Bean: get all uses of beans
        Advancement good_bean = Advancement.Builder.advancement()
                .parent(keg)
                .display(SADItems.BEANS_SACK.get(),
                        Component.translatable("advancements.good_bean.title"),
                        Component.translatable("advancements.good_bean.description"),
                        new ResourceLocation(BG_TEXTURE),
                        FrameType.TASK, true, true, false)
                    .addCriterion("bake", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.BAKED_BEANS.get()))
                    .addCriterion("chic", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.CHICKPEA_CAKES.get()))
                    .addCriterion("chil", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.CHILI.get()))
                    .addCriterion("coff", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.COFFEE.get()))
                    .addCriterion("ench", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.ENCHILADAS_BLOCK.get()))
                    .addCriterion("fala", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.FALAFEL.get()))
                    .addCriterion("fcdb", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.FRIED_CHICKEN_DINNER_BLOCK.get()))
                    .addCriterion("humm", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.HUMMUS.get()))
                    .addCriterion("mine", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.MINESTRONE_SOUP.get()))
                    .addCriterion("natt", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.NATTO.get()))
                    .addCriterion("pump", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.PUMPKIN_BEAN_SOUP.get()))
                    .addCriterion("thbs", InventoryChangeTrigger.TriggerInstance.hasItems(SADItems.THREE_BEAN_SOUP.get())
                )
                .save(advConsumer, SuchADelight.MODID + ":good_bean");
        // A Feast For Cerberus: Eat all the new meals
        Advancement cerberus_feast = Advancement.Builder.advancement()
                .parent(good_bean)
                .display(SADItems.FRIED_CHICKEN_DINNER_PLATE.get(),
                        Component.translatable("advancements.cerberus_feast.title"),
                        Component.translatable("advancements.cerberus_feast.description"),
                        new ResourceLocation(BG_TEXTURE),
                        FrameType.CHALLENGE, true, true, false)
                .addCriterion("hq", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.KIMCHI.get()))
                .addCriterion("hw", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.PICKLED_CORN.get()))
                .addCriterion("he", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.CENTURY_EGG.get()))
                .addCriterion("hr", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.CHILI.get()))
                .addCriterion("ht", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.CORN_PUDDING.get()))
                .addCriterion("ha", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.EGGPLANT_BOLOGNESE.get()))
                .addCriterion("hs", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.EGGPLANT_PARMESAN.get()))
                .addCriterion("hd", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.PEPPER_STEAK.get()))
                .addCriterion("hf", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.TABBOULEH.get()))
                .addCriterion("hg", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.THREE_BEAN_SOUP.get()))
                .addCriterion("hz", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.FRIED_CHICKEN_DINNER_PLATE.get()))
                .addCriterion("hx", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.SALMON_EN_CROUTE_PLATE.get()))
                .addCriterion("hc", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.OLIVE_TAPENADE.get()))
                .addCriterion("hv", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.SLOPPY_JOE.get()))
                .addCriterion("hb", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.QUICHE.get()))
                .addCriterion("hy", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.FALAFEL.get()))
                .addCriterion("hu", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.PINEAPPLE_CURRY_RICE_SERVING.get()))
                .addCriterion("hi", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.ENCHILADA.get()))
                .addCriterion("ho", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.STUFFED_PEPPERS.get()))
                .addCriterion("hp", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.EGGPLANT_LASAGNA.get()))
                .addCriterion("hl", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.SCHOOL_LUNCH.get()))
                .addCriterion("hk", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.PIZZA_TOWER_TAKE.get()))
                .addCriterion("hj", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.CINNAMON_ROLL.get()))
                .addCriterion("hh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.COFFEE_CAKE.get()))
                .addCriterion("hn", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.FRUIT_TART.get()))
                .addCriterion("hm", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.EGG_SALAD.get()))
                .addCriterion("h1", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.HUMMUS.get()))
                .addCriterion("h2", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.MOUSSAKA.get()))
                .addCriterion("h3", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.PASTA_SALAD.get()))
                .addCriterion("h4", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.SUMMER_SALAD.get()))
                .addCriterion("h5", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.CHEESECAKE_EMPANADAS.get()))
                .addCriterion("h6", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.CHICKPEA_CAKES.get()))
                .addCriterion("h7", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.FRENCH_TOAST.get()))
                .addCriterion("h8", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.CHEESE_BALLS.get()))
                .addCriterion("h9", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.AUTUMN_ROLLS.get()))
                .addCriterion("h0", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.TEA_SANDWICHES.get()))
                .addCriterion("ah", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.BEEF_TACO.get()))
                .addCriterion("sh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.CORNBREAD.get()))
                .addCriterion("dh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.EGGPLANT_BURGER.get()))
                .addCriterion("fh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.ELOTES.get()))
                .addCriterion("gh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.FAJITAS.get()))
                .addCriterion("zh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.FISH_TACO.get()))
                .addCriterion("xh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.GYROS.get()))
                .addCriterion("ch", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.HOT_DOG.get()))
                .addCriterion("vh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.MUFFULETTA.get()))
                .addCriterion("bh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.PBNJ.get()))
                .addCriterion("qh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.PEPPER_POPPER.get()))
                .addCriterion("wh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.PINEAPPLE_CHICKEN_SKEWER.get()))
                .addCriterion("eh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.SUPREME_BURGER.get()))
                .addCriterion("rh", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.PICKLE_CHIPS.get()))
                .addCriterion("0h", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.PIZZA_SLICE.get()))
                .addCriterion("4h", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.CORN_CHOWDER.get()))
                .addCriterion("5h", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.MINESTRONE_SOUP.get()))
                .addCriterion("9h", ConsumeItemTrigger.TriggerInstance.usedItem(SADItems.PUMPKIN_BEAN_SOUP.get()))
                .save(advConsumer, SuchADelight.MODID + ":cerberus_feast");
    }
}
