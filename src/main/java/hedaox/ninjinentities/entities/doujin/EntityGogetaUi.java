package hedaox.ninjinentities.entities.doujin;

import JinRyuu.DragonBC.common.Items.ItemsDBC;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import hedaox.ninjinentities.config.ModConfig;
import hedaox.ninjinentities.entities.EntityDBCNinjin;
import hedaox.ninjinentities.event.DodgeSystem;
import hedaox.ninjinentities.lib.ModVars;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class EntityGogetaUi extends EntityDBCNinjin {

    // 闪避系统实例
    private final DodgeSystem dodgeSystem = new DodgeSystem(this);

    // 反击概率缓存（原先误用了 GokuUIM 的配置项）
    private final float counterChance = (float)(ModConfig.GogetaUICounterChance / 100.0);

	public int randomSoundDelay = 0;

	public EntityGogetaUi(World par1World) {
		super(par1World, 100, MindState.AGGRESSIVE, true, true, new byte[]{3, 3, 1, 6, 5, 2}, new byte[]{2, 2, 2, 2, 2, 7}, 255.0F, 255.0F, 255.0F, false, true,225.0F, 225.0F, 225.0F);
		this.experienceValue = 80;
		this.setSize(0.6F,1.8F);

        // 初始化闪避参数
        this.dodgeSystem.dodge = (int)ModConfig.GogetaUIDodgeRate;
        this.dodgeSystem.strikeBack = (int)ModConfig.GogetaUICounterChance;
    }

	protected void applyEntityAttributes() {
		super.applyEntityAttributes();
		getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(
				90000.0D);
		getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(
				9000.0D);
	}

    @Override
    public boolean attackEntityFrom(DamageSource source, float damage) {
        if (dodgeSystem.tryDodge(source.getEntity())) {
            tryCounterAttack(source.getEntity());
            return false;
        }
        return super.attackEntityFrom(source, damage);
    }

    private void tryCounterAttack(Entity attacker) {
        NBTTagCompound nbt = this.getEntityData();
        if (nbt.hasKey("jrmcSpawnInitiatedCAT") &&
            attacker instanceof EntityPlayer &&
            DodgeSystem.RANDOM.nextFloat() < counterChance) {

            double attackDamage = nbt.getDouble("jrmcSpawnInitiatedCAT");
            dodgeSystem.performCounterAttack(attacker, attackDamage);
        }
    }

    @Override
    public boolean attackEntityAsMob(Entity target) {
        this.swingItem();
        return super.attackEntityAsMob(target);
    }

	@SideOnly(Side.CLIENT)
	public String getTexture() {
		return ModVars.MOD_ID + ":textures/entity/gogetaUi.png";
	}

	public boolean getCanSpawnHere() {
		return (this.worldObj.checkNoEntityCollision(this.boundingBox))
				&& (this.worldObj.getCollidingBoundingBoxes(this,
						this.boundingBox).isEmpty())
				&& (!this.worldObj.isAnyLiquid(this.boundingBox));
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
