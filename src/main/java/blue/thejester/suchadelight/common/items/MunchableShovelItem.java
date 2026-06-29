package blue.thejester.suchadelight.common.items;

import blue.thejester.suchadelight.common.registry.SADTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class MunchableShovelItem extends DiggerItem {
    public MunchableShovelItem(float p_204108_, float p_204109_, Tier p_204110_, Properties p_204112_) {
        super(p_204108_, p_204109_, p_204110_, SADTags.MINEABLE_WITH_HOVEL, p_204112_);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity entity) {
        if (isEdible()) {
            entity.eat(world, stack.copy());
            if (stack.isDamaged()) {
                stack.setDamageValue(stack.getDamageValue()-1);
            }
        }
        return stack;
    }
}
