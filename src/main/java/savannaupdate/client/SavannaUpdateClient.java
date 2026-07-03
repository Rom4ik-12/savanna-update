package savannaupdate.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import savannaupdate.ModEntities;
import savannaupdate.SavannaUpdate;

public class SavannaUpdateClient implements ClientModInitializer {
    public static final ModelLayerLocation OSTRICH_LAYER = new ModelLayerLocation(SavannaUpdate.id("ostrich"), "main");
    public static final ModelLayerLocation ANTELOPE_LAYER = new ModelLayerLocation(SavannaUpdate.id("antelope"), "main");

    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.OSTRICH, OstrichRenderer::new);
        EntityRendererRegistry.register(ModEntities.ANTELOPE, AntelopeRenderer::new);
        EntityRendererRegistry.register(ModEntities.NOMAD, NomadRenderer::new);

        ModelLayerRegistry.registerModelLayer(OSTRICH_LAYER, OstrichModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(ANTELOPE_LAYER, AntelopeModel::createBodyLayer);
    }
}
