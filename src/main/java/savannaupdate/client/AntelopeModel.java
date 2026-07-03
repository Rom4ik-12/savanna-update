package savannaupdate.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

public class AntelopeModel extends EntityModel<AntelopeRenderState> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart leftHorn;
    private final ModelPart rightHorn;
    private final ModelPart leftFrontLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightHindLeg;

    public AntelopeModel(ModelPart root) {
        super(root);
        this.root = root.getChild("root");
        this.head = this.root.getChild("head");
        this.leftHorn = this.head.getChild("left_horn");
        this.rightHorn = this.head.getChild("right_horn");
        this.leftFrontLeg = this.root.getChild("left_front_leg");
        this.rightFrontLeg = this.root.getChild("right_front_leg");
        this.leftHindLeg = this.root.getChild("left_hind_leg");
        this.rightHindLeg = this.root.getChild("right_hind_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild("root", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.5f, -3.0f, -7.0f, 5.0f, 6.0f, 14.0f, new CubeDeformation(0.0f)),
                PartPose.offset(0.0f, 14.0f, 0.0f));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 20).addBox(-2.0f, -4.0f, -6.0f, 4.0f, 5.0f, 6.0f, new CubeDeformation(0.0f))
                        .texOffs(20, 20).addBox(-1.5f, -1.0f, -8.0f, 3.0f, 2.0f, 2.0f, new CubeDeformation(0.0f)),
                PartPose.offset(0.0f, -1.0f, -7.0f));

        head.addOrReplaceChild("left_horn", CubeListBuilder.create()
                        .texOffs(36, 0).addBox(0.0f, -7.0f, 0.0f, 1.0f, 7.0f, 1.0f, new CubeDeformation(0.0f)),
                PartPose.offset(1.5f, -4.0f, -3.0f));

        head.addOrReplaceChild("right_horn", CubeListBuilder.create()
                        .texOffs(36, 0).addBox(-1.0f, -7.0f, 0.0f, 1.0f, 7.0f, 1.0f, new CubeDeformation(0.0f)),
                PartPose.offset(-1.5f, -4.0f, -3.0f));

        body.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-1.0f, 0.0f, -1.0f, 2.0f, 7.0f, 2.0f, new CubeDeformation(0.0f)),
                PartPose.offset(-1.5f, 3.0f, -5.0f));

        body.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-1.0f, 0.0f, -1.0f, 2.0f, 7.0f, 2.0f, new CubeDeformation(0.0f)),
                PartPose.offset(1.5f, 3.0f, -5.0f));

        body.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-1.0f, 0.0f, -1.0f, 2.0f, 7.0f, 2.0f, new CubeDeformation(0.0f)),
                PartPose.offset(-1.5f, 3.0f, 5.0f));

        body.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
                        .texOffs(40, 0).addBox(-1.0f, 0.0f, -1.0f, 2.0f, 7.0f, 2.0f, new CubeDeformation(0.0f)),
                PartPose.offset(1.5f, 3.0f, 5.0f));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(AntelopeRenderState state) {
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;

        if (!state.onGround) {
            float kickX = Mth.sin(state.ageInTicks * 2.0f) * 0.9f;
            float kickZ = Mth.cos(state.ageInTicks * 2.0f) * 0.2f;
            this.leftFrontLeg.xRot = kickX;
            this.rightFrontLeg.xRot = -kickX;
            this.leftHindLeg.xRot = -kickX;
            this.rightHindLeg.xRot = kickX;

            this.leftFrontLeg.zRot = kickZ;
            this.rightFrontLeg.zRot = -kickZ;
            this.leftHindLeg.zRot = -kickZ;
            this.rightHindLeg.zRot = kickZ;
        } else {
            this.leftFrontLeg.xRot = Mth.cos(state.walkAnimationPos * 0.6662f) * 1.4f * state.walkAnimationSpeed;
            this.rightFrontLeg.xRot = Mth.cos(state.walkAnimationPos * 0.6662f + Mth.PI) * 1.4f * state.walkAnimationSpeed;
            this.leftHindLeg.xRot = Mth.cos(state.walkAnimationPos * 0.6662f + Mth.PI) * 1.4f * state.walkAnimationSpeed;
            this.rightHindLeg.xRot = Mth.cos(state.walkAnimationPos * 0.6662f) * 1.4f * state.walkAnimationSpeed;

            this.leftFrontLeg.zRot = 0.0f;
            this.rightFrontLeg.zRot = 0.0f;
            this.leftHindLeg.zRot = 0.0f;
            this.rightHindLeg.zRot = 0.0f;
        }
    }
}
