// Made for Blockbench import
// Ostrich model from Savanna Update mod
package savannaupdate.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class OstrichModel<T extends Entity> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart left_leg;
    private final ModelPart right_leg;
    private final ModelPart left_wing;
    private final ModelPart right_wing;
    private final ModelPart leftChest;
    private final ModelPart rightChest;

    public OstrichModel(ModelPart root) {
        this.root = root.getChild("root");
        this.head = this.root.getChild("head");
        this.left_leg = this.root.getChild("left_leg");
        this.right_leg = this.root.getChild("right_leg");
        this.left_wing = this.root.getChild("left_wing");
        this.right_wing = this.root.getChild("right_wing");
        this.leftChest = this.root.getChild("leftChest");
        this.rightChest = this.root.getChild("rightChest");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.5F, -8.0F, -6.0F, 7.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 20).addBox(-1.5F, -10.0F, -1.5F, 3.0F, 10.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(12, 20).addBox(-1.0F, -9.5F, -3.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -7.0F, -5.0F));

        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-2.0F, 0.0F, 2.0F));

        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(2.0F, 0.0F, 2.0F));

        PartDefinition left_wing = root.addOrReplaceChild("left_wing", CubeListBuilder.create()
                .texOffs(44, 0).addBox(0.0F, -2.0F, -1.0F, 1.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(3.5F, -5.0F, -3.0F));

        PartDefinition right_wing = root.addOrReplaceChild("right_wing", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-3.5F, -5.0F, -3.0F));

        PartDefinition leftChest = root.addOrReplaceChild("leftChest", CubeListBuilder.create()
                .texOffs(64, 0).addBox(1.0F, 0.0F, 0.0F, 4.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(3.5F, -7.0F, -4.0F));

        PartDefinition rightChest = root.addOrReplaceChild("rightChest", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-5.0F, 0.0F, 0.0F, 4.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-3.5F, -7.0F, -4.0F));

        return LayerDefinition.create(meshdefinition, 128, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
