package hedaox.ninjinentities.entities.DBZ;

import JinRyuu.DragonBC.common.Items.ItemsDBC;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import hedaox.ninjinentities.entities.EntityDBCNinjin;
import hedaox.ninjinentities.lib.ModVars;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;

public class EntityGotenks extends EntityDBCNinjin {

	public int randomSoundDelay = 0;

	public EntityGotenks(World par1World) {
		super(par1World, 85, MindState.NEUTRAL, true, false, new byte[]{3, 3, 1, 6}, new byte[]{2, 7, 7, 7});
		this.experienceValue = 80;
		this.setSize(0.45F,1.35F);
	}

	protected void applyEntityAttributes() {
		super.applyEntityAttributes();
		getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(
				7500.0D);
		getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(
				750.0D);
	}

	@SideOnly(Side.CLIENT)
	public String getTexture() {
		return ModVars.MOD_ID + ":textures/entity/gotrunks.png";
	}

	protected void dropFewItems(boolean par1, int par2) {
		int var3 = this.rand.nextInt(2 + par2);
		for (int var4 = 0; var4 < var3; var4++) {
			if (17 < ItemsDBC.ItemsOutfit1.length) dropItem(ItemsDBC.ItemsOutfit1[17], 1);
		}
		var3 = this.rand.nextInt(2 + par2);
		for (int var4 = 0; var4 < var3; var4++) {
			if (17 < ItemsDBC.ItemsOutfit2.length) dropItem(ItemsDBC.ItemsOutfit2[17], 1);
		}
		var3 = this.rand.nextInt(2 + par2);
		for (int var4 = 0; var4 < var3; var4++) {
			if (17 < ItemsDBC.ItemsOutfit3.length) dropItem(ItemsDBC.ItemsOutfit3[17], 1);
		}
	}
}
