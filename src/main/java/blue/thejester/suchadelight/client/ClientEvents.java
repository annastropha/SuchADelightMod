package blue.thejester.suchadelight.client;

import blue.thejester.suchadelight.SuchADelight;
import blue.thejester.suchadelight.common.blocks.keg.KegRenderer;
import blue.thejester.suchadelight.common.registry.SADBlockEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class ClientEvents {

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = SuchADelight.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void registerRenderers(final EntityRenderersEvent.RegisterRenderers event)
        {
            event.registerBlockEntityRenderer(SADBlockEntities.KEG_BLOCK_ENTITY.get(), KegRenderer::new);
        }
    }
}
