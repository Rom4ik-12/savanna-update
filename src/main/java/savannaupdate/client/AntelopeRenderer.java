package savannaupdate.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import savannaupdate.SavannaUpdate;
import savannaupdate.entity.AntelopeEntity;

public class AntelopeRenderer extends MobRenderer<AntelopeEntity, AntelopeRenderState, AntelopeModel> {
    private static final Identifier TEXTURE = SavannaUpdate.id("textures/entity/antelope.png");

    public AntelopeRenderer(EntityRendererProvider.Context context) {
        super(context, new AntelopeModel(context.bakeLayer(SavannaUpdateClient.ANTELOPE_LAYER)), 0.6f);
    }

    @Override
    public Identifier getTextureLocation(AntelopeRenderState state) {
        return TEXTURE;
    }

    @Override
    public AntelopeRenderState createRenderState() {
        return new AntelopeRenderState();
    }

    @Override
    public void extractRenderState(AntelopeEntity entity, AntelopeRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.onGround = entity.onGround();
    }
}
