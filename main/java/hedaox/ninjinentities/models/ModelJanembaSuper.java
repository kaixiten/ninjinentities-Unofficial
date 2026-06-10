package hedaox.ninjinentities.models;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelJanembaSuper extends ModelBase {
    private final ModelRenderer bipedHead;
    private final ModelRenderer RighEar_r1;
    private final ModelRenderer RighEar_r2;
    private final ModelRenderer Head_r1;
    private final ModelRenderer Head_r2;
    private final ModelRenderer RightAngle;
    private final ModelRenderer LeftAngle;
    private final ModelRenderer bipedBody;
    private final ModelRenderer RightLeg_r1;
    private final ModelRenderer LeftLeg_r1;
    private final ModelRenderer Tail;
    private final ModelRenderer Tail_r1;
    private final ModelRenderer Tail_r2;
    private final ModelRenderer Tail2;
    private final ModelRenderer Tail2_r1;
    private final ModelRenderer FroB;
    private final ModelRenderer ftailS1;
    private final ModelRenderer ftailS2;
    private final ModelRenderer ftailS3;
    private final ModelRenderer ftailS4;
    private final ModelRenderer ftailS5;
    private final ModelRenderer ftailS6;
    private final ModelRenderer bipedRightArm;
    private final ModelRenderer Head_r3;
    private final ModelRenderer Head_r4;
    private final ModelRenderer bipedLeftArm;
    private final ModelRenderer bipedLeftArm2;
    private final ModelRenderer Head_r5;
    private final ModelRenderer Head_r6;
    private final ModelRenderer bipedLeftLeg;
    private final ModelRenderer bipedLeftLeg2;
    private final ModelRenderer LeftLeg_r2;
    private final ModelRenderer LeftLeg_r3;
    private final ModelRenderer LeftLeg_r4;
    private final ModelRenderer bipedRightLeg;
    private final ModelRenderer RightLeg_r2;
    private final ModelRenderer RightLeg_r3;
    private final ModelRenderer RightLeg_r4;
	private float scale = 1.0F;

	public ModelJanembaSuper(float _scale) {

		scale = _scale;

		textureWidth = 128;
		textureHeight = 128;

        bipedHead = new ModelRenderer(this);
        bipedHead.setRotationPoint(0.0F, 0.0F, 0.0F);
        bipedHead.cubeList.add(new ModelBox(bipedHead, 16, 48, -0.5F, -6.0F, -5.0F, 1, 2, 8, 0.01F));
        bipedHead.cubeList.add(new ModelBox(bipedHead, 0, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F));

        RighEar_r1 = new ModelRenderer(this);
        RighEar_r1.setRotationPoint(-5.0F, -5.8F, -2.25F);
        bipedHead.addChild(RighEar_r1);
        setRotationAngle(RighEar_r1, -0.0973F, -0.7229F, -0.2311F);
        RighEar_r1.cubeList.add(new ModelBox(RighEar_r1, 16, 42, 0.0F, -1.0F, -0.5F, 0, 5, 4, 0.0F));
        RighEar_r1.cubeList.add(new ModelBox(RighEar_r1, 16, 42, 0.0F, -1.0F, -0.5F, 0, 5, 4, 0.0F));

        RighEar_r2 = new ModelRenderer(this);
        RighEar_r2.setRotationPoint(5.0F, -5.8F, -2.25F);
        RighEar_r2.mirror = true;
        bipedHead.addChild(RighEar_r2);
        setRotationAngle(RighEar_r2, -0.0973F, 0.7229F, 0.2311F);
        RighEar_r2.cubeList.add(new ModelBox(RighEar_r2, 16, 42, 0.0F, -1.0F, -0.5F, 0, 5, 4, 0.0F));

        Head_r1 = new ModelRenderer(this);
        Head_r1.setRotationPoint(0.25F, -4.0F, 0.0F);
        bipedHead.addChild(Head_r1);
        setRotationAngle(Head_r1, 0.0F, 0.0F, -0.2182F);
        Head_r1.cubeList.add(new ModelBox(Head_r1, 0, 32, 0.0F, -2.0F, -5.0F, 5, 2, 8, 0.0F));

        Head_r2 = new ModelRenderer(this);
        Head_r2.setRotationPoint(-0.25F, -4.0F, 0.0F);
        bipedHead.addChild(Head_r2);
        setRotationAngle(Head_r2, 0.0F, 0.0F, 0.2182F);
        Head_r2.cubeList.add(new ModelBox(Head_r2, 32, 0, -5.0F, -2.0F, -5.0F, 5, 2, 8, 0.0F));

        RightAngle = new ModelRenderer(this);
        RightAngle.setRotationPoint(-3.0F, -6.0F, 0.0F);
        bipedHead.addChild(RightAngle);
        setRotationAngle(RightAngle, -0.1745F, 0.0F, -0.2182F);
        RightAngle.cubeList.add(new ModelBox(RightAngle, 0, 78, -2.0F, -4.0F, -1.0F, 2, 4, 4, 0.0F));
        RightAngle.cubeList.add(new ModelBox(RightAngle, 72, 79, -2.0F, -8.0F, 1.0F, 1, 4, 2, 0.0F));
        RightAngle.cubeList.add(new ModelBox(RightAngle, 58, 44, -2.0F, -9.0F, 1.0F, 1, 1, 3, 0.0F));

        LeftAngle = new ModelRenderer(this);
        LeftAngle.setRotationPoint(3.0F, -6.0F, 0.0F);
        bipedHead.addChild(LeftAngle);
        setRotationAngle(LeftAngle, -0.1745F, 0.0F, 0.2182F);
        LeftAngle.cubeList.add(new ModelBox(LeftAngle, 78, 73, 0.0F, -4.0F, -1.0F, 2, 4, 4, 0.0F));
        LeftAngle.cubeList.add(new ModelBox(LeftAngle, 80, 10, 1.0F, -8.0F, 1.0F, 1, 4, 2, 0.0F));
        LeftAngle.cubeList.add(new ModelBox(LeftAngle, 76, 39, 1.0F, -9.0F, 1.0F, 1, 1, 3, 0.0F));

        bipedBody = new ModelRenderer(this);
        bipedBody.setRotationPoint(0.0F, 0.0F, 0.0F);
        bipedBody.cubeList.add(new ModelBox(bipedBody, 0, 16, -4.0F, 0.0F, -2.0F, 8, 12, 4, 0.0F));
        bipedBody.cubeList.add(new ModelBox(bipedBody, 52, 79, -0.5F, 1.5F, -2.5F, 1, 1, 5, 0.01F));
        bipedBody.cubeList.add(new ModelBox(bipedBody, 28, 79, -4.5F, -0.5F, -2.5F, 1, 2, 5, 0.01F));
        bipedBody.cubeList.add(new ModelBox(bipedBody, 40, 79, 3.5F, -0.5F, -2.5F, 1, 2, 5, 0.01F));

        RightLeg_r1 = new ModelRenderer(this);
        RightLeg_r1.setRotationPoint(-2.65F, 1.5F, -0.5F);
        bipedBody.addChild(RightLeg_r1);
        setRotationAngle(RightLeg_r1, 0.0F, 0.0F, 0.2182F);
        RightLeg_r1.cubeList.add(new ModelBox(RightLeg_r1, 50, 54, -1.5F, -0.5F, -2.0F, 4, 1, 5, 0.0F));

        LeftLeg_r1 = new ModelRenderer(this);
        LeftLeg_r1.setRotationPoint(2.65F, 1.5F, -0.5F);
        bipedBody.addChild(LeftLeg_r1);
        setRotationAngle(LeftLeg_r1, 0.0F, 0.0F, -0.2182F);
        LeftLeg_r1.cubeList.add(new ModelBox(LeftLeg_r1, 0, 58, -2.5F, -0.5F, -2.0F, 4, 1, 5, 0.0F));

        Tail = new ModelRenderer(this);
        Tail.setRotationPoint(0.0F, 4.0F, 1.75F);
        bipedBody.addChild(Tail);


        Tail_r1 = new ModelRenderer(this);
        Tail_r1.setRotationPoint(0.5F, 0.0F, 0.25F);
        Tail.addChild(Tail_r1);
        setRotationAngle(Tail_r1, 0.6109F, 0.0F, 0.0F);
        Tail_r1.cubeList.add(new ModelBox(Tail_r1, 76, 0, -3.0F, 1.0F, -1.5F, 5, 1, 3, 0.0F));

        Tail_r2 = new ModelRenderer(this);
        Tail_r2.setRotationPoint(0.0F, 0.0F, 0.0F);
        Tail.addChild(Tail_r2);
        setRotationAngle(Tail_r2, 0.6109F, 0.0F, 0.0F);
        Tail_r2.cubeList.add(new ModelBox(Tail_r2, 14, 76, -2.0F, -2.0F, -1.5F, 4, 4, 3, 0.0F));

        Tail2 = new ModelRenderer(this);
        Tail2.setRotationPoint(0.0F, 3.748F, 1.8027F);
        Tail.addChild(Tail2);


        Tail2_r1 = new ModelRenderer(this);
        Tail2_r1.setRotationPoint(0.0F, -3.648F, -2.0527F);
        Tail2.addChild(Tail2_r1);
        setRotationAngle(Tail2_r1, -0.925F, 0.0F, 0.0F);
        Tail2_r1.cubeList.add(new ModelBox(Tail2_r1, 110, 0, -1.5F, -1.5F, 0.0F, 3, 3, 6, 0.2F));

        FroB = new ModelRenderer(this);
        FroB.setRotationPoint(0.0F, 11.1F, 4.8F);
        bipedBody.addChild(FroB);


        ftailS1 = new ModelRenderer(this);
        ftailS1.setRotationPoint(0.0F, 0.0F, 0.0F);
        FroB.addChild(ftailS1);
        ftailS1.cubeList.add(new ModelBox(ftailS1, 110, 0, -1.5F, -2.0F, 0.0F, 3, 3, 6, 0.0F));

        ftailS2 = new ModelRenderer(this);
        ftailS2.setRotationPoint(0.0F, 0.0F, 5.0F);
        ftailS1.addChild(ftailS2);
        ftailS2.cubeList.add(new ModelBox(ftailS2, 110, 0, -1.5F, -2.0F, 0.0F, 3, 3, 6, 0.0F));

        ftailS3 = new ModelRenderer(this);
        ftailS3.setRotationPoint(0.0F, 0.0F, 5.0F);
        ftailS2.addChild(ftailS3);
        ftailS3.cubeList.add(new ModelBox(ftailS3, 110, 0, -1.5F, -2.0F, 0.0F, 3, 3, 6, 0.0F));

        ftailS4 = new ModelRenderer(this);
        ftailS4.setRotationPoint(0.0F, 0.0F, 5.0F);
        ftailS3.addChild(ftailS4);
        ftailS4.cubeList.add(new ModelBox(ftailS4, 110, 0, -1.5F, -2.0F, 0.0F, 3, 3, 6, 0.0F));

        ftailS5 = new ModelRenderer(this);
        ftailS5.setRotationPoint(0.0F, 0.0F, 5.0F);
        ftailS4.addChild(ftailS5);
        ftailS5.cubeList.add(new ModelBox(ftailS5, 110, 0, -1.5F, -2.0F, 0.0F, 3, 3, 6, 0.0F));

        ftailS6 = new ModelRenderer(this);
        ftailS6.setRotationPoint(0.0F, 0.0F, 5.0F);
        ftailS5.addChild(ftailS6);
        ftailS6.cubeList.add(new ModelBox(ftailS6, 110, 0, -1.5F, -2.0F, 0.0F, 3, 3, 6, 0.0F));

        bipedRightArm = new ModelRenderer(this);
        bipedRightArm.setRotationPoint(-5.0F, 2.0F, 0.0F);
        bipedBody.addChild(bipedRightArm);
        bipedRightArm.cubeList.add(new ModelBox(bipedRightArm, 26, 32, -3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F));
        bipedRightArm.cubeList.add(new ModelBox(bipedRightArm, 58, 0, -3.15F, 6.3F, -2.5F, 4, 1, 5, 0.0F));
        bipedRightArm.cubeList.add(new ModelBox(bipedRightArm, 18, 58, -3.15F, 3.0F, -2.5F, 4, 1, 5, 0.0F));

        Head_r3 = new ModelRenderer(this);
        Head_r3.setRotationPoint(-2.075F, -0.1705F, 2.5F);
        bipedRightArm.addChild(Head_r3);
        setRotationAngle(Head_r3, 0.0F, 0.0F, 0.3491F);
        Head_r3.cubeList.add(new ModelBox(Head_r3, 36, 60, -1.0F, -1.0F, -5.0F, 3, 2, 5, 0.0F));

        Head_r4 = new ModelRenderer(this);
        Head_r4.setRotationPoint(-2.5F, -0.7F, 2.5F);
        bipedRightArm.addChild(Head_r4);
        setRotationAngle(Head_r4, 0.0F, 0.0F, -0.1309F);
        Head_r4.cubeList.add(new ModelBox(Head_r4, 68, 56, -1.0F, -2.0F, -5.0F, 2, 3, 5, 0.01F));

        bipedLeftArm = new ModelRenderer(this);
        bipedLeftArm.setRotationPoint(5.0F, 2.0F, 0.0F);
        bipedLeftArm.mirror = true;
        bipedBody.addChild(bipedLeftArm);
        bipedLeftArm.cubeList.add(new ModelBox(bipedLeftArm, 0, 42, -1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F));

        bipedLeftArm2 = new ModelRenderer(this);
        bipedLeftArm2.setRotationPoint(0.0F, 0.0F, 0.0F);
        bipedLeftArm.addChild(bipedLeftArm2);
        bipedLeftArm2.cubeList.add(new ModelBox(bipedLeftArm2, 58, 38, -0.85F, 6.3F, -2.5F, 4, 1, 5, 0.0F));
        bipedLeftArm2.cubeList.add(new ModelBox(bipedLeftArm2, 58, 32, -0.85F, 3.0F, -2.5F, 4, 1, 5, 0.0F));

        Head_r5 = new ModelRenderer(this);
        Head_r5.setRotationPoint(2.075F, -0.1705F, 2.5F);
        bipedLeftArm2.addChild(Head_r5);
        setRotationAngle(Head_r5, 0.0F, 0.0F, -0.3491F);
        Head_r5.cubeList.add(new ModelBox(Head_r5, 52, 60, -2.0F, -1.0F, -5.0F, 3, 2, 5, 0.0F));

        Head_r6 = new ModelRenderer(this);
        Head_r6.setRotationPoint(2.5F, -0.7F, 2.5F);
        bipedLeftArm2.addChild(Head_r6);
        setRotationAngle(Head_r6, 0.0F, 0.0F, 0.1309F);
        Head_r6.cubeList.add(new ModelBox(Head_r6, 0, 70, -1.0F, -2.0F, -5.0F, 2, 3, 5, 0.01F));

        bipedLeftLeg = new ModelRenderer(this);
        bipedLeftLeg.setRotationPoint(1.9F, 12.0F, 0.0F);
        bipedLeftLeg.mirror = true;
        bipedBody.addChild(bipedLeftLeg);
        bipedLeftLeg.cubeList.add(new ModelBox(bipedLeftLeg, 48, 10, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F));

        bipedLeftLeg2 = new ModelRenderer(this);
        bipedLeftLeg2.setRotationPoint(0.0F, 0.0F, 0.0F);
        bipedLeftLeg.addChild(bipedLeftLeg2);


        LeftLeg_r2 = new ModelRenderer(this);
        LeftLeg_r2.setRotationPoint(0.75F, 0.5F, -0.5F);
        bipedLeftLeg2.addChild(LeftLeg_r2);
        setRotationAngle(LeftLeg_r2, 0.0F, 0.0F, -0.2182F);
        LeftLeg_r2.cubeList.add(new ModelBox(LeftLeg_r2, 64, 18, -1.5F, -0.5F, -2.0F, 3, 1, 5, 0.0F));

        LeftLeg_r3 = new ModelRenderer(this);
        LeftLeg_r3.setRotationPoint(0.75F, 2.0F, -0.5F);
        bipedLeftLeg2.addChild(LeftLeg_r3);
        setRotationAngle(LeftLeg_r3, 0.0F, 0.0F, -0.2182F);
        LeftLeg_r3.cubeList.add(new ModelBox(LeftLeg_r3, 66, 24, -1.5F, -0.5F, -2.0F, 3, 1, 5, 0.0F));

        LeftLeg_r4 = new ModelRenderer(this);
        LeftLeg_r4.setRotationPoint(1.0F, 3.75F, -0.5F);
        bipedLeftLeg2.addChild(LeftLeg_r4);
        setRotationAngle(LeftLeg_r4, 0.0F, 0.0F, -0.48F);
        LeftLeg_r4.cubeList.add(new ModelBox(LeftLeg_r4, 32, 67, -1.5F, -0.5F, -2.0F, 3, 1, 5, 0.0F));

        bipedRightLeg = new ModelRenderer(this);
        bipedRightLeg.setRotationPoint(-1.9F, 12.0F, 0.0F);
        bipedBody.addChild(bipedRightLeg);
        bipedRightLeg.cubeList.add(new ModelBox(bipedRightLeg, 42, 32, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F));

        RightLeg_r2 = new ModelRenderer(this);
        RightLeg_r2.setRotationPoint(-1.0F, 3.75F, -0.5F);
        bipedRightLeg.addChild(RightLeg_r2);
        setRotationAngle(RightLeg_r2, 0.0F, 0.0F, 0.48F);
        RightLeg_r2.cubeList.add(new ModelBox(RightLeg_r2, 0, 64, -1.5F, -0.5F, -2.0F, 3, 1, 5, 0.0F));

        RightLeg_r3 = new ModelRenderer(this);
        RightLeg_r3.setRotationPoint(-0.75F, 2.0F, -0.5F);
        bipedRightLeg.addChild(RightLeg_r3);
        setRotationAngle(RightLeg_r3, 0.0F, 0.0F, 0.2182F);
        RightLeg_r3.cubeList.add(new ModelBox(RightLeg_r3, 32, 10, -1.5F, -0.5F, -2.0F, 3, 1, 5, 0.0F));

        RightLeg_r4 = new ModelRenderer(this);
        RightLeg_r4.setRotationPoint(-0.75F, 0.5F, -0.5F);
        bipedRightLeg.addChild(RightLeg_r4);
        setRotationAngle(RightLeg_r4, 0.0F, 0.0F, 0.2182F);
        RightLeg_r4.cubeList.add(new ModelBox(RightLeg_r4, 64, 6, -1.5F, -0.5F, -2.0F, 3, 1, 5, 0.0F));
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netbipedHeadYaw, float headPitch, float scaleFactor) {
        // ★ 先计算动画角度
        this.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netbipedHeadYaw, headPitch, scaleFactor, entity);
        GL11.glPushMatrix();
        GL11.glScalef(scale, scale, scale);
        GL11.glTranslatef(0.0F, (float) (-1.0399999618530273 + 5.5 / (1.0 + Math.pow(scale / 0.45F, 1.8799999952316284))), 0.0F);
        // 渲染带动画的部件
        bipedHead.render(scaleFactor);
        FroB.showModel = false;
        bipedBody.render(scaleFactor);
        FroB.showModel = true;
        bipedBody.postRender(scaleFactor);
        GL11.glScalef(0.8F, 0.8F, 0.8F);
        FroB.render(scaleFactor);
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

        // Tail animation
        float r = MathHelper.sin(ageInTicks * 0.02F) * 0.1F;
        float r2 = MathHelper.cos(ageInTicks * 0.02F) * 0.1F;
        float r3 = MathHelper.cos(ageInTicks * 0.14F) * 0.1F;
        ftailS1.rotateAngleY = 0.2F;
        ftailS1.rotateAngleY += MathHelper.cos(ageInTicks * 0.09F) * 0.2F - 0.2F + r;
        ftailS1.rotateAngleX = -0.3F;
        ftailS2.rotateAngleY = 0.2F;
        ftailS2.rotateAngleY += MathHelper.cos(ageInTicks * 0.09F) * 0.2F - 0.2F + r2 + r3;
        ftailS2.rotateAngleX = 0.4F;
        ftailS3.rotateAngleY = 0.1F;
        ftailS3.rotateAngleY += MathHelper.cos(ageInTicks * 0.09F) * 0.1F - 0.1F + r + r3;
        ftailS3.rotateAngleX = 0.6F;
        ftailS3.rotateAngleX += MathHelper.sin(ageInTicks * 0.09F) * 0.4F + 0.3F;
        ftailS4.rotateAngleY = 0.1F;
        ftailS4.rotateAngleY += MathHelper.cos(ageInTicks * 0.09F) * 0.4F - 0.1F + r2;
        ftailS4.rotateAngleX = 0.3F;
        ftailS4.rotateAngleX += MathHelper.sin(ageInTicks * 0.09F) * 0.1F - 0.2F;
        ftailS5.rotateAngleY = 0.2F;
        ftailS5.rotateAngleY += MathHelper.cos(ageInTicks * 0.09F) * 0.4F - 0.2F + r + r3;
        ftailS5.rotateAngleX = -0.2F;
        ftailS5.rotateAngleX += MathHelper.sin(ageInTicks * 0.09F) * 0.1F - 0.3F;
        ftailS6.rotateAngleY = 0.2F;
        ftailS6.rotateAngleY += MathHelper.cos(ageInTicks * 0.09F) * 0.4F - 0.2F + r2 + r3;
        ftailS6.rotateAngleX = -0.4F;
        ftailS6.rotateAngleX += MathHelper.sin(ageInTicks * 0.09F) * 0.4F - 0.4F;
    }
}
