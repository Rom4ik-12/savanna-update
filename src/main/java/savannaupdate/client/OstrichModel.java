package savannaupdate.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class OstrichModel extends EntityModel<OstrichRenderState> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart leftWing;
    private final ModelPart rightWing;
    private final ModelPart leftChest;
    private final ModelPart rightChest;

    public OstrichModel(ModelPart root) {
        super(root);
        this.root = root.getChild("root");
        this.head = this.root.getChild("head");
        this.leftLeg = this.root.getChild("left_leg");
        this.rightLeg = this.root.getChild("right_leg");
        this.leftWing = this.root.getChild("left_wing");
        this.rightWing = this.root.getChild("right_wing");
        this.leftChest = this.root.getChild("leftChest");
        this.rightChest = this.root.getChild("rightChest");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("root", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.5f, -8.0f, -6.0f, 7.0f, 8.0f, 12.0f, new CubeDeformation(0.0f)),
                PartPose.offset(0.0f, 14.0f, 0.0f));

        body.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 20).addBox(-1.5f, -10.0f, -1.5f, 3.0f, 10.0f, 3.0f, new CubeDeformation(0.0f))
                        .texOffs(12, 20).addBox(-1.0f, -9.5f, -3.5f, 2.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)),
                PartPose.offset(0.0f, -7.0f, -5.0f));

        body.addOrReplaceChild("left_leg", CubeListBuilder.create()
                        .texOffs(36, 0).addBox(-1.0f, 0.0f, -1.0f, 2.0f, 10.0f, 2.0f, new CubeDeformation(0.0f)),
                PartPose.offset(-2.0f, 0.0f, 2.0f));

        body.addOrReplaceChild("right_leg", CubeListBuilder.create()
                        .texOffs(36, 0).addBox(-1.0f, 0.0f, -1.0f, 2.0f, 10.0f, 2.0f, new CubeDeformation(0.0f)),
                PartPose.offset(2.0f, 0.0f, 2.0f));

        body.addOrReplaceChild("left_wing", CubeListBuilder.create()
                        .texOffs(44, 0).addBox(0.0f, -2.0f, -1.0f, 1.0f, 6.0f, 8.0f, new CubeDeformation(0.0f)),
                PartPose.offset(3.5f, -5.0f, -3.0f));

        body.addOrReplaceChild("right_wing", CubeListBuilder.create()
                        .texOffs(44, 0).addBox(-1.0f, -2.0f, -1.0f, 1.0f, 6.0f, 8.0f, new CubeDeformation(0.0f)),
                PartPose.offset(-3.5f, -5.0f, -3.0f));

        PartDefinition leftChest = body.addOrReplaceChild("leftChest", CubeListBuilder.create().texOffs(64, 0).addBox(1.0f, 0.0f, 0.0f, 4.0f, 5.0f, 8.0f), PartPose.offset(3.5f, -7.0f, -4.0f));
        PartDefinition rightChest = body.addOrReplaceChild("rightChest", CubeListBuilder.create().texOffs(64, 0).addBox(-5.0f, 0.0f, 0.0f, 4.0f, 5.0f, 8.0f), PartPose.offset(-3.5f, -7.0f, -4.0f));

        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(OstrichRenderState state) {
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
        float forwardTilt = 0.0f;
        if (state.forwardSpeed > 0.0f) {
            forwardTilt = state.forwardSpeed * state.walkAnimationSpeed * 0.65f;
        }
        this.head.xRot = state.xRot * Mth.DEG_TO_RAD + 0.15f + forwardTilt;

        this.leftLeg.xRot = Mth.cos(state.walkAnimationPos * 0.6662f) * 1.4f * state.walkAnimationSpeed;
        this.rightLeg.xRot = Mth.cos(state.walkAnimationPos * 0.6662f + Mth.PI) * 1.4f * state.walkAnimationSpeed;
        if (state.chested) {
            this.leftWing.zRot = 0.0f;
            this.rightWing.zRot = 0.0f;
        } else {
            this.leftWing.zRot = Mth.cos(state.ageInTicks * 0.4f) * 0.25f;
            this.rightWing.zRot = -Mth.cos(state.ageInTicks * 0.4f) * 0.25f;
        }

        this.leftChest.visible = state.chested;
        this.rightChest.visible = state.chested;
    }
}
