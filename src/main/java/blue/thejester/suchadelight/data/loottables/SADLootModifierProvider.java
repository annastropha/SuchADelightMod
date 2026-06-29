package blue.thejester.suchadelight.data.loottables;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.registry.SADItems;
import com.teamabnormals.blueprint.common.loot.modification.LootModifierProvider;
import com.teamabnormals.blueprint.common.loot.modification.modifiers.LootPoolEntriesModifier;
import com.teamabnormals.blueprint.common.loot.modification.modifiers.LootPoolsModifier;
import net.minecraft.data.DataGenerator;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class SADLootModifierProvider extends LootModifierProvider {
    public SADLootModifierProvider(DataGenerator dataGenerator) {
        super(dataGenerator, SuchADelight.MODID);
    }

    @Override
    protected void registerEntries() {
        //Ancient seeds in Ancient Cities
        LootPool ancientSeedPool = LootPool.lootPool()
                .name(SuchADelight.MODID + ":ancient_seeds")
                .setRolls(BinomialDistributionGenerator.binomial(2, 0.5f))
                .add(LootItem.lootTableItem(SADItems.ANCIENT_SEED.get()))
                .build();
        this.entry("add_ancient_seed")
                .selects(BuiltInLootTables.ANCIENT_CITY, BuiltInLootTables.ANCIENT_CITY_ICE_BOX)
                .addModifier(new LootPoolsModifier(List.of(ancientSeedPool), false));

        //Tea from Piglins
        this.entry(BuiltInLootTables.PIGLIN_BARTERING.getPath())
                .selects(BuiltInLootTables.PIGLIN_BARTERING)
                .addModifier(new LootPoolEntriesModifier(
                        false,
                        0,
                        LootItem.lootTableItem(SADItems.TEA_LEAVES.get()).apply(SetItemCountFunction.setCount(UniformGenerator.between(2,4))).setWeight(15).build()
                ));

        //Corn, peanut, cinnamon sticks in Desert houses
        LootPool desertHouse = LootPool.lootPool()
                .name(SuchADelight.MODID + ":sad_desert_house")
                .setRolls(BinomialDistributionGenerator.binomial(2, 0.5f))
                .add(item(SADItems.CORN, 2,4, 7))
                .add(item(SADItems.CORN_KERNELS, 2,8, 7))
                .add(item(SADItems.PEANUT, 2,4, 10))
                .add(item(SADItems.CINNAMON, 4,6, 4))
                .build();
        this.entry("add_desert_house_loot")
                .selects(BuiltInLootTables.VILLAGE_DESERT_HOUSE)
                .addModifier(new LootPoolsModifier(List.of(desertHouse), false));

        //Corn+kernels and Eggplant+seeds in Savanna houses
        LootPool savannaHouse = LootPool.lootPool()
                .name(SuchADelight.MODID + ":sad_savanna_house")
                .setRolls(BinomialDistributionGenerator.binomial(2, 0.5f))
                .add(item(SADItems.CORN, 2, 4, 5))
                .add(item(SADItems.CORN_KERNELS, 5,16, 8))
                .add(item(SADItems.EGGPLANT, 2,4, 10))
                .add(item(SADItems.EGGPLANT_SEEDS, 4,6, 5))
                .build();
        this.entry("add_savanna_house_loot")
                .selects(BuiltInLootTables.VILLAGE_SAVANNA_HOUSE)
                .addModifier(new LootPoolsModifier(List.of(savannaHouse), false));

        //Cukes, Beans in Plains houses
        LootPool plainsHouse = LootPool.lootPool()
                .name(SuchADelight.MODID + ":sad_plains_house")
                .setRolls(BinomialDistributionGenerator.binomial(2, 0.5f))
                .add(item(SADItems.CUCUMBER, 2, 4, 6))
                .add(item(SADItems.CUCUMBER_SEEDS, 5,7, 4))
                .add(item(SADItems.BEANS, 2,4, 10))
                .build();
        this.entry("add_plains_house_loot")
                .selects(BuiltInLootTables.VILLAGE_PLAINS_HOUSE)
                .addModifier(new LootPoolsModifier(List.of(plainsHouse), false));

        //Peppers in Taiga houses
        LootPool taigaHouse = LootPool.lootPool()
                .name(SuchADelight.MODID + ":sad_taiga_house")
                .setRolls(BinomialDistributionGenerator.binomial(2, 0.5f))
                .add(item(SADItems.PEPPER, 2, 4, 6))
                .add(item(SADItems.PEPPER_SEEDS, 5,10, 4))
                .build();
        this.entry("add_taiga_house_loot")
                .selects(BuiltInLootTables.VILLAGE_TAIGA_HOUSE)
                .addModifier(new LootPoolsModifier(List.of(taigaHouse), false));

        //Corn, peanut, cinnamon, eggplant, cukes, beans, peppers from shipwrecks
        LootPool shipwreck = LootPool.lootPool()
                .name(SuchADelight.MODID + ":sad_ship")
                .setRolls(BinomialDistributionGenerator.binomial(3, 0.5f))
                .add(item(SADItems.CORN, 2,4, 7))
                .add(item(SADItems.CORN_KERNELS, 2,8, 7))
                .add(item(SADItems.PEANUT, 2,4, 10))
                .add(item(SADItems.CINNAMON, 4,6, 12))
                .add(item(SADItems.CINNAMON_SAPLING, 4,6, 1))
                .add(item(SADItems.EGGPLANT, 2,4, 10))
                .add(item(SADItems.EGGPLANT_SEEDS, 4,6, 5))
                .add(item(SADItems.CUCUMBER, 2, 4, 6))
                .add(item(SADItems.CUCUMBER_SEEDS, 5,7, 4))
                .add(item(SADItems.BEANS, 2,4, 10))
                .add(item(SADItems.PEPPER, 2, 4, 6))
                .add(item(SADItems.PEPPER_SEEDS, 5,10, 4))
                .build();
        this.entry("add_shipwreck_supply_loot")
                .selects(BuiltInLootTables.SHIPWRECK_SUPPLY)
                .addModifier(new LootPoolsModifier(List.of(shipwreck), false));

        //Olives in nether fortress
        LootPool netherbridge = LootPool.lootPool()
                .name(SuchADelight.MODID + ":sad_fortress")
                .setRolls(BinomialDistributionGenerator.binomial(1, 0.2f))
                .add(item(SADItems.OLIVES, 5,10, 1))
                .build();
        this.entry("add_nether_bridge_loot")
                .selects(BuiltInLootTables.NETHER_BRIDGE)
                .addModifier(new LootPoolsModifier(List.of(netherbridge), false));

        //Cinnamon in jungle temples
        LootPool jungleTemple = LootPool.lootPool()
                .name(SuchADelight.MODID + ":sad_jungle")
                .setRolls(BinomialDistributionGenerator.binomial(1, 0.2f))
                .add(item(SADItems.CINNAMON_SAPLING, 5,10, 1))
                .add(item(SADItems.CINNAMON, 5,10, 10))
                .build();
        this.entry("add_jungle_temple_loot")
                .selects(BuiltInLootTables.JUNGLE_TEMPLE)
                .addModifier(new LootPoolsModifier(List.of(jungleTemple), false));

        //Peppers in desert temples
        LootPool desertTemple = LootPool.lootPool()
                .name(SuchADelight.MODID + ":sad_desert_temple")
                .setRolls(BinomialDistributionGenerator.binomial(1, 0.2f))
                .add(item(SADItems.PEPPER, 5,10, 1))
                .add(item(SADItems.PEPPER_SEEDS, 5,10, 1))
                .build();
        this.entry("add_desert_temple_loot")
                .selects(BuiltInLootTables.DESERT_PYRAMID)
                .addModifier(new LootPoolsModifier(List.of(desertTemple), false));

        //Beans in dungeons
        //ultra rare ancient seed from dungeons
        LootPool donjon = LootPool.lootPool()
                .name(SuchADelight.MODID + ":sad_dungeon")
                .setRolls(BinomialDistributionGenerator.binomial(1, 0.3f))
                .add(item(SADItems.BEANS, 5,10, 350))
                .add(item(SADItems.ANCIENT_SEED, 1,2, 1))
                .build();
        this.entry("add_dungeon_loot")
                .selects(BuiltInLootTables.SIMPLE_DUNGEON)
                .addModifier(new LootPoolsModifier(List.of(donjon), false));

        //Pineapple, Lava Lily in ruined portal
        LootPool portal = LootPool.lootPool()
                .name(SuchADelight.MODID + ":sad_portal")
                .setRolls(BinomialDistributionGenerator.binomial(1, 0.3f))
                .add(item(SADItems.PINEAPPLE, 2,4, 1))
                .add(item(SADItems.LAVA_PAD, 3,7, 5))
                .build();
        this.entry("add_portal_loot")
                .selects(BuiltInLootTables.RUINED_PORTAL)
                .addModifier(new LootPoolsModifier(List.of(portal), false));
    }

    private LootPoolEntryContainer.Builder<?> item(RegistryObject<Item> regItem, int min, int max, int weight) {
        return LootItem.lootTableItem(regItem.get()).apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max))).setWeight(weight);
    }
}
