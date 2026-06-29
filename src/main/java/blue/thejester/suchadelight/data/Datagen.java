package blue.thejester.suchadelight.data;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.data.advancements.Advancements;
import blue.thejester.suchadelight.data.loottables.LootTables;
import blue.thejester.suchadelight.data.loottables.SADLootModifierProvider;
import blue.thejester.suchadelight.data.models.BlockStates;
import blue.thejester.suchadelight.data.models.Items;
import blue.thejester.suchadelight.data.recipes.Recipes;
import blue.thejester.suchadelight.data.tags.BlockTags;
import blue.thejester.suchadelight.data.tags.ItemTags;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.tags.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.data.event.GatherDataEvent;

@SuppressWarnings("unused")
@Mod.EventBusSubscriber(modid = SuchADelight.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Datagen
{
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        ExistingFileHelper helper = event.getExistingFileHelper();

        BlockStates blockStates = new BlockStates(generator, helper);
        generator.addProvider(event.includeClient(), blockStates);
        generator.addProvider(event.includeClient(), new Items(generator, blockStates.models().existingFileHelper));

        generator.addProvider(event.includeServer(), new LootTables(generator));
        BlockTagsProvider bTags = new BlockTags(generator, helper);
        generator.addProvider(event.includeServer(), bTags);
        generator.addProvider(event.includeServer(), new ItemTags(generator, bTags, helper));

        generator.addProvider(event.includeServer(), new Recipes(generator));

        generator.addProvider(event.includeServer(), new SADLootModifierProvider(generator));

        generator.addProvider(event.includeServer(), new Advancements(generator, helper));
    }
}
