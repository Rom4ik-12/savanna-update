package savannaupdate.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import savannaupdate.SavannaUpdate;

public class OstrichSaddleLayer extends RenderLayer<OstrichRenderState, OstrichModel> {
    private static final Identifier TEXTURE = SavannaUpdate.id("textures/entity/ostrich_saddle.png");

    public OstrichSaddleLayer(RenderLayerParent<OstrichRenderState, OstrichModel> parent) {
        super(parent);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int packedLight, OstrichRenderState state, float yaw, float pitch) {
        if (state.saddled) {
            renderColoredCutoutModel(this.getParentModel(), TEXTURE, poseStack, collector, packedLight, state, -1, OverlayTexture.pack(0.0f, state.hasRedOverlay));
        }
    }
}
