package savannaupdate.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.WanderingTraderRenderer;
import net.minecraft.resources.Identifier;
import savannaupdate.SavannaUpdate;
import savannaupdate.entity.NomadEntity;

public class NomadRenderer extends WanderingTraderRenderer {
    private static final Identifier NOMAD_TEXTURE = SavannaUpdate.id("textures/entity/nomad.png");

    public NomadRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    public Identifier getTextureLocation(net.minecraft.world.entity.npc.wanderingtrader.WanderingTrader entity) {
        return NOMAD_TEXTURE;
    }
}
