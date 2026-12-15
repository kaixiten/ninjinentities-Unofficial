package hedaox.ninjinentities.models;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelGTGoten extends ModelBase {
	private final ModelRenderer bipedHead;
	private final ModelRenderer hair;
	private final ModelRenderer hairs2;
	private final ModelRenderer hairs2_r1;
	private final ModelRenderer hairs2_r2;
	private final ModelRenderer hairs4;
	private final ModelRenderer hairs4_r1;
	private final ModelRenderer hairs4_r2;
	private final ModelRenderer hairs5;
	private final ModelRenderer hairs5_r1;
	private final ModelRenderer hairs5_r2;
	private final ModelRenderer hairs7;
	private final ModelRenderer hairs7_r1;
	private final ModelRenderer hairs7_r2;
	private final ModelRenderer hairs11;
	private final ModelRenderer hairs12;
	private final ModelRenderer hairs12_r1;
	private final ModelRenderer hairs12_r2;
	private final ModelRenderer hairs13;
	private final ModelRenderer hairs13_r1;
	private final ModelRenderer hairs13_r2;
	private final ModelRenderer hairs17;
	private final ModelRenderer hairs17_r1;
	private final ModelRenderer hairs17_r2;
	private final ModelRenderer bone3;
	private final ModelRenderer bone3_r1;
	private final ModelRenderer bone3_r2;
	private final ModelRenderer bone4;
	private final ModelRenderer bone4_r1;
	private final ModelRenderer bone4_r2;
	private final ModelRenderer hairs3;
	private final ModelRenderer hairs12_r3;
	private final ModelRenderer hairs12_r4;
	private final ModelRenderer hairs6;
	private final ModelRenderer hairs12_r5;
	private final ModelRenderer hairs12_r6;
	private final ModelRenderer bipedBody;
	private final ModelRenderer bipedRightArm;
	private final ModelRenderer bipedLeftArm;
	private final ModelRenderer bipedRightLeg;
    private final ModelRenderer bipedLeftLeg;
	private float scale = 1.0F;

	public ModelGTGoten(float _scale) {
		textureWidth = 128;
		textureHeight = 64;

		scale = _scale;

		bipedHead = new ModelRenderer(this);
		bipedHead.setRotationPoint(0.0F, 0.0F, 0.0F);
		bipedHead.cubeList.add(new ModelBox(bipedHead, 0, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F));

		hair = new ModelRenderer(this);
		hair.setRotationPoint(0.0F, 0.0F, 0.0F);
		bipedHead.addChild(hair);


		hairs2 = new ModelRenderer(this);
		hairs2.setRotationPoint(-2.0F, -7.5F, -1.4F);
		hair.addChild(hairs2);
		setRotationAngle(hairs2, 0.3623F, -0.233F, -1.0765F);


		hairs2_r1 = new ModelRenderer(this);
		hairs2_r1.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs2.addChild(hairs2_r1);
		setRotationAngle(hairs2_r1, 0.0F, 0.0F, -0.5672F);
		hairs2_r1.cubeList.add(new ModelBox(hairs2_r1, 25, 0, -2.165F, -3.7599F, -1.4001F, 3, 4, 3, -0.4F));

		hairs2_r2 = new ModelRenderer(this);
		hairs2_r2.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs2.addChild(hairs2_r2);
		setRotationAngle(hairs2_r2, 0.0F, 0.0F, -0.2618F);
		hairs2_r2.cubeList.add(new ModelBox(hairs2_r2, 25, 0, -2.165F, -0.7599F, -1.4001F, 3, 3, 3, -0.1F));

		hairs4 = new ModelRenderer(this);
		hairs4.setRotationPoint(-2.0F, -7.5F, -0.4F);
		hair.addChild(hairs4);
		setRotationAngle(hairs4, 0.0381F, -0.2373F, -0.6623F);
		hairs4.cubeList.add(new ModelBox(hairs4, 25, 0, -1.0F, -0.5F, -1.6F, 3, 4, 3, 0.0F));

		hairs4_r1 = new ModelRenderer(this);
		hairs4_r1.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs4.addChild(hairs4_r1);
		setRotationAngle(hairs4_r1, 0.0F, 0.0F, -0.5236F);
		hairs4_r1.cubeList.add(new ModelBox(hairs4_r1, 25, 0, -2.165F, -4.7599F, -1.4001F, 3, 5, 3, -0.2F));

		hairs4_r2 = new ModelRenderer(this);
		hairs4_r2.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs4.addChild(hairs4_r2);
		setRotationAngle(hairs4_r2, 0.0F, 0.0F, -0.2618F);
		hairs4_r2.cubeList.add(new ModelBox(hairs4_r2, 25, 0, -2.165F, -0.7599F, -1.4001F, 3, 3, 3, -0.1F));

		hairs5 = new ModelRenderer(this);
		hairs5.setRotationPoint(-1.25F, -5.75F, 0.6F);
		hair.addChild(hairs5);
		setRotationAngle(hairs5, 0.14F, -0.1451F, -1.1456F);


		hairs5_r1 = new ModelRenderer(this);
		hairs5_r1.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs5.addChild(hairs5_r1);
		setRotationAngle(hairs5_r1, 0.0F, 0.0F, -0.7418F);
		hairs5_r1.cubeList.add(new ModelBox(hairs5_r1, 25, 0, -2.165F, -4.7599F, -1.4001F, 3, 5, 3, -0.4F));

		hairs5_r2 = new ModelRenderer(this);
		hairs5_r2.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs5.addChild(hairs5_r2);
		setRotationAngle(hairs5_r2, 0.0F, 0.0F, -0.2618F);
		hairs5_r2.cubeList.add(new ModelBox(hairs5_r2, 25, 0, -2.165F, -0.7599F, -1.4001F, 3, 3, 3, -0.1F));

		hairs7 = new ModelRenderer(this);
		hairs7.setRotationPoint(-2.0F, -6.5F, 1.6F);
		hair.addChild(hairs7);
		setRotationAngle(hairs7, -0.0834F, -0.2384F, -1.1025F);
		hairs7.cubeList.add(new ModelBox(hairs7, 25, 0, -1.0F, -0.5F, -1.6F, 3, 4, 3, 0.0F));

		hairs7_r1 = new ModelRenderer(this);
		hairs7_r1.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs7.addChild(hairs7_r1);
		setRotationAngle(hairs7_r1, 0.0F, 0.0F, -0.5236F);
		hairs7_r1.cubeList.add(new ModelBox(hairs7_r1, 25, 0, -2.165F, -3.7599F, -1.4001F, 3, 4, 3, -0.5F));

		hairs7_r2 = new ModelRenderer(this);
		hairs7_r2.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs7.addChild(hairs7_r2);
		setRotationAngle(hairs7_r2, 0.0F, 0.0F, -0.2618F);
		hairs7_r2.cubeList.add(new ModelBox(hairs7_r2, 25, 0, -2.165F, -0.7599F, -1.4001F, 3, 3, 3, -0.1F));

		hairs11 = new ModelRenderer(this);
		hairs11.setRotationPoint(2.927F, -7.0F, 2.2247F);
		hair.addChild(hairs11);
		setRotationAngle(hairs11, -0.1564F, -0.2635F, 1.897F);
		hairs11.cubeList.add(new ModelBox(hairs11, 25, 0, -0.9358F, -1.9829F, -2.2725F, 2, 3, 2, 0.0F));

		hairs12 = new ModelRenderer(this);
		hairs12.setRotationPoint(0.4F, -8.5F, -0.4F);
		hair.addChild(hairs12);
		setRotationAngle(hairs12, 0.1905F, -0.1612F, -0.3857F);


		hairs12_r1 = new ModelRenderer(this);
		hairs12_r1.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs12.addChild(hairs12_r1);
		setRotationAngle(hairs12_r1, 0.0F, 0.0F, -0.5236F);
		hairs12_r1.cubeList.add(new ModelBox(hairs12_r1, 25, 0, -2.165F, -4.7599F, -1.4001F, 3, 5, 3, -0.2F));

		hairs12_r2 = new ModelRenderer(this);
		hairs12_r2.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs12.addChild(hairs12_r2);
		setRotationAngle(hairs12_r2, 0.0F, 0.0F, -0.2618F);
		hairs12_r2.cubeList.add(new ModelBox(hairs12_r2, 25, 0, -2.165F, -0.7599F, -1.4001F, 3, 4, 3, -0.1F));

		hairs13 = new ModelRenderer(this);
		hairs13.setRotationPoint(0.0F, -7.25F, -1.4F);
		hair.addChild(hairs13);
		setRotationAngle(hairs13, 0.8464F, -0.2654F, -0.7605F);


		hairs13_r1 = new ModelRenderer(this);
		hairs13_r1.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs13.addChild(hairs13_r1);
		setRotationAngle(hairs13_r1, 0.0F, 0.0F, -0.7418F);
		hairs13_r1.cubeList.add(new ModelBox(hairs13_r1, 25, 0, -2.165F, -4.7599F, -1.4001F, 3, 5, 3, -0.2F));

		hairs13_r2 = new ModelRenderer(this);
		hairs13_r2.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs13.addChild(hairs13_r2);
		setRotationAngle(hairs13_r2, 0.0F, 0.0F, -0.2618F);
		hairs13_r2.cubeList.add(new ModelBox(hairs13_r2, 25, 0, -2.165F, -0.7599F, -1.4001F, 3, 3, 3, -0.1F));

		hairs17 = new ModelRenderer(this);
		hairs17.setRotationPoint(-2.25F, -7.5F, -1.4F);
		hair.addChild(hairs17);
		setRotationAngle(hairs17, 0.2747F, -0.6703F, -0.402F);


		hairs17_r1 = new ModelRenderer(this);
		hairs17_r1.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs17.addChild(hairs17_r1);
		setRotationAngle(hairs17_r1, 0.0F, 0.0F, -0.7418F);
		hairs17_r1.cubeList.add(new ModelBox(hairs17_r1, 25, 0, -2.165F, -4.7599F, -1.4001F, 3, 5, 3, -0.2F));

		hairs17_r2 = new ModelRenderer(this);
		hairs17_r2.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs17.addChild(hairs17_r2);
		setRotationAngle(hairs17_r2, 0.0F, 0.0F, -0.2618F);
		hairs17_r2.cubeList.add(new ModelBox(hairs17_r2, 25, 0, -2.165F, -0.7599F, -1.4001F, 3, 3, 3, -0.1F));

		bone3 = new ModelRenderer(this);
		bone3.setRotationPoint(-2.7129F, -9.4667F, 3.1422F);
		hair.addChild(bone3);
		setRotationAngle(bone3, 2.4224F, 1.3039F, -1.5588F);


		bone3_r1 = new ModelRenderer(this);
		bone3_r1.setRotationPoint(-0.029F, 0.1146F, -1.2026F);
		bone3.addChild(bone3_r1);
		setRotationAngle(bone3_r1, 0.2659F, 0.0376F, 0.215F);
		bone3_r1.cubeList.add(new ModelBox(bone3_r1, 25, 0, -1.0F, -0.45F, -0.9F, 2, 2, 2, 0.0F));

		bone3_r2 = new ModelRenderer(this);
		bone3_r2.setRotationPoint(-0.029F, 0.1146F, -1.2026F);
		bone3.addChild(bone3_r2);
		setRotationAngle(bone3_r2, -0.1705F, 0.0376F, 0.215F);
		bone3_r2.cubeList.add(new ModelBox(bone3_r2, 25, 0, -1.0F, -4.0F, -1.0F, 2, 4, 2, 0.0F));

		bone4 = new ModelRenderer(this);
		bone4.setRotationPoint(3.9986F, -8.1613F, 2.6164F);
		hair.addChild(bone4);
		setRotationAngle(bone4, 1.7762F, -1.2528F, 2.3618F);


		bone4_r1 = new ModelRenderer(this);
		bone4_r1.setRotationPoint(-0.029F, 0.1146F, -1.2026F);
		bone4.addChild(bone4_r1);
		setRotationAngle(bone4_r1, 0.0477F, 0.0376F, 0.215F);
		bone4_r1.cubeList.add(new ModelBox(bone4_r1, 25, 0, -1.0F, -0.25F, -1.0F, 2, 2, 2, 0.0F));

		bone4_r2 = new ModelRenderer(this);
		bone4_r2.setRotationPoint(-0.029F, 0.1146F, -1.2026F);
		bone4.addChild(bone4_r2);
		setRotationAngle(bone4_r2, -0.1705F, 0.0376F, 0.215F);
		bone4_r2.cubeList.add(new ModelBox(bone4_r2, 25, 0, -1.0F, -2.0F, -1.0F, 2, 2, 2, 0.0F));

		hairs3 = new ModelRenderer(this);
		hairs3.setRotationPoint(-0.8F, -7.7F, 1.0F);
		hair.addChild(hairs3);
		setRotationAngle(hairs3, 0.2012F, -0.1476F, -0.455F);


		hairs12_r3 = new ModelRenderer(this);
		hairs12_r3.setRotationPoint(0.5F, -2.0F, 1.0F);
		hairs3.addChild(hairs12_r3);
		setRotationAngle(hairs12_r3, 0.0F, 0.0F, -0.5236F);
		hairs12_r3.cubeList.add(new ModelBox(hairs12_r3, 25, 0, -2.165F, -4.7599F, -1.4001F, 3, 5, 3, -0.2F));

		hairs12_r4 = new ModelRenderer(this);
		hairs12_r4.setRotationPoint(0.5F, -2.0F, 1.0F);
		hairs3.addChild(hairs12_r4);
		setRotationAngle(hairs12_r4, 0.0F, 0.0F, -0.2618F);
		hairs12_r4.cubeList.add(new ModelBox(hairs12_r4, 25, 0, -2.165F, -0.7599F, -1.4001F, 3, 4, 3, -0.1F));

		hairs6 = new ModelRenderer(this);
		hairs6.setRotationPoint(1.9F, -6.9F, -0.6F);
		hair.addChild(hairs6);
		setRotationAngle(hairs6, 0.231F, -0.2361F, -0.2762F);


		hairs12_r5 = new ModelRenderer(this);
		hairs12_r5.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs6.addChild(hairs12_r5);
		setRotationAngle(hairs12_r5, 0.0F, 0.0F, -0.5236F);
		hairs12_r5.cubeList.add(new ModelBox(hairs12_r5, 25, 0, -2.165F, -4.7599F, -1.4001F, 3, 5, 3, -0.2F));

		hairs12_r6 = new ModelRenderer(this);
		hairs12_r6.setRotationPoint(0.5F, -2.0F, -0.1F);
		hairs6.addChild(hairs12_r6);
		setRotationAngle(hairs12_r6, 0.0F, 0.0F, -0.2618F);
		hairs12_r6.cubeList.add(new ModelBox(hairs12_r6, 25, 0, -2.165F, -0.7599F, -1.4001F, 3, 2, 3, -0.1F));

		bipedBody = new ModelRenderer(this);
		bipedBody.setRotationPoint(0.2F, 5.4F, -0.2F);
		bipedBody.cubeList.add(new ModelBox(bipedBody, 16, 16, -4.2F, -5.4F, -1.8F, 8, 12, 4, 0.0F));

		bipedRightArm = new ModelRenderer(this);
		bipedRightArm.setRotationPoint(-5.2F, -2.4F, 0.2F);
		bipedBody.addChild(bipedRightArm);
		bipedRightArm.cubeList.add(new ModelBox(bipedRightArm, 40, 16, -3.0F, -3.0F, -2.0F, 4, 12, 4, 0.0F));

        bipedLeftArm = new ModelRenderer(this);
        bipedLeftArm.setRotationPoint(4.8F, -2.4F, 0.2F);
        bipedLeftArm.mirror = true;
        bipedBody.addChild(bipedLeftArm);
        bipedLeftArm.cubeList.add(new ModelBox(bipedLeftArm, 40, 32, -1.0F, -3.0F, -2.0F, 4, 12, 4, 0.0F));

        bipedRightLeg = new ModelRenderer(this);
        bipedRightLeg.setRotationPoint(-2.2F, 6.6F, 0.2F);
        bipedBody.addChild(bipedRightLeg);
        bipedRightLeg.cubeList.add(new ModelBox(bipedRightLeg, 0, 16, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F));

        bipedLeftLeg = new ModelRenderer(this);
        bipedLeftLeg.setRotationPoint(1.8F, 6.6F, 0.2F);
        bipedLeftLeg.mirror = true;
        bipedBody.addChild(bipedLeftLeg);
        bipedLeftLeg.cubeList.add(new ModelBox(bipedLeftLeg, 0, 32, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F));
	}

	@Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netbipedHeadYaw, float headPitch, float scaleFactor) {
        // ★ 先计算动画角度
        this.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netbipedHeadYaw, headPitch, scaleFactor, entity);
        GL11.glPushMatrix();
        GL11.glScalef(scale, scale, scale);
        GL11.glTranslatef(0.0F, (float) (-1.04F+(5.5F/(1.0F+Math.pow(scale/0.45F,1.88F)))), 0.0F);
        // 渲染带动画的部件
        bipedHead.render(scaleFactor);
        bipedBody.render(scaleFactor);
        GL11.glPopMatrix();
    }
	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netbipedHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        this.bipedHead.rotateAngleY = netbipedHeadYaw / (180F / (float)Math.PI);
        this.bipedHead.rotateAngleX = headPitch / (180F / (float)Math.PI);

        this.bipedRightArm.rotateAngleX = MathHelper.cos(limbSwing * 0.6662F + (float)Math.PI) * 2.0F * limbSwingAmount * 0.5F;
        this.bipedLeftArm.rotateAngleX = MathHelper.cos(limbSwing * 0.6662F) * 2.0F * limbSwingAmount * 0.5F;

        this.bipedRightLeg.rotateAngleX = MathHelper.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        this.bipedLeftLeg.rotateAngleX = MathHelper.cos(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;

        this.bipedRightArm.rotateAngleZ = 0.0F;
        this.bipedLeftArm.rotateAngleZ = 0.0F;
        this.bipedRightLeg.rotateAngleY = 0.0F;
        this.bipedLeftLeg.rotateAngleY = 0.0F;
        this.bipedRightArm.rotateAngleY = 0.0F;

        float animProgress = this.onGround;
        this.bipedBody.rotateAngleY = MathHelper.sin(MathHelper.sqrt_float(animProgress) * (float)Math.PI * 2.0F) * 0.2F;

        float animCurve = 1.0F - animProgress;
        animCurve *= animCurve;
        animCurve *= animCurve;
        animCurve = 1.0F - animCurve;

        float sinCurve = MathHelper.sin(animCurve * (float)Math.PI);
        float headOffset = MathHelper.sin(animProgress * (float)Math.PI) * -(this.bipedHead.rotateAngleX - 0.7F) * 0.75F;
        this.bipedRightArm.rotateAngleX -= (sinCurve * 1.2F + headOffset);
        this.bipedRightArm.rotateAngleY += this.bipedBody.rotateAngleY * 2.0F;
        this.bipedRightArm.rotateAngleZ = MathHelper.sin(animProgress * 2.1415927F) * -0.4F;
    }
}
