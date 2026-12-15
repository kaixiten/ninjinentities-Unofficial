package hedaox.ninjinentities.models;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelBrolyZLSsj extends ModelBase {
    private final ModelRenderer bipedHead;
    private final ModelRenderer LeftHairM;
    private final ModelRenderer LeftHairMain2;
    private final ModelRenderer LeftHair7;
    private final ModelRenderer LeftHair8;
    private final ModelRenderer LeftHair9;
    private final ModelRenderer LeftHair10;
    private final ModelRenderer LeftHair11;
    private final ModelRenderer LeftHair12;
    private final ModelRenderer LeftHairMain;
    private final ModelRenderer LeftHair5;
    private final ModelRenderer LeftHair6;
    private final ModelRenderer LeftHair3;
    private final ModelRenderer LeftHair4;
    private final ModelRenderer LeftHair;
    private final ModelRenderer LeftHair2;
    private final ModelRenderer RightHairM;
    private final ModelRenderer RightHairMain2;
    private final ModelRenderer RightHair7;
    private final ModelRenderer RightHair8;
    private final ModelRenderer RightHair9;
    private final ModelRenderer RightHair10;
    private final ModelRenderer RightHair11;
    private final ModelRenderer RightHair12;
    private final ModelRenderer RightHairMain;
    private final ModelRenderer RightHair5;
    private final ModelRenderer RightHair6;
    private final ModelRenderer RightHair3;
    private final ModelRenderer RightHair4;
    private final ModelRenderer RightHair;
    private final ModelRenderer RightHair2;
    private final ModelRenderer MainHairMain;
    private final ModelRenderer MainHair3;
    private final ModelRenderer Hair33;
    private final ModelRenderer Hair34;
    private final ModelRenderer Hair35;
    private final ModelRenderer Hair36;
    private final ModelRenderer MainHair2;
    private final ModelRenderer Hair29;
    private final ModelRenderer Hair30;
    private final ModelRenderer Hair31;
    private final ModelRenderer Hair32;
    private final ModelRenderer MainHair;
    private final ModelRenderer Hair25;
    private final ModelRenderer Hair26;
    private final ModelRenderer Hair27;
    private final ModelRenderer Hair28;
    private final ModelRenderer BackHair2;
    private final ModelRenderer Hair37;
    private final ModelRenderer Hair38;
    private final ModelRenderer Hair39;
    private final ModelRenderer Hair40;
    private final ModelRenderer BackHair;
    private final ModelRenderer Hair13;
    private final ModelRenderer Hair14;
    private final ModelRenderer Hair15;
    private final ModelRenderer Hair16;
    private final ModelRenderer Hair17;
    private final ModelRenderer Hair18;
    private final ModelRenderer Hair23;
    private final ModelRenderer Hair24;
    private final ModelRenderer BackHair1;
    private final ModelRenderer Hair21;
    private final ModelRenderer Hair22;
    private final ModelRenderer Hair19;
    private final ModelRenderer Hair20;
    private final ModelRenderer BackHair3;
    private final ModelRenderer Hair43;
    private final ModelRenderer Hair44;
    private final ModelRenderer Hair41;
    private final ModelRenderer Hair42;
    private final ModelRenderer Hair45;
    private final ModelRenderer Hair46;
    private final ModelRenderer Hair47;
    private final ModelRenderer Hair48;
    private final ModelRenderer Hair49;
    private final ModelRenderer Hair50;
    private final ModelRenderer FrontHairMain;
    private final ModelRenderer FrontHair3;
    private final ModelRenderer Hair9;
    private final ModelRenderer Hair10;
    private final ModelRenderer Hair11;
    private final ModelRenderer Hair12;
    private final ModelRenderer FrontHair2;
    private final ModelRenderer Hair5;
    private final ModelRenderer Hair6;
    private final ModelRenderer Hair7;
    private final ModelRenderer Hair8;
    private final ModelRenderer FrontHair;
    private final ModelRenderer Hair;
    private final ModelRenderer Hair2;
    private final ModelRenderer Hair3;
    private final ModelRenderer Hair4;
    private final ModelRenderer bipedBody;
    private final ModelRenderer Body2;
    private final ModelRenderer Chest;
    private final ModelRenderer Body3;
    private final ModelRenderer Cloth;
    private final ModelRenderer Cloth_r1;
    private final ModelRenderer bipedRightArm;
    private final ModelRenderer ArmR2;
    private final ModelRenderer ArmR3;
    private final ModelRenderer ArmR3_r1;
    private final ModelRenderer bipedLeftArm;
    private final ModelRenderer ArmL2;
    private final ModelRenderer ArmL3;
    private final ModelRenderer bipedRightLeg;
    private final ModelRenderer bipedLeftLeg;
	private float scale = 1.0F;

	public ModelBrolyZLSsj(float _scale) {

		scale = _scale;

		textureWidth = 128;
		textureHeight = 64;

        bipedHead = new ModelRenderer(this);
        bipedHead.setRotationPoint(0.0F, -8.0F, 0.5F);
        bipedHead.cubeList.add(new ModelBox(bipedHead, 0, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F));

        LeftHairM = new ModelRenderer(this);
        LeftHairM.setRotationPoint(3.0F, -4.75F, 2.5F);
        bipedHead.addChild(LeftHairM);


        LeftHairMain2 = new ModelRenderer(this);
        LeftHairMain2.setRotationPoint(0.0F, 0.0F, 0.0F);
        LeftHairM.addChild(LeftHairMain2);
        setRotationAngle(LeftHairMain2, 0.1828F, -0.3006F, -0.0547F);


        LeftHair7 = new ModelRenderer(this);
        LeftHair7.setRotationPoint(0.0F, 0.0F, 0.0F);
        LeftHairMain2.addChild(LeftHair7);
        setRotationAngle(LeftHair7, -0.3747F, 0.2291F, 2.0072F);
        LeftHair7.cubeList.add(new ModelBox(LeftHair7, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        LeftHair8 = new ModelRenderer(this);
        LeftHair8.setRotationPoint(0.0F, -4.0F, 0.0F);
        LeftHair7.addChild(LeftHair8);
        setRotationAngle(LeftHair8, 0.0F, 0.0F, 0.3491F);
        LeftHair8.cubeList.add(new ModelBox(LeftHair8, 74, 2, -0.6005F, -1.7343F, -1.0F, 2, 3, 2, 0.0F));

        LeftHair9 = new ModelRenderer(this);
        LeftHair9.setRotationPoint(0.0F, -1.0F, -1.0F);
        LeftHairMain2.addChild(LeftHair9);
        setRotationAngle(LeftHair9, -0.4272F, 0.0916F, 1.6818F);
        LeftHair9.cubeList.add(new ModelBox(LeftHair9, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        LeftHair10 = new ModelRenderer(this);
        LeftHair10.setRotationPoint(0.0F, -4.0F, 0.0F);
        LeftHair9.addChild(LeftHair10);
        setRotationAngle(LeftHair10, 0.0F, 0.0F, -0.2182F);
        LeftHair10.cubeList.add(new ModelBox(LeftHair10, 74, 2, -1.2382F, -1.8249F, -1.0F, 2, 3, 2, 0.0F));

        LeftHair11 = new ModelRenderer(this);
        LeftHair11.setRotationPoint(0.0F, -3.0F, -1.0F);
        LeftHairMain2.addChild(LeftHair11);
        setRotationAngle(LeftHair11, -0.1745F, 0.0F, 1.4835F);
        LeftHair11.cubeList.add(new ModelBox(LeftHair11, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        LeftHair12 = new ModelRenderer(this);
        LeftHair12.setRotationPoint(0.0F, -4.0F, 0.0F);
        LeftHair11.addChild(LeftHair12);
        setRotationAngle(LeftHair12, 0.0F, 0.0F, -0.3054F);
        LeftHair12.cubeList.add(new ModelBox(LeftHair12, 74, 2, -1.3444F, -1.7621F, -1.0F, 2, 3, 2, 0.0F));

        LeftHairMain = new ModelRenderer(this);
        LeftHairMain.setRotationPoint(0.0F, 0.0F, -2.5F);
        LeftHairM.addChild(LeftHairMain);
        setRotationAngle(LeftHairMain, 0.1745F, 0.0F, 0.0F);


        LeftHair5 = new ModelRenderer(this);
        LeftHair5.setRotationPoint(0.0F, 0.0F, 0.0F);
        LeftHairMain.addChild(LeftHair5);
        setRotationAngle(LeftHair5, -0.3747F, 0.2291F, 2.0072F);
        LeftHair5.cubeList.add(new ModelBox(LeftHair5, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        LeftHair6 = new ModelRenderer(this);
        LeftHair6.setRotationPoint(0.0F, -4.0F, 0.0F);
        LeftHair5.addChild(LeftHair6);
        setRotationAngle(LeftHair6, 0.0F, 0.0F, 0.3491F);
        LeftHair6.cubeList.add(new ModelBox(LeftHair6, 74, 2, -0.6005F, -1.7343F, -1.0F, 2, 3, 2, 0.0F));

        LeftHair3 = new ModelRenderer(this);
        LeftHair3.setRotationPoint(0.0F, -1.0F, -1.0F);
        LeftHairMain.addChild(LeftHair3);
        setRotationAngle(LeftHair3, -0.4272F, 0.0916F, 1.6818F);
        LeftHair3.cubeList.add(new ModelBox(LeftHair3, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        LeftHair4 = new ModelRenderer(this);
        LeftHair4.setRotationPoint(0.0F, -4.0F, 0.0F);
        LeftHair3.addChild(LeftHair4);
        setRotationAngle(LeftHair4, 0.0F, 0.0F, -0.2182F);
        LeftHair4.cubeList.add(new ModelBox(LeftHair4, 74, 2, -1.2382F, -1.8249F, -1.0F, 2, 3, 2, 0.0F));

        LeftHair = new ModelRenderer(this);
        LeftHair.setRotationPoint(0.0F, -3.0F, -1.0F);
        LeftHairMain.addChild(LeftHair);
        setRotationAngle(LeftHair, -0.1745F, 0.0F, 1.4835F);
        LeftHair.cubeList.add(new ModelBox(LeftHair, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        LeftHair2 = new ModelRenderer(this);
        LeftHair2.setRotationPoint(0.0F, -4.0F, 0.0F);
        LeftHair.addChild(LeftHair2);
        setRotationAngle(LeftHair2, 0.0F, 0.0F, -0.3054F);
        LeftHair2.cubeList.add(new ModelBox(LeftHair2, 74, 2, -1.3444F, -1.7621F, -1.0F, 2, 3, 2, 0.0F));

        RightHairM = new ModelRenderer(this);
        RightHairM.setRotationPoint(-3.0F, -4.75F, 2.5F);
        bipedHead.addChild(RightHairM);


        RightHairMain2 = new ModelRenderer(this);
        RightHairMain2.setRotationPoint(0.0F, 0.0F, 0.0F);
        RightHairM.addChild(RightHairMain2);
        setRotationAngle(RightHairMain2, 0.1828F, 0.3006F, 0.0547F);


        RightHair7 = new ModelRenderer(this);
        RightHair7.setRotationPoint(0.0F, 0.0F, 0.0F);
        RightHairMain2.addChild(RightHair7);
        setRotationAngle(RightHair7, -0.3747F, -0.2291F, -2.0072F);
        RightHair7.cubeList.add(new ModelBox(RightHair7, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        RightHair8 = new ModelRenderer(this);
        RightHair8.setRotationPoint(0.0F, -4.0F, 0.0F);
        RightHair7.addChild(RightHair8);
        setRotationAngle(RightHair8, 0.0F, 0.0F, -0.3491F);
        RightHair8.cubeList.add(new ModelBox(RightHair8, 74, 2, -1.3995F, -1.7343F, -1.0F, 2, 3, 2, 0.0F));

        RightHair9 = new ModelRenderer(this);
        RightHair9.setRotationPoint(0.0F, -1.0F, -1.0F);
        RightHairMain2.addChild(RightHair9);
        setRotationAngle(RightHair9, -0.4272F, -0.0916F, -1.6818F);
        RightHair9.cubeList.add(new ModelBox(RightHair9, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        RightHair10 = new ModelRenderer(this);
        RightHair10.setRotationPoint(0.0F, -4.0F, 0.0F);
        RightHair9.addChild(RightHair10);
        setRotationAngle(RightHair10, 0.0F, 0.0F, 0.2182F);
        RightHair10.cubeList.add(new ModelBox(RightHair10, 74, 2, -0.7618F, -1.8249F, -1.0F, 2, 3, 2, 0.0F));

        RightHair11 = new ModelRenderer(this);
        RightHair11.setRotationPoint(0.0F, -3.0F, -1.0F);
        RightHairMain2.addChild(RightHair11);
        setRotationAngle(RightHair11, -0.1745F, 0.0F, -1.4835F);
        RightHair11.cubeList.add(new ModelBox(RightHair11, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        RightHair12 = new ModelRenderer(this);
        RightHair12.setRotationPoint(0.0F, -4.0F, 0.0F);
        RightHair11.addChild(RightHair12);
        setRotationAngle(RightHair12, 0.0F, 0.0F, 0.3054F);
        RightHair12.cubeList.add(new ModelBox(RightHair12, 74, 2, -0.6555F, -1.7621F, -1.0F, 2, 3, 2, 0.0F));

        RightHairMain = new ModelRenderer(this);
        RightHairMain.setRotationPoint(0.0F, 0.0F, -2.5F);
        RightHairM.addChild(RightHairMain);
        setRotationAngle(RightHairMain, 0.1745F, 0.0F, 0.0F);


        RightHair5 = new ModelRenderer(this);
        RightHair5.setRotationPoint(0.0F, 0.0F, 0.0F);
        RightHairMain.addChild(RightHair5);
        setRotationAngle(RightHair5, -0.3747F, -0.2291F, -2.0072F);
        RightHair5.cubeList.add(new ModelBox(RightHair5, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        RightHair6 = new ModelRenderer(this);
        RightHair6.setRotationPoint(0.0F, -4.0F, 0.0F);
        RightHair5.addChild(RightHair6);
        setRotationAngle(RightHair6, 0.0F, 0.0F, -0.3491F);
        RightHair6.cubeList.add(new ModelBox(RightHair6, 74, 2, -1.3995F, -1.7343F, -1.0F, 2, 3, 2, 0.0F));

        RightHair3 = new ModelRenderer(this);
        RightHair3.setRotationPoint(0.0F, -1.0F, -1.0F);
        RightHairMain.addChild(RightHair3);
        setRotationAngle(RightHair3, -0.4272F, -0.0916F, -1.6818F);
        RightHair3.cubeList.add(new ModelBox(RightHair3, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        RightHair4 = new ModelRenderer(this);
        RightHair4.setRotationPoint(0.0F, -4.0F, 0.0F);
        RightHair3.addChild(RightHair4);
        setRotationAngle(RightHair4, 0.0F, 0.0F, 0.2182F);
        RightHair4.cubeList.add(new ModelBox(RightHair4, 74, 2, -0.7618F, -1.8249F, -1.0F, 2, 3, 2, 0.0F));

        RightHair = new ModelRenderer(this);
        RightHair.setRotationPoint(0.0F, -3.0F, -1.0F);
        RightHairMain.addChild(RightHair);
        setRotationAngle(RightHair, -0.1745F, 0.0F, -1.4835F);
        RightHair.cubeList.add(new ModelBox(RightHair, 74, 2, -1.0F, -3.0F, -1.0F, 2, 3, 2, 0.01F));

        RightHair2 = new ModelRenderer(this);
        RightHair2.setRotationPoint(0.0F, -4.0F, 0.0F);
        RightHair.addChild(RightHair2);
        setRotationAngle(RightHair2, 0.0F, 0.0F, 0.3054F);
        RightHair2.cubeList.add(new ModelBox(RightHair2, 74, 2, -0.6555F, -1.7621F, -1.0F, 2, 3, 2, 0.0F));

        MainHairMain = new ModelRenderer(this);
        MainHairMain.setRotationPoint(0.0F, -11.75F, 4.0F);
        bipedHead.addChild(MainHairMain);


        MainHair3 = new ModelRenderer(this);
        MainHair3.setRotationPoint(0.0F, 0.0F, 0.0F);
        MainHairMain.addChild(MainHair3);
        setRotationAngle(MainHair3, -0.5672F, 0.0F, 0.0F);
        MainHair3.cubeList.add(new ModelBox(MainHair3, 74, 2, -2.0F, 0.7591F, -0.5164F, 4, 5, 2, 0.0F));

        Hair33 = new ModelRenderer(this);
        Hair33.setRotationPoint(0.0F, 0.253F, 0.1612F);
        MainHair3.addChild(Hair33);
        setRotationAngle(Hair33, 0.0F, 0.0F, -1.8326F);
        Hair33.cubeList.add(new ModelBox(Hair33, 75, 2, -1.7332F, -0.1965F, -0.5164F, 2, 4, 2, 0.01F));

        Hair34 = new ModelRenderer(this);
        Hair34.setRotationPoint(0.0F, 4.253F, 0.1612F);
        Hair33.addChild(Hair34);
        setRotationAngle(Hair34, 0.0F, 0.0F, -0.7418F);
        Hair34.cubeList.add(new ModelBox(Hair34, 75, 2, -1.152F, -1.5568F, -0.6665F, 2, 3, 2, 0.0F));

        Hair35 = new ModelRenderer(this);
        Hair35.setRotationPoint(0.0F, 0.253F, 0.1612F);
        MainHair3.addChild(Hair35);
        setRotationAngle(Hair35, 0.0F, 0.0F, 1.8326F);
        Hair35.cubeList.add(new ModelBox(Hair35, 75, 2, -0.2668F, -0.1965F, -0.5164F, 2, 4, 2, 0.01F));

        Hair36 = new ModelRenderer(this);
        Hair36.setRotationPoint(0.0F, 4.0F, 0.0F);
        Hair35.addChild(Hair36);
        setRotationAngle(Hair36, 0.0F, 0.0F, 0.7418F);
        Hair36.cubeList.add(new ModelBox(Hair36, 75, 2, -0.848F, -1.3038F, -0.5054F, 2, 3, 2, 0.0F));

        MainHair2 = new ModelRenderer(this);
        MainHair2.setRotationPoint(0.0F, 0.0F, -2.0F);
        MainHairMain.addChild(MainHair2);
        setRotationAngle(MainHair2, -0.5672F, 0.0F, 0.0F);
        MainHair2.cubeList.add(new ModelBox(MainHair2, 74, 2, -2.0F, 1.0964F, -0.3015F, 4, 5, 2, 0.0F));

        Hair29 = new ModelRenderer(this);
        Hair29.setRotationPoint(0.0F, 1.2651F, 0.8059F);
        MainHair2.addChild(Hair29);
        setRotationAngle(Hair29, 0.0F, 0.0F, -1.7802F);
        Hair29.cubeList.add(new ModelBox(Hair29, 75, 2, -1.0F, 0.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair30 = new ModelRenderer(this);
        Hair30.setRotationPoint(0.0F, 4.0F, 0.0F);
        Hair29.addChild(Hair30);
        setRotationAngle(Hair30, 0.0F, 0.0F, -0.7418F);
        Hair30.cubeList.add(new ModelBox(Hair30, 75, 2, -0.7423F, -0.6651F, -0.9889F, 2, 3, 2, 0.0F));

        Hair31 = new ModelRenderer(this);
        Hair31.setRotationPoint(0.0F, 1.2651F, 0.8059F);
        MainHair2.addChild(Hair31);
        setRotationAngle(Hair31, 0.0F, 0.0F, 1.7802F);
        Hair31.cubeList.add(new ModelBox(Hair31, 75, 2, -1.0F, 0.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair32 = new ModelRenderer(this);
        Hair32.setRotationPoint(0.0F, 4.0F, 0.0F);
        Hair31.addChild(Hair32);
        setRotationAngle(Hair32, 0.0F, 0.0F, 0.7418F);
        Hair32.cubeList.add(new ModelBox(Hair32, 75, 2, -1.2577F, -0.6651F, -0.9889F, 2, 3, 2, 0.0F));

        MainHair = new ModelRenderer(this);
        MainHair.setRotationPoint(0.0F, 1.0F, -4.0F);
        MainHairMain.addChild(MainHair);
        setRotationAngle(MainHair, -0.1745F, 0.0F, 0.0F);
        MainHair.cubeList.add(new ModelBox(MainHair, 74, 2, -2.0F, 0.7787F, -0.7569F, 4, 5, 2, 0.0F));

        Hair25 = new ModelRenderer(this);
        Hair25.setRotationPoint(0.0F, 1.5757F, 0.2778F);
        MainHair.addChild(Hair25);
        setRotationAngle(Hair25, 0.0F, 0.0F, -1.7802F);
        Hair25.cubeList.add(new ModelBox(Hair25, 75, 2, -1.0F, 0.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair26 = new ModelRenderer(this);
        Hair26.setRotationPoint(0.0F, 4.0F, 0.0F);
        Hair25.addChild(Hair26);
        setRotationAngle(Hair26, 0.0F, 0.0F, -0.7418F);
        Hair26.cubeList.add(new ModelBox(Hair26, 75, 2, -0.7485F, -0.6718F, -0.9854F, 2, 3, 2, 0.0F));

        Hair27 = new ModelRenderer(this);
        Hair27.setRotationPoint(0.0F, 1.5757F, 0.2778F);
        MainHair.addChild(Hair27);
        setRotationAngle(Hair27, 0.0F, 0.0F, 1.7802F);
        Hair27.cubeList.add(new ModelBox(Hair27, 75, 2, -1.0F, 0.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair28 = new ModelRenderer(this);
        Hair28.setRotationPoint(0.0F, 4.0F, 0.0F);
        Hair27.addChild(Hair28);
        setRotationAngle(Hair28, 0.0F, 0.0F, 0.7418F);
        Hair28.cubeList.add(new ModelBox(Hair28, 75, 2, -1.2515F, -0.6718F, -0.9854F, 2, 3, 2, 0.0F));

        BackHair2 = new ModelRenderer(this);
        BackHair2.setRotationPoint(1.0F, 3.5F, -3.0F);
        MainHairMain.addChild(BackHair2);
        setRotationAngle(BackHair2, -0.5236F, 0.0F, 0.0F);


        Hair37 = new ModelRenderer(this);
        Hair37.setRotationPoint(0.0F, 0.0F, 0.0F);
        BackHair2.addChild(Hair37);
        setRotationAngle(Hair37, -0.2199F, -0.2162F, 1.1614F);
        Hair37.cubeList.add(new ModelBox(Hair37, 75, 2, -1.0F, -4.0F, -1.0F, 2, 5, 2, 0.01F));

        Hair38 = new ModelRenderer(this);
        Hair38.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair37.addChild(Hair38);
        setRotationAngle(Hair38, 0.0F, 0.0F, -0.3491F);
        Hair38.cubeList.add(new ModelBox(Hair38, 75, 2, -0.9475F, -3.564F, -0.89F, 2, 4, 2, -0.1F));

        Hair39 = new ModelRenderer(this);
        Hair39.setRotationPoint(-2.0F, 0.0F, 0.0F);
        BackHair2.addChild(Hair39);
        setRotationAngle(Hair39, -0.2103F, 0.2255F, -1.1177F);
        Hair39.cubeList.add(new ModelBox(Hair39, 75, 2, -1.0F, -4.0F, -1.0F, 2, 5, 2, 0.01F));

        Hair40 = new ModelRenderer(this);
        Hair40.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair39.addChild(Hair40);
        setRotationAngle(Hair40, 0.0F, 0.0F, 0.3491F);
        Hair40.cubeList.add(new ModelBox(Hair40, 75, 2, -1.0525F, -3.564F, -0.89F, 2, 4, 2, -0.1F));

        BackHair = new ModelRenderer(this);
        BackHair.setRotationPoint(0.0F, -4.25F, 4.0F);
        bipedHead.addChild(BackHair);
        setRotationAngle(BackHair, 0.0436F, 0.0F, 0.0F);


        Hair13 = new ModelRenderer(this);
        Hair13.setRotationPoint(0.0F, 0.0F, 0.0F);
        BackHair.addChild(Hair13);
        setRotationAngle(Hair13, -0.6545F, 0.0F, -1.8762F);
        Hair13.cubeList.add(new ModelBox(Hair13, 75, 2, -1.0F, -4.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair14 = new ModelRenderer(this);
        Hair14.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair13.addChild(Hair14);
        setRotationAngle(Hair14, 0.0F, 0.0F, -0.3054F);
        Hair14.cubeList.add(new ModelBox(Hair14, 75, 2, -1.0463F, -2.6993F, -1.0F, 2, 3, 2, -0.1F));

        Hair15 = new ModelRenderer(this);
        Hair15.setRotationPoint(0.0F, 0.0F, 0.0F);
        BackHair.addChild(Hair15);
        setRotationAngle(Hair15, -0.6545F, 0.0F, 1.8762F);
        Hair15.cubeList.add(new ModelBox(Hair15, 75, 2, -1.0F, -4.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair16 = new ModelRenderer(this);
        Hair16.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair15.addChild(Hair16);
        setRotationAngle(Hair16, 0.0F, 0.0F, 0.3054F);
        Hair16.cubeList.add(new ModelBox(Hair16, 75, 2, -0.9537F, -2.6993F, -1.0F, 2, 3, 2, -0.1F));

        Hair17 = new ModelRenderer(this);
        Hair17.setRotationPoint(-1.0F, -2.0F, 0.0F);
        BackHair.addChild(Hair17);
        setRotationAngle(Hair17, -0.6055F, 0.0665F, -1.7147F);
        Hair17.cubeList.add(new ModelBox(Hair17, 75, 2, -1.0F, -4.0F, -1.0F, 2, 5, 2, 0.01F));

        Hair18 = new ModelRenderer(this);
        Hair18.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair17.addChild(Hair18);
        setRotationAngle(Hair18, 0.0F, 0.0F, -0.3054F);
        Hair18.cubeList.add(new ModelBox(Hair18, 75, 2, -1.0463F, -3.6993F, -1.0F, 2, 4, 2, -0.1F));

        Hair23 = new ModelRenderer(this);
        Hair23.setRotationPoint(1.0F, -2.0F, 0.0F);
        BackHair.addChild(Hair23);
        setRotationAngle(Hair23, -0.6055F, -0.0665F, 1.7147F);
        Hair23.cubeList.add(new ModelBox(Hair23, 75, 2, -1.0F, -4.0F, -1.0F, 2, 5, 2, 0.01F));

        Hair24 = new ModelRenderer(this);
        Hair24.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair23.addChild(Hair24);
        setRotationAngle(Hair24, 0.0F, 0.0F, 0.3054F);
        Hair24.cubeList.add(new ModelBox(Hair24, 75, 2, -0.9537F, -3.6993F, -1.0F, 2, 4, 2, -0.1F));

        BackHair1 = new ModelRenderer(this);
        BackHair1.setRotationPoint(1.0F, -4.0F, 0.0F);
        BackHair.addChild(BackHair1);
        setRotationAngle(BackHair1, -0.6545F, 0.0F, 0.0F);


        Hair21 = new ModelRenderer(this);
        Hair21.setRotationPoint(0.0F, 0.0F, 0.0F);
        BackHair1.addChild(Hair21);
        setRotationAngle(Hair21, -0.2003F, -0.2344F, 1.0738F);
        Hair21.cubeList.add(new ModelBox(Hair21, 75, 2, -1.0F, -4.0F, -1.0F, 2, 5, 2, 0.01F));

        Hair22 = new ModelRenderer(this);
        Hair22.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair21.addChild(Hair22);
        setRotationAngle(Hair22, 0.0F, 0.0F, -0.3491F);
        Hair22.cubeList.add(new ModelBox(Hair22, 75, 2, -0.9475F, -3.564F, -0.89F, 2, 4, 2, -0.1F));

        Hair19 = new ModelRenderer(this);
        Hair19.setRotationPoint(-2.0F, 0.0F, 0.0F);
        BackHair1.addChild(Hair19);
        setRotationAngle(Hair19, -0.2003F, 0.2344F, -1.0738F);
        Hair19.cubeList.add(new ModelBox(Hair19, 75, 2, -1.0F, -4.0F, -1.0F, 2, 5, 2, 0.01F));

        Hair20 = new ModelRenderer(this);
        Hair20.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair19.addChild(Hair20);
        setRotationAngle(Hair20, 0.0F, 0.0F, 0.3491F);
        Hair20.cubeList.add(new ModelBox(Hair20, 75, 2, -1.0525F, -3.564F, -0.89F, 2, 4, 2, -0.1F));

        BackHair3 = new ModelRenderer(this);
        BackHair3.setRotationPoint(1.25F, -4.0F, 2.0F);
        BackHair.addChild(BackHair3);


        Hair43 = new ModelRenderer(this);
        Hair43.setRotationPoint(-2.0F, 0.1F, -2.0F);
        BackHair3.addChild(Hair43);
        setRotationAngle(Hair43, -1.0264F, -0.2635F, -0.1564F);
        Hair43.cubeList.add(new ModelBox(Hair43, 75, 2, -1.0F, -4.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair44 = new ModelRenderer(this);
        Hair44.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair43.addChild(Hair44);
        setRotationAngle(Hair44, 0.5672F, 0.0F, 0.0F);
        Hair44.cubeList.add(new ModelBox(Hair44, 75, 2, -1.0F, -4.4758F, -1.1528F, 2, 5, 2, -0.1F));

        Hair41 = new ModelRenderer(this);
        Hair41.setRotationPoint(-1.25F, 1.5F, -2.0F);
        BackHair3.addChild(Hair41);
        setRotationAngle(Hair41, 1.0472F, 0.0F, 0.0F);
        Hair41.cubeList.add(new ModelBox(Hair41, 75, 2, -1.0F, 0.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair42 = new ModelRenderer(this);
        Hair42.setRotationPoint(0.0F, 4.0F, 0.0F);
        Hair41.addChild(Hair42);
        setRotationAngle(Hair42, -0.5672F, 0.0F, 0.0F);
        Hair42.cubeList.add(new ModelBox(Hair42, 75, 2, -1.0F, -0.5242F, -1.1528F, 2, 4, 2, -0.1F));

        Hair45 = new ModelRenderer(this);
        Hair45.setRotationPoint(-0.5F, 0.1F, -2.0F);
        BackHair3.addChild(Hair45);
        setRotationAngle(Hair45, -1.0264F, 0.2635F, 0.1564F);
        Hair45.cubeList.add(new ModelBox(Hair45, 75, 2, -1.0F, -4.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair46 = new ModelRenderer(this);
        Hair46.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair45.addChild(Hair46);
        setRotationAngle(Hair46, 0.5672F, 0.0F, 0.0F);
        Hair46.cubeList.add(new ModelBox(Hair46, 75, 2, -1.0F, -4.4758F, -1.1528F, 2, 5, 2, -0.1F));

        Hair47 = new ModelRenderer(this);
        Hair47.setRotationPoint(-2.0F, 1.4443F, -1.5512F);
        BackHair3.addChild(Hair47);
        setRotationAngle(Hair47, 1.405F, -0.3378F, 0.2042F);
        Hair47.cubeList.add(new ModelBox(Hair47, 75, 2, -1.0F, 0.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair48 = new ModelRenderer(this);
        Hair48.setRotationPoint(0.0F, 4.0F, 0.0F);
        Hair47.addChild(Hair48);
        setRotationAngle(Hair48, -0.5672F, 0.0F, 0.0F);
        Hair48.cubeList.add(new ModelBox(Hair48, 75, 2, -1.0F, -0.5242F, -1.1528F, 2, 4, 2, -0.1F));

        Hair49 = new ModelRenderer(this);
        Hair49.setRotationPoint(-0.5F, 1.4443F, -1.5512F);
        BackHair3.addChild(Hair49);
        setRotationAngle(Hair49, 1.405F, 0.3378F, -0.2042F);
        Hair49.cubeList.add(new ModelBox(Hair49, 75, 2, -1.0F, 0.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair50 = new ModelRenderer(this);
        Hair50.setRotationPoint(0.0F, 4.0F, 0.0F);
        Hair49.addChild(Hair50);
        setRotationAngle(Hair50, -0.5672F, 0.0F, 0.0F);
        Hair50.cubeList.add(new ModelBox(Hair50, 75, 2, -1.0F, -0.5242F, -1.1528F, 2, 4, 2, -0.1F));

        FrontHairMain = new ModelRenderer(this);
        FrontHairMain.setRotationPoint(0.0F, -9.25F, -2.0F);
        bipedHead.addChild(FrontHairMain);


        FrontHair3 = new ModelRenderer(this);
        FrontHair3.setRotationPoint(0.0F, 0.0F, 0.0F);
        FrontHairMain.addChild(FrontHair3);
        setRotationAngle(FrontHair3, -0.5672F, 0.0F, 0.0F);


        Hair9 = new ModelRenderer(this);
        Hair9.setRotationPoint(0.0F, 1.0121F, 0.6448F);
        FrontHair3.addChild(Hair9);
        setRotationAngle(Hair9, 0.0F, 0.0F, 1.8413F);
        Hair9.cubeList.add(new ModelBox(Hair9, 75, 2, -1.0F, 0.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair10 = new ModelRenderer(this);
        Hair10.setRotationPoint(0.0F, 4.1687F, 0.1075F);
        Hair9.addChild(Hair10);
        setRotationAngle(Hair10, 0.0F, 0.0F, 0.3054F);
        Hair10.cubeList.add(new ModelBox(Hair10, 75, 2, -1.0463F, -0.4694F, -1.1075F, 2, 4, 2, 0.0F));

        Hair11 = new ModelRenderer(this);
        Hair11.setRotationPoint(0.0F, 1.0121F, 0.6448F);
        FrontHair3.addChild(Hair11);
        setRotationAngle(Hair11, 0.0F, 0.0F, -1.8413F);
        Hair11.cubeList.add(new ModelBox(Hair11, 75, 2, -1.0F, 0.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair12 = new ModelRenderer(this);
        Hair12.setRotationPoint(0.0F, 4.0F, 0.0F);
        Hair11.addChild(Hair12);
        setRotationAngle(Hair12, 0.0F, 0.0F, -0.3054F);
        Hair12.cubeList.add(new ModelBox(Hair12, 75, 2, -0.9537F, -0.3007F, -1.0F, 2, 4, 2, 0.0F));

        FrontHair2 = new ModelRenderer(this);
        FrontHair2.setRotationPoint(0.0F, 1.0F, -1.0F);
        FrontHairMain.addChild(FrontHair2);
        setRotationAngle(FrontHair2, 0.0436F, 0.0F, 0.0F);


        Hair5 = new ModelRenderer(this);
        Hair5.setRotationPoint(0.0F, 0.0F, 0.0F);
        FrontHair2.addChild(Hair5);
        setRotationAngle(Hair5, 0.0436F, 0.0F, -1.6144F);
        Hair5.cubeList.add(new ModelBox(Hair5, 75, 2, -1.0F, -4.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair6 = new ModelRenderer(this);
        Hair6.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair5.addChild(Hair6);
        setRotationAngle(Hair6, 0.0F, 0.0F, -0.3054F);
        Hair6.cubeList.add(new ModelBox(Hair6, 75, 2, -1.0463F, -3.6993F, -1.0F, 2, 4, 2, -0.1F));

        Hair7 = new ModelRenderer(this);
        Hair7.setRotationPoint(0.0F, 0.0F, 0.0F);
        FrontHair2.addChild(Hair7);
        setRotationAngle(Hair7, 0.0436F, 0.0F, 1.6144F);
        Hair7.cubeList.add(new ModelBox(Hair7, 75, 2, -1.0F, -4.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair8 = new ModelRenderer(this);
        Hair8.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair7.addChild(Hair8);
        setRotationAngle(Hair8, 0.0F, 0.0F, 0.3054F);
        Hair8.cubeList.add(new ModelBox(Hair8, 75, 2, -0.9537F, -3.6993F, -1.0F, 2, 4, 2, -0.1F));

        FrontHair = new ModelRenderer(this);
        FrontHair.setRotationPoint(0.0F, 2.0F, -3.0F);
        FrontHairMain.addChild(FrontHair);
        setRotationAngle(FrontHair, 0.0436F, 0.0F, 0.0F);


        Hair = new ModelRenderer(this);
        Hair.setRotationPoint(0.0F, 0.0F, 0.0F);
        FrontHair.addChild(Hair);
        setRotationAngle(Hair, 0.0873F, 0.0F, -1.8762F);
        Hair.cubeList.add(new ModelBox(Hair, 75, 2, -1.0F, -4.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair2 = new ModelRenderer(this);
        Hair2.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair.addChild(Hair2);
        setRotationAngle(Hair2, 0.0F, 0.0F, -0.3054F);
        Hair2.cubeList.add(new ModelBox(Hair2, 75, 2, -1.0463F, -2.6993F, -1.0F, 2, 3, 2, -0.1F));

        Hair3 = new ModelRenderer(this);
        Hair3.setRotationPoint(0.0F, 0.0F, 0.0F);
        FrontHair.addChild(Hair3);
        setRotationAngle(Hair3, 0.0873F, 0.0F, 1.8762F);
        Hair3.cubeList.add(new ModelBox(Hair3, 75, 2, -1.0F, -4.0F, -1.0F, 2, 4, 2, 0.01F));

        Hair4 = new ModelRenderer(this);
        Hair4.setRotationPoint(0.0F, -4.0F, 0.0F);
        Hair3.addChild(Hair4);
        setRotationAngle(Hair4, 0.0F, 0.0F, 0.3054F);
        Hair4.cubeList.add(new ModelBox(Hair4, 75, 2, -0.9537F, -2.6993F, -1.0F, 2, 3, 2, -0.1F));

        bipedBody = new ModelRenderer(this);
        bipedBody.setRotationPoint(0.0F, -8.0F, 0.0F);
        bipedBody.cubeList.add(new ModelBox(bipedBody, 0, 18, -7.0F, 0.0F, -2.7F, 14, 8, 7, 0.0F));

        Body2 = new ModelRenderer(this);
        Body2.setRotationPoint(0.0F, 8.0F, 0.0F);
        bipedBody.addChild(Body2);
        Body2.cubeList.add(new ModelBox(Body2, 0, 34, -5.5F, -1.8F, -2.9F, 11, 6, 6, 0.0F));

        Chest = new ModelRenderer(this);
        Chest.setRotationPoint(0.0F, 0.0F, 0.0F);
        Body2.addChild(Chest);
        Chest.cubeList.add(new ModelBox(Chest, 35, 34, -6.5F, -6.8F, -3.8F, 13, 5, 2, 0.0F));

        Body3 = new ModelRenderer(this);
        Body3.setRotationPoint(0.0F, 0.0F, 0.0F);
        Body2.addChild(Body3);
        Body3.cubeList.add(new ModelBox(Body3, 0, 48, -6.5F, 4.0F, -3.1F, 13, 5, 7, 0.0F));

        Cloth = new ModelRenderer(this);
        Cloth.setRotationPoint(0.0F, 15.5F, 0.8F);
        Body3.addChild(Cloth);


        Cloth_r1 = new ModelRenderer(this);
        Cloth_r1.setRotationPoint(0.1F, 7.2F, -0.8F);
        Cloth.addChild(Cloth_r1);
        setRotationAngle(Cloth_r1, 0.0698F, 0.0F, 0.0F);
        Cloth_r1.cubeList.add(new ModelBox(Cloth_r1, 90, 46, -6.6F, -15.5F, 1.0F, 13, 10, 4, 0.01F));

        bipedRightArm = new ModelRenderer(this);
        bipedRightArm.setRotationPoint(-7.4F, 2.5F, 0.3F);
        bipedBody.addChild(bipedRightArm);
        bipedRightArm.cubeList.add(new ModelBox(bipedRightArm, 66, 25, -6.0F, -3.0F, -3.5F, 7, 5, 7, -0.1F));

        ArmR2 = new ModelRenderer(this);
        ArmR2.setRotationPoint(5.7F, 7.5F, -0.3F);
        bipedRightArm.addChild(ArmR2);
        ArmR2.cubeList.add(new ModelBox(ArmR2, 67, 38, -11.3F, -5.8F, -2.8F, 6, 5, 6, 0.0F));

        ArmR3 = new ModelRenderer(this);
        ArmR3.setRotationPoint(1.6F, 2.2F, -0.8F);
        ArmR2.addChild(ArmR3);
        setRotationAngle(ArmR3, -0.2276F, 0.0F, 0.0F);


        ArmR3_r1 = new ModelRenderer(this);
        ArmR3_r1.setRotationPoint(-9.7F, 1.0F, 0.8F);
        ArmR3.addChild(ArmR3_r1);
        setRotationAngle(ArmR3_r1, 0.0436F, 0.0F, 0.0F);
        ArmR3_r1.cubeList.add(new ModelBox(ArmR3_r1, 67, 50, -3.0F, -4.7F, -3.3F, 6, 8, 5, 0.0F));

        bipedLeftArm = new ModelRenderer(this);
        bipedLeftArm.setRotationPoint(7.4F, 2.5F, 0.3F);
        bipedLeftArm.mirror = true;
        bipedBody.addChild(bipedLeftArm);
        bipedLeftArm.cubeList.add(new ModelBox(bipedLeftArm, 66, 25, -1.0F, -3.0F, -3.5F, 7, 5, 7, -0.1F));

        ArmL2 = new ModelRenderer(this);
        ArmL2.setRotationPoint(-5.7F, 7.5F, -0.3F);
        ArmL2.mirror = true;
        bipedLeftArm.addChild(ArmL2);
        ArmL2.cubeList.add(new ModelBox(ArmL2, 67, 38, 5.3F, -5.8F, -2.8F, 6, 5, 6, 0.0F));

        ArmL3 = new ModelRenderer(this);
        ArmL3.setRotationPoint(-1.3F, 2.2F, -0.8F);
        ArmL3.mirror = true;
        ArmL2.addChild(ArmL3);
        setRotationAngle(ArmL3, -0.182F, 0.0F, 0.0F);
        ArmL3.cubeList.add(new ModelBox(ArmL3, 67, 50, 6.4F, -3.7F, -2.5F, 6, 8, 5, 0.0F));

        bipedRightLeg = new ModelRenderer(this);
        bipedRightLeg.setRotationPoint(-3.0F, 17.0F, 0.0F);
        bipedBody.addChild(bipedRightLeg);
        bipedRightLeg.cubeList.add(new ModelBox(bipedRightLeg, 41, 42, -3.0F, 0.0F, -3.0F, 6, 15, 6, 0.0F));

        bipedLeftLeg = new ModelRenderer(this);
        bipedLeftLeg.setRotationPoint(3.0F, 17.0F, 0.0F);
        bipedLeftLeg.mirror = true;
        bipedBody.addChild(bipedLeftLeg);
        bipedLeftLeg.cubeList.add(new ModelBox(bipedLeftLeg, 41, 42, -3.0F, 0.0F, -3.0F, 6, 15, 6, 0.0F));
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

