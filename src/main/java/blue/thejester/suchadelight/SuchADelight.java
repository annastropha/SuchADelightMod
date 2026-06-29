package blue.thejester.suchadelight;

import blue.thejester.suchadelight.common.blocks.keg.KegRenderer;
import blue.thejester.suchadelight.common.network.SADMessages;
import blue.thejester.suchadelight.common.registry.*;
import blue.thejester.suchadelight.common.world.SADWildCropGeneration;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

@Mod(SuchADelight.MODID)
public class SuchADelight
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "suchadelight";
    public static final CreativeModeTab CREATIVE_TAB = new CreativeModeTab(MODID) {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(SADItems.EGGPLANT.get());
        }
    };
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public SuchADelight()
    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register the Deferred Register to the mod event bus so blocks get registered
        SADBlocks.BLOCKS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        SADItems.ITEMS.register(modEventBus);

        SADBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);

        SADLoot.GLOBAL_LOOT_MODIFIERS.register(modEventBus);

        SADFeatures.FEATURES.register(modEventBus);
        SADWildCropGeneration.CONFIGURED_FEATURES.register(modEventBus);
        SADWildCropGeneration.PLACED_FEATURES.register(modEventBus);

        SADRecipeTypes.RECIPE_TYPES.register(modEventBus);
        SADRecipeSerializers.RECIPE_SERIALIZERS.register(modEventBus);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    private void commonSetup(final FMLCommonSetupEvent event)
    {
        SADMessages.register();

        event.enqueueWork(() -> {
            registerCompostables();
        });
    }

    private void registerCompostables() {
        ComposterBlock.COMPOSTABLES.put(SADItems.BEANS.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(SADItems.CINNAMON.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(SADItems.CORN.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(SADItems.CUCUMBER.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(SADItems.EGGPLANT.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(SADItems.OLIVES.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(SADItems.PEANUT.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(SADItems.PEPPER.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(SADItems.PINEAPPLE.get(), 0.85F);
        ComposterBlock.COMPOSTABLES.put(SADItems.TEA_LEAVES.get(), 0.5F);
        ComposterBlock.COMPOSTABLES.put(SADItems.MYSTIC_FRUIT_BLUE.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.MYSTIC_FRUIT_BLACK.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.MYSTIC_FRUIT_RED.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.MYSTIC_FRUIT_GOLD.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.MYSTIC_FRUIT_WHITE.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.EGGPLANT_CRATE.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.CORN_CRATE.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.PEPPER_CRATE.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.CUCUMBER_CRATE.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.PINEAPPLE_CRATE.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.OLIVES_CASK.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.BEANS_SACK.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.CINNAMON_SACK.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.TEA_SACK.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.PEANUT_SACK.get(), 1F);
        ComposterBlock.COMPOSTABLES.put(SADItems.WILD_EGGPLANT.get(), 0.5F);
        ComposterBlock.COMPOSTABLES.put(SADItems.WILD_CUCUMBER.get(), 0.5F);
        ComposterBlock.COMPOSTABLES.put(SADItems.WILD_PEPPERS.get(), 0.5F);
        ComposterBlock.COMPOSTABLES.put(SADItems.WILD_PEANUT.get(), 0.5F);
        ComposterBlock.COMPOSTABLES.put(SADItems.WILD_PINEAPPLE.get(), 0.5F);
        ComposterBlock.COMPOSTABLES.put(SADItems.EGGPLANT_SEEDS.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(SADItems.CUCUMBER_SEEDS.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(SADItems.CORN_KERNELS.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(SADItems.PEPPER_SEEDS.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(SADItems.PINEAPPLE_HUSK.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(SADItems.CINNAMON_SAPLING.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(SADItems.LAVA_PAD.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(SADItems.PINEAPPLE_SLICES.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(SADItems.CHOPPED_CUCUMBER.get(), 0.3F);
    }


}
