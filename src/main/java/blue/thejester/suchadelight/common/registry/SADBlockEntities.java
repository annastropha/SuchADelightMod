package blue.thejester.suchadelight.common.registry;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.blocks.keg.KegBlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class SADBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, SuchADelight.MODID);

    public static final RegistryObject<BlockEntityType<KegBlockEntity>> KEG_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("keg", () -> BlockEntityType.Builder.of(KegBlockEntity::new, SADBlocks.KEG.get()).build(null));
}
