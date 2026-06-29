package blue.thejester.suchadelight.common.items.drinks;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.DrinkableItem;

import java.util.function.Supplier;

public class GenericEffectTea extends DrinkableItem {

    private Supplier<MobEffectInstance> effSupplier;

    public GenericEffectTea(Properties properties, Supplier<MobEffectInstance> effSupplier) {
        super(properties, false);
        this.effSupplier = effSupplier;
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        if ( ! level.isClientSide ) {
            consumer.addEffect(effSupplier.get());
        }
    }
}
