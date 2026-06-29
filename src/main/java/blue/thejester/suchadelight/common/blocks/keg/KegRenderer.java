package blue.thejester.suchadelight.common.blocks.keg;

import blue.thejester.suchadelight.common.registry.SADBlocks;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class KegRenderer implements BlockEntityRenderer<KegBlockEntity> {
    public KegRenderer(BlockEntityRendererProvider.Context ctx) {

    }

    static final float offset = 0.3f;
    static final float offset2 = 0.1f;
    static final int angleTilt = 25;
    static final int angleOff = 8;
    static final float scale = 0.4f;
    private static final Vector3f[] faces = new Vector3f[]{
            new Vector3f(offset2,offset,0),
            new Vector3f(-offset,offset2,0),
            new Vector3f(-offset2,-offset, 0),
            new Vector3f(offset,-offset2,0)};

    @Override
    public void render(KegBlockEntity pBlockEntity, float pPartialTick, PoseStack pPoseStack,
                       MultiBufferSource pBufferSource, int pPackedLight, int pPackedOverlay) {
        if ( isClosed(pBlockEntity) ) return;
        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        List<ItemStack> ingredients = pBlockEntity.getIngredients();
        ItemStack result = pBlockEntity.getMeal();
        pPoseStack.pushPose();
        pPoseStack.translate(0.5f, 0.24f, 0.5f);
        pPoseStack.scale(scale, scale, scale);
        pPoseStack.mulPose(Vector3f.XP.rotationDegrees(90));

        switch (pBlockEntity.getBlockState().getValue(KegBlock.FACING)) {
            case NORTH -> pPoseStack.mulPose(Vector3f.ZP.rotationDegrees(0));
            case EAST -> pPoseStack.mulPose(Vector3f.ZP.rotationDegrees(90));
            case SOUTH -> pPoseStack.mulPose(Vector3f.ZP.rotationDegrees(180));
            case WEST -> pPoseStack.mulPose(Vector3f.ZP.rotationDegrees(270));
        }

        for (int i = 0; i < ingredients.size(); i++) {
                pPoseStack.pushPose();
                pPoseStack.translate(faces[i].x(), faces[i].y(), -0.2f*i);
                pPoseStack.mulPose(Vector3f.ZP.rotationDegrees(90*i));
                pPoseStack.mulPose(Vector3f.XN.rotationDegrees(angleTilt));
                pPoseStack.mulPose(Vector3f.YP.rotationDegrees(angleOff));
                renderItemStack(pBlockEntity, pPoseStack, pBufferSource, itemRenderer, ingredients.get(i));
                pPoseStack.popPose();
            }
        if(!result.isEmpty()) {
            pPoseStack.scale(1.5f,1.5f,1.5f);
                    renderItemStack(pBlockEntity, pPoseStack, pBufferSource, itemRenderer, result);
        }
        pPoseStack.popPose();
    }

    private boolean isClosed(KegBlockEntity pBlockEntity) {
        Level level = pBlockEntity.getLevel();
        BlockPos pos = pBlockEntity.getBlockPos();
        if (level == null) return true;
        BlockState state = level.getBlockState(pos);
        if ( ! state.is(SADBlocks.KEG.get())) return true;
        return ! state.getValue(KegBlock.OPEN);
    }

    private void renderItemStack(KegBlockEntity pBlockEntity, PoseStack pPoseStack, MultiBufferSource pBufferSource, ItemRenderer itemRenderer, ItemStack it) {
        itemRenderer.renderStatic(it, ItemTransforms.TransformType.GUI, getLightLevel(pBlockEntity.getLevel(),
                        pBlockEntity.getBlockPos()),
                OverlayTexture.NO_OVERLAY, pPoseStack, pBufferSource, 1);
    }

    private int getLightLevel(Level level, BlockPos pos) {
        int bLight = level.getBrightness(LightLayer.BLOCK, pos);
        int sLight = level.getBrightness(LightLayer.SKY, pos);
        return LightTexture.pack(bLight, sLight);
    }
}
