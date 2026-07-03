package savannaupdate.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import savannaupdate.SavannaUpdate;
import savannaupdate.entity.OstrichEntity;

public class OstrichRenderer extends MobRenderer<OstrichEntity, OstrichRenderState, OstrichModel> {
    private static final Identifier TEXTURE = SavannaUpdate.id("textures/entity/ostrich.png");

    public OstrichRenderer(EntityRendererProvider.Context context) {
        super(context, new OstrichModel(context.bakeLayer(SavannaUpdateClient.OSTRICH_LAYER)), 0.7f);
        this.addLayer(new OstrichSaddleLayer(this));
    }

    @Override
    public Identifier getTextureLocation(OstrichRenderState state) {
        return TEXTURE;
    }

    @Override
    public OstrichRenderState createRenderState() {
        return new OstrichRenderState();
    }

    @Override
    public void extractRenderState(OstrichEntity entity, OstrichRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.saddled = entity.isSaddled();
        state.chested = entity.isChested();
        if (entity.getControllingPassenger() instanceof net.minecraft.world.entity.player.Player player) {
            state.forwardSpeed = player.zza;
        } else {
            state.forwardSpeed = 0.0f;
        }
    }
}
