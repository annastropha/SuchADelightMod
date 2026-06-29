package blue.thejester.suchadelight.common;


import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.registry.SADItems;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.BasicItemListing;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.event.village.WandererTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

import static vectorwing.farmersdelight.common.event.VillagerEvents.emeraldForItemsTrade;
import static vectorwing.farmersdelight.common.event.VillagerEvents.itemForEmeraldTrade;

@Mod.EventBusSubscriber(modid = SuchADelight.MODID)
public class SADTrades
{
    @SubscribeEvent
    public static void onVillagerTrades(VillagerTradesEvent event) {

        Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();
        VillagerProfession profession = event.getType();
        if (profession == null) return;
        if (profession == VillagerProfession.FARMER) {
            trades.get(1).add(emeraldForItemsTrade(20, 16, 2, SADItems.BEANS.get()));
            trades.get(1).add(emeraldForItemsTrade(20, 16, 2, SADItems.CORN.get()));
            trades.get(1).add(emeraldForItemsTrade(20, 16, 2, SADItems.CUCUMBER.get()));
            trades.get(1).add(emeraldForItemsTrade(20, 16, 2, SADItems.PEPPER.get()));
            trades.get(2).add(emeraldForItemsTrade(20, 16, 4, SADItems.PEANUT.get()));
            trades.get(2).add(emeraldForItemsTrade(20, 16, 4, SADItems.EGGPLANT.get()));
            trades.get(2).add(emeraldForItemsTrade(10, 16, 4, SADItems.CINNAMON.get()));
            trades.get(3).add(emeraldForItemsTrade(20, 16, 6, SADItems.OLIVES.get()));
            trades.get(3).add(emeraldForItemsTrade(12, 16, 6, SADItems.PINEAPPLE.get()));
            trades.get(3).add(emeraldForItemsTrade(20, 16, 6, SADItems.TEA_LEAVES.get()));
            trades.get(5).add(emeraldsForItemsTrade(1, 8, 15, 5, SADItems.MYSTIC_FRUIT_BLUE.get()));
            trades.get(5).add(emeraldsForItemsTrade(1, 8, 15, 5, SADItems.MYSTIC_FRUIT_BLACK.get()));
            trades.get(5).add(emeraldsForItemsTrade(1, 8, 15, 5, SADItems.MYSTIC_FRUIT_RED.get()));
            trades.get(5).add(emeraldsForItemsTrade(1, 8, 15, 5, SADItems.MYSTIC_FRUIT_WHITE.get()));
            trades.get(5).add(emeraldsForItemsTrade(1, 8, 15, 5, SADItems.MYSTIC_FRUIT_GOLD.get()));
        }
    }

    @SubscribeEvent
    public static void onWandererTrades(WandererTradesEvent event) {
        List<VillagerTrades.ItemListing> trades = event.getGenericTrades();
        trades.add(itemForEmeraldsTrade(2, 12, 2, SADItems.BEANS.get()));
        trades.add(itemForEmeraldsTrade(1, 5, 1, SADItems.CORN_KERNELS.get()));
        trades.add(itemForEmeraldsTrade(1, 5, 1, SADItems.CUCUMBER_SEEDS.get()));
        trades.add(itemForEmeraldsTrade(5, 12, 2, SADItems.PEPPER_SEEDS.get()));
        trades.add(itemForEmeraldsTrade(5, 12, 2, SADItems.PEANUT.get()));
        trades.add(itemForEmeraldsTrade(5, 12, 2, SADItems.EGGPLANT_SEEDS.get()));
        trades.add(itemForEmeraldsTrade(5, 16, 4, SADItems.CINNAMON_SAPLING.get()));
    }

    public static BasicItemListing emeraldForItemsTrade(int count, int maxTrades, int xp, ItemLike item) {
        return new BasicItemListing(new ItemStack(item, count), new ItemStack(Items.EMERALD), maxTrades, xp, 0.05F);
    }

    public static BasicItemListing emeraldsForItemsTrade(int count, int maxTrades, int xp, int emeralds, ItemLike item) {
        return new BasicItemListing(new ItemStack(item, count), new ItemStack(Items.EMERALD, emeralds), maxTrades, xp, 0.05F);
    }

    public static BasicItemListing itemForEmeraldsTrade(int maxTrades, int xp, int emeralds, ItemLike item) {
        return new BasicItemListing(emeralds, new ItemStack(item), maxTrades, xp, 0.05F);
    }
}