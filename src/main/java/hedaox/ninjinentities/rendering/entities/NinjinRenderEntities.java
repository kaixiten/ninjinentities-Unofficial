package hedaox.ninjinentities.rendering.entities;

import JinRyuu.DragonBC.common.Npcs.*;
import JinRyuu.DragonBC.common.Npcs.ModelWhis;
import JinRyuu.DragonBC.common.Npcs.dbsbroly.ModelDBSBrolyNormal;
import cpw.mods.fml.client.registry.RenderingRegistry;
import hedaox.ninjinentities.entities.DAIMA.*;
import hedaox.ninjinentities.entities.DB.*;
import hedaox.ninjinentities.entities.DBAF.EntityGokuSsj5;
import hedaox.ninjinentities.entities.DBAF.EntityXicor;
import hedaox.ninjinentities.entities.DBAF.EntityXicorSsj;
import hedaox.ninjinentities.entities.DBGT.*;
import hedaox.ninjinentities.entities.DBGT.EntityDragon;
import hedaox.ninjinentities.entities.DBS.*;
import hedaox.ninjinentities.entities.DBS.EntityHit;
import hedaox.ninjinentities.entities.DBS.EntityMonaka;
import hedaox.ninjinentities.entities.DBS.EntityPiccolo2;
import hedaox.ninjinentities.entities.DBS.EntityVegetaCopy;
import hedaox.ninjinentities.entities.DBS.EntityVegetaCopyBlue;
import hedaox.ninjinentities.entities.DBS.EntityWhis;
import hedaox.ninjinentities.entities.DBZ.*;
import hedaox.ninjinentities.entities.DBZ.EntityGoku2;
import hedaox.ninjinentities.entities.DBZ.EntityPiccolo;
import hedaox.ninjinentities.entities.DBZ.EntityVegeta2;
import hedaox.ninjinentities.entities.DBZ.EntityVegeta3;
import hedaox.ninjinentities.entities.EntityAura;
import hedaox.ninjinentities.entities.IF.EntityBlockGohanUltimate;
import hedaox.ninjinentities.entities.IF.EntityGohanSsj4;
import hedaox.ninjinentities.entities.Movies.*;
import hedaox.ninjinentities.entities.XENO.*;
import hedaox.ninjinentities.entities.doujin.*;
import hedaox.ninjinentities.models.*;
import hedaox.ninjinentities.models.ModelVegeta;

/**
 * Ninjin 实体渲染注册表。
 * <p>
 * 分类、分组和顺序都与 {@code hedaox.ninjinentities.entities.NinjinEntities} 一一对应，
 * 方便两边对照着加人；分类依据同样是被渲染实体所在的 entities 子包，而不是角色出处。
 * <p>
 * 模型参数里第一个数字是整体缩放（1.0F = 原大小），最后一个浮点是阴影大小。
 * {@link EntityAura} 是纯客户端光环特效，实体本身不注册，只有渲染器。
 */
public class NinjinRenderEntities {
	public static void init()
	{
		// ===== DB（龙珠 无印） =====
		// -- 孙悟空（幼年） --
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuKid1.class, new RenderNinjin(new ModelGeneral1(0.6F),0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuKid2.class, new RenderNinjin(new ModelGeneral1(0.65F), 0.5F));
		// -- 克林（幼年） --
		RenderingRegistry.registerEntityRenderingHandler(EntityKrillinKid1.class, new RenderNinjin(new ModelNPCNormalScale(0.575F, 0.575F, 0.575F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKrillinKid2.class, new RenderNinjin(new ModelNPCNormalScale(0.625F, 0.625F, 0.625F), 0.5F));
		// -- 雅木茶 --
		RenderingRegistry.registerEntityRenderingHandler(EntityYamcha1.class, new RenderNinjin(new ModelYamcha1(1.0F), 0.5F));
		// -- 龟仙人 --
		RenderingRegistry.registerEntityRenderingHandler(EntityRoshi.class, new RenderNinjin(new ModelRoshi(), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityRoshiBuff.class, new RenderNinjin(new ModelNPCNormalScale(1.1F, 1.05F, 1.1F), 0.5F));
		// -- 饺子 --
		RenderingRegistry.registerEntityRenderingHandler(EntityChiaotzu1.class, new RenderNinjin(new ModelNPCNormalScale(0.6F, 0.6F, 0.6F), 0.5F));
		// -- 比克大魔王 --
		RenderingRegistry.registerEntityRenderingHandler(EntityPiccoloDaimaoOld.class, new RenderNinjin(new ModelNPCNormalCape(1.1F,1.1F,1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityPiccoloDaimaoYoung.class, new RenderNinjin(new ModelNPCNormalScale(1.1F,1.1F, 1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityPiccoloDaimaoYoung2.class, new RenderNinjin(new ModelNPCNormalScale(1.1F, 1.1F, 1.1F), 0.5F));
		// -- 桃白白（人造人） --
		RenderingRegistry.registerEntityRenderingHandler(EntityCyborgTaopaipai.class, new RenderNinjin(new ModelNPCNormal(), 0.5F));
		// -- 巨猿 --
		RenderingRegistry.registerEntityRenderingHandler(EntityOozaru.class, new RenderNinjin(new ModelOozaru(2.3F), 0.5F));
		// -- 波波先生 --
		RenderingRegistry.registerEntityRenderingHandler(EntityMrpopo.class, new RenderNinjin(new ModelNPCNormalScale(1.15F, 0.9F, 1.15F), 0.5F));
		// ===== DBZ（龙珠Z） =====
		// -- 孙悟空 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGoku1.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGoku2.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGoku2Kaioken.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuArmor.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuArmorSsj.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokunoweight.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsj.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsj2.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsj3.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuYardrat.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuYardratSsj.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		// -- 孙悟饭 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanKid1.class, new RenderNinjin(new ModelGohanKid1(0.55F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanKid2.class, new RenderNinjin(new ModelGohanKid2(0.6F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanKid3.class, new RenderNinjin(new ModelGohanKid1(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanKidArmor.class, new RenderNinjin(new ModelGohanKidArmor(0.6F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanTeen.class, new RenderNinjin(new ModelGohanTeen(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanTeenArmor.class, new RenderNinjin(new ModelGohanTeen(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanTeenArmorSsj.class, new RenderNinjin(new ModelGohanTeen(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanTeenSsj.class, new RenderNinjin(new ModelGohanTeen(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanTeenSsj2.class, new RenderNinjin(new ModelGohanTeenSsj2(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanAdult.class, new RenderNinjin(new ModelGohanAdult(0.9778F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanAdultSsj.class, new RenderNinjin(new ModelGohanAdult(0.9778F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanAdultSsj2.class, new RenderNinjin(new ModelGohanAdultSsj2(0.9778F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanUltimate.class, new RenderNinjin(new ModelGeneral2(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanHighSchool.class, new RenderNinjin(new ModelGeneral3(0.9778F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanSsjHighSchool.class, new RenderNinjin(new ModelGeneral3(0.9778F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanSaiyamanSsj.class, new RenderNinjin(new ModelGeneral3(0.9778F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanSaiyamanSsj2.class, new RenderNinjin(new ModelGeneral2(0.9778F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityFutureGohan.class, new RenderNinjin(new ModelGeneral3(0.89F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityFutureGohan2.class, new RenderNinjin(new ModelGeneral3(0.89F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityFutureGohanSsj.class, new RenderNinjin(new ModelGeneral2(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityFutureGohan2Ssj.class, new RenderNinjin(new ModelGeneral2(0.9F), 0.5F));
		// -- 贝吉塔 --
		RenderingRegistry.registerEntityRenderingHandler(EntityVegeta0.class, new RenderNinjin(new ModelVegetaArmor(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegeta0Damaged.class, new RenderNinjin(new ModelVegetaArmorDamaged(0.9F,0.9F,0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegeta1.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegeta2.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegeta2Ssj.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegeta2Ssj2.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegeta3.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaMajin.class, new RenderNinjin(new ModelGeneral1(0.89F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaOozaru.class, new RenderNinjin(new ModelVegetaOozaru(2.3F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaSsj.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaSsjG2.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		// -- 特兰克斯 --
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksArmor.class, new RenderNinjin(new ModelTrunksArmor(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksArmorSsj.class, new RenderNinjin(new ModelTrunksArmorSsj(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksArmorSsjG2.class, new RenderNinjin(new ModelTrunksArmorSsj(1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksArmorSsjG3.class, new RenderNinjin(new ModelTrunksArmorSsjG3(1.2F), 0.55F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksFutur.class, new RenderNinjin(new ModelTrunks(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksFuturSsj.class, new RenderNinjin(new ModelTrunksSsj(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksKid.class, new RenderNinjin(new ModelTrunks(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksKidSsj.class, new RenderNinjin(new ModelTrunksSsj(0.65F), 0.5F));
		// -- 孙悟天 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGoten.class, new RenderNinjin(new ModelGeneral1(0.6F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGotenSsj.class, new RenderNinjin(new ModelGeneral1(0.6F), 0.5F));
		// -- 悟天克斯 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGotenks.class, new RenderNinjin(new ModelGotenks(0.75F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGotenksSsj.class, new RenderNinjin(new ModelGotenks(0.75F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGotenksSsj3.class, new RenderNinjin(new ModelGotenksSsj3(0.75F), 0.5F));
		// -- 比克 --
		RenderingRegistry.registerEntityRenderingHandler(EntityPiccolo.class, new RenderNinjin(new ModelRaditz(), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityPiccoloInjury.class, new RenderNinjin(new ModelNamekian(1.0F, 1.0F, 1.0F), 0.5F));
		// -- 内鲁 --
		RenderingRegistry.registerEntityRenderingHandler(EntityNail.class, new RenderNinjin(new ModelNamekian(1.0F, 1.0F,1.0F), 0.5F));
		// -- 克林 --
		RenderingRegistry.registerEntityRenderingHandler(EntityKrillin1.class, new RenderNinjin(new ModelNPCNormalScale(0.8F, 0.8F, 0.8F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKrillin2.class, new RenderNinjin(new ModelNPCNormalArmor(0.8F, 0.8F, 0.8F), 0.5F));
		// -- 饺子 --
		RenderingRegistry.registerEntityRenderingHandler(EntityChiaotzu2.class, new RenderNinjin(new ModelNPCNormalScale(0.6F, 0.6F, 0.6F), 0.5F));
		// -- 雅木茶 --
		RenderingRegistry.registerEntityRenderingHandler(EntityYamcha2.class, new RenderNinjin(new ModelYamcha1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityYamcha3.class, new RenderNinjin(new ModelYamcha2(1.0F), 0.5F));
		// -- 贝吉特 --
		RenderingRegistry.registerEntityRenderingHandler(EntityVegeto.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetoSsj.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetoSsjKisword.class, new RenderNinjin(new ModelVegetoKisword(0.91F), 0.5F));
		// -- 沙鲁 --
		RenderingRegistry.registerEntityRenderingHandler(EntityCell4Ninjin.class, new RenderNinjin(new ModelRaditz(), 0.5F));
		// -- 弗利萨 --
		RenderingRegistry.registerEntityRenderingHandler(EntityFreeza5Damaged.class, new RenderNinjin(new ModelFreeza5Damaged(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityFreeza6Damaged.class, new RenderNinjin(new ModelFreeza6Damaged(1.0F,1.0F,1.0F), 0.5F));
		// -- 赛亚人 / 弗利萨军 --
		RenderingRegistry.registerEntityRenderingHandler(EntityRaditz.class, new RenderNinjin(new ModelRaditzNinjin(1.05F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityNappa.class, new RenderNinjin(new ModelNPCNormalArmor(1.125F,1.1F,1.125F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityNappaDamaged.class, new RenderNinjin(new ModelNappaArmor(1.125F,1.1F,1.125F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGinyuGoku.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityRecoomeDamaged.class, new RenderNinjin(new ModelRaditz(), 0.5F));
		// -- 魔人布欧篇 --
		RenderingRegistry.registerEntityRenderingHandler(EntityMajinSoldier1.class, new RenderNinjin(new ModelMajinSoldier(1.1F,1.1F,1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityMajinSoldier2.class, new RenderNinjin(new ModelMajinSoldier(0.9F,0.9F,0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntitySpopovich.class, new RenderNinjin(new ModelNPCNormalScale(1.15F, 1.1F, 1.15F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityYamu.class, new RenderNinjin(new ModelNPCNormalScale(0.95F,1.0F,0.95F), 0.5F));
		// -- 界王神 / 其他 --
		RenderingRegistry.registerEntityRenderingHandler(EntityKaioshin.class, new RenderNinjin(new ModelKaioshin(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKibito.class, new RenderNinjin(new ModelKibito(1.0F), 2.0F));
		RenderingRegistry.registerEntityRenderingHandler(EntityoldKaioshin.class, new RenderNinjin(new ModeloldKaioshin(1.0F), 2.0F));
		RenderingRegistry.registerEntityRenderingHandler(EntityHercule.class, new RenderNinjin(new ModelNPCNormal(), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityMasterBaba.class, new RenderNinjin(new ModelBaba(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityPikkon.class, new RenderNinjin(new Modelpikkon(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityPorungaNinjin.class, new RenderNinjin(new ModelPorungaNinjin(6.0F), 0.5F));
		// ===== Movies（剧场版） =====
		// -- 加里克Jr. --
		RenderingRegistry.registerEntityRenderingHandler(EntityGarlicJr.class, new RenderNinjin(new ModelGarlicJr(0.65F,0.65F,0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGarlicJrSuper.class, new RenderNinjin(new ModelGarlicJrSuper(1.15F,1.1F,1.15F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGinger.class, new RenderNinjin(new ModelGinger(0.85F,0.85F,0.85F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityNicky.class, new RenderNinjin(new ModelNicky(0.9F,1.0F,0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntitySansho.class, new RenderNinjin(new ModelSansho(1.15F,1.1F,1.15F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityAngila.class, new RenderNinjin(new ModelAngila(1.15F,1.15F,1.15F), 0.5F));
		// -- 威洛博士 --
		RenderingRegistry.registerEntityRenderingHandler(EntityDrWheelo.class, new RenderNinjin(new ModelDrWheelo(1.2F,1.2F,1.2F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityEbifurya.class, new RenderNinjin(new ModelEbifurya(1.3F,1.3F,1.3F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKishime.class, new RenderNinjin(new ModelKishime(0.9F,0.9F,0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityMisokatsun.class, new RenderNinjin(new ModelMisokatsun(1.45F,1.35F,1.45F), 0.5F));
		// -- 达列斯 --
		RenderingRegistry.registerEntityRenderingHandler(EntityTurles1.class, new RenderNinjin(new ModelTurles1(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTurles2.class, new RenderNinjin(new ModelTurles2(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTurles3.class, new RenderNinjin(new ModelTurles3(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityAmond.class, new RenderNinjin(new ModelAmond(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityCacao.class, new RenderNinjin(new ModelCacao(1.05F,1.05F,1.05F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDaiz.class, new RenderNinjin(new ModelDaiz(0.95F,0.95F,0.95F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityRasin.class, new RenderNinjin(new ModelRasinLakasei(0.75F,0.7F,0.75F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityLakasei.class, new RenderNinjin(new ModelRasinLakasei(0.7F,0.65F,0.7F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBiomen.class, new RenderNinjin(new ModelBiomen(0.7F,0.7F,0.7F), 0.5F));
		// -- 史拉格 --
		RenderingRegistry.registerEntityRenderingHandler(EntitySlugOld.class, new RenderNinjin(new ModelSlugOld(1.1F,1.05F,1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntitySlugYoung.class, new RenderNinjin(new ModelSlugYoung(1.1F,1.1F,1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntitySlugGiant.class, new RenderNinjin(new ModelSlugGiant(2.2F,2.2F,2.2F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntitySlugSoldier.class, new RenderNinjin(new ModelSlugSoldier(0.9F,0.9F,0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityMedamatcha.class, new RenderNinjin(new ModelMedamatcha(0.95F,0.9F,0.95F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityMedamatchaClone.class, new RenderNinjin(new ModelMedamatcha(0.5F,0.45F,0.5F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityWings.class, new RenderNinjin(new ModelWings(1.1F,1.0F,1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityZeeun.class, new RenderNinjin(new ModelZeeun(1.1F,1.1F,1.1F), 0.5F));
		// -- 古拉 --
		RenderingRegistry.registerEntityRenderingHandler(EntityCooler.class, new RenderNinjin(new ModelCooler(0.95F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityCoolerFifthForm.class, new RenderNinjin(new ModelCoolerFifthForm(1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityCoolerMetal.class, new RenderNinjin(new ModelCooler(0.95F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityCoolerMetalTrueForm.class, new RenderNinjin(new ModelCoolerMetalRealForm(1.8F,1.8F,1.8F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntitySalza.class, new RenderNinjin(new ModelSalza(0.9F,0.9F,0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDore.class, new RenderNinjin(new ModelDore(1.05F,1.0F,1.05F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityNeiz.class, new RenderNinjin(new ModelNeiz(1.1F,1.15F,1.1F), 0.5F));
		// -- 人造人 13 / 14 / 15 号 --
		RenderingRegistry.registerEntityRenderingHandler(EntityAndroid13.class, new RenderNinjin(new ModelAndroid13(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityAndroid13Super.class, new RenderNinjin(new ModelAndroid13Super(1.2F,1.2F,1.2F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityAndroid14.class, new RenderNinjin(new ModelAndroid14(1.1F,1.1F,1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityAndroid15.class, new RenderNinjin(new ModelAndroid15(0.85F,0.85F,0.85F), 0.5F));
		// -- 布罗利 --
		RenderingRegistry.registerEntityRenderingHandler(EntityBrolyZBase.class, new RenderNinjin(new ModelDBSBrolyNormal(), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBrolyZSsj.class, new RenderNinjin(new ModelDBSBrolyNormal(), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBrolyZLSsj.class, new RenderNinjin(new ModelBrolyZLSsj(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBrolyZ2Ssj.class, new RenderNinjin(new ModelBrolyZLSsj(0.95F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBrolyZBio.class, new RenderNinjin(new ModelBrolyZBio(1.25F,1.25f,1.25f), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityParagus.class, new RenderNinjin(new ModelParagus(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityParagusSoldier.class, new RenderNinjin(new ModelNPCNormalScale(0.9F,0.9F,0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityMoah.class, new RenderNinjin(new ModelMoah(0.95F,0.95F,0.95F), 0.5F));
		// -- 波杰克 --
		RenderingRegistry.registerEntityRenderingHandler(EntityBojack.class, new RenderNinjin(new ModelBojack(1.1F,1.1F,1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBojackSuper.class, new RenderNinjin(new ModelBojack(1.2F,1.15F,1.2F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityZangya.class, new RenderNinjin(new ModelZangya(0.85F,0.85F,0.85F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBujin.class, new RenderNinjin(new ModelBujin(0.75F,0.75F,0.75F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKogu.class, new RenderNinjin(new ModelKogu(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKoguSuper.class, new RenderNinjin(new ModelKogu(1.1F,1.0F,1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityAngol.class, new RenderNinjin(new ModelAngol(0.9F,0.9F,0.9F), 0.5F));
		// -- 邪念波 --
		RenderingRegistry.registerEntityRenderingHandler(EntityJanemba.class, new RenderNinjin(new ModelJanemba(1.1F,1.1F,1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityJanembaSuper.class, new RenderNinjin(new ModelJanembaSuper(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityHoi.class, new RenderNinjin(new ModelHoi(0.75F,0.75F,0.75F), 0.5F));
		// -- 希尔德刚 --
		RenderingRegistry.registerEntityRenderingHandler(EntityHirudegarnPre.class, new RenderNinjin(new ModelHirudegarnPre(1.5F,1.5F,1.5F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityHirudegarnPost.class, new RenderNinjin(new ModelHirudegarnPost(1.5F,1.5F,1.5F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityHirudegarnUpper.class, new RenderNinjin(new ModelHirudegarnUpper(1.5F,1.5F,1.5F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityHirudegarnBottom.class, new RenderNinjin(new ModelHirudegarnBottom(1.5F,1.5F,1.5F), 0.5F));
		// -- 哈奇亚克 --
		RenderingRegistry.registerEntityRenderingHandler(EntityHatchiyack.class, new RenderNinjin(new ModelHatchiyack(1.2F,1.2F,1.2F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityHatchiyackSuper.class, new RenderNinjin(new ModelHatchiyackSuper(1.3F,1.3F,1.3F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityHatchiyackGiant.class, new RenderNinjin(new ModelHatchiyack(2.3F,2.3F,2.3F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityCyclopianGuard.class, new RenderNinjin(new ModelCyclopianGuard(1.3F,1.3F,1.3F), 0.5F));
		// -- 巴达克 --
		RenderingRegistry.registerEntityRenderingHandler(EntityBdkNinjin.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBdkssjNinjin.class, new RenderNinjin(new ModelGeneral1(0.91F), 0.5F));
		// -- 其他剧场版角色 --
		RenderingRegistry.registerEntityRenderingHandler(EntityAbo.class, new RenderNinjin(new ModelAboKado(0.95F,0.8F,0.95F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityAka.class, new RenderNinjin(new ModelAka(1.35F,1.2F,1.35F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKado.class, new RenderNinjin(new ModelAboKado(0.95F,0.8F,0.95F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityChilled.class, new RenderNinjin(new ModelRaditz(), 0.3F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBioWarrior1.class, new RenderNinjin(new ModelNPCNormalScale(1.25F, 0.8F, 1.25F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBioWarrior2.class, new RenderNinjin(new ModelNPCNormalScale(1.1F, 1.15F, 1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBioWarrior3.class, new RenderNinjin(new ModelNPCNormalScale(1.05F, 1.05F, 1.05F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBioWarrior4.class, new RenderNinjin(new ModelNPCNormalScale(0.85F, 0.85F, 0.85F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBioWarrior5.class, new RenderNinjin(new ModelNPCNormalScale(0.65F, 0.65F, 0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBioWarrior6.class, new RenderNinjin(new ModelNPCNormalScale(1.05F, 1.15F, 1.05F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityArbee.class, new RenderNinjin(new ModelPESSMonster1(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBido.class, new RenderNinjin(new ModelBido(1.05F,1.05F,1.05F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBudo.class, new RenderNinjin(new ModelPESSMonster3(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGure.class, new RenderNinjin(new ModelPESSMonster3(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityJiku.class, new RenderNinjin(new ModelPESSMonster1(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKawazu.class, new RenderNinjin(new ModelPESSMonster2(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKinkarn.class, new RenderNinjin(new ModelPESSMonster2(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityPonkarn.class, new RenderNinjin(new ModelPESSMonster2(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntitySkud.class, new RenderNinjin(new ModelPESSMonster3(1.0F,1.0F,1.0F), 0.5F));
		// ===== DBGT（龙珠GT） =====
		// -- 孙悟空 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGTgoku.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTgokuChild.class, new RenderNinjin(new ModelGeneral1(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTgokuSsj.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTgokuSsjChild.class, new RenderNinjin(new ModelGeneral1(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTgokuSsj2.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTgokuSsj2Child.class, new RenderNinjin(new ModelGeneral1(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTgokuSsj3.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTgokuSsj3Child.class, new RenderNinjin(new ModelGeneral1(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsj4.class, new RenderNinjin(new ModelGeneralSsj4(1.0F), 0.5F));
		// -- 贝吉塔 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGTvegeta.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTvegetaSsj.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTvegeta2.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTvegeta2Ssj.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTvegeta2Ssj2.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTvegetaSsj2.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaSsj4.class, new RenderNinjin(new ModelGeneralSsj4(1.0F), 0.5F));
		// -- 特兰克斯 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGTTrunks.class, new RenderNinjin(new ModelTrunks(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTTrunksSsj.class, new RenderNinjin(new ModelTrunksSsj(1.0F), 0.5F));
		// -- 孙悟天 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGTGoten.class, new RenderNinjin(new ModelGTGoten(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTGotenSsj.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		// -- 孙悟饭 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGTgohan.class, new RenderNinjin(new ModelGeneral2(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTgohan2.class, new RenderNinjin(new ModelGeneral2(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGTgohanSsj.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		// -- 悟吉塔 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGTGogetaSsj4.class, new RenderNinjin(new ModelGeneralSsj4(1.0F), 0.5F));
		// -- 贝比 --
		RenderingRegistry.registerEntityRenderingHandler(EntityBb.class, new RenderNinjin(new ModelDBCZed(3), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBb2.class, new RenderNinjin(new ModelDBCZed(3), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBbssj.class, new RenderNinjin(new ModelBbssj(1), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBbssj2.class, new RenderNinjin(new ModelBbssj2(1), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBbGoldOozaru.class, new RenderNinjin(new ModelbbGoldoozaru(2.3F), 0.5F));
		// -- 超级17号 --
		RenderingRegistry.registerEntityRenderingHandler(EntitySuper17.class, new RenderNinjin(new ModelSuperA17(1.0F,1.0F,1.0F), 0.5F));
		// -- 邪恶龙 --
		RenderingRegistry.registerEntityRenderingHandler(Entity2Stars.class, new RenderNinjin(new Model2stars(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entity3Stars.class, new RenderNinjin(new Model3or4stars(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entity4Stars.class, new RenderNinjin(new Model3or4stars(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entity4StarsFullPower.class, new RenderNinjin(new Model3or4stars(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entity5Stars.class, new RenderNinjin(new Model5Stars(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entity5StarsFullPower.class, new RenderNinjin(new Model5Stars(2.0F), 1.0F));
		RenderingRegistry.registerEntityRenderingHandler(Entity6Stars.class, new RenderNinjin(new Model6Stars(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entity6StarsTrueform.class, new RenderNinjin(new Model6StarsTrueform(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entity7Stars.class, new RenderNinjin(new Model7Stars(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entity7StarsPan.class, new RenderNinjin(new Model7StarsPan(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entity7StarsTrue.class, new RenderNinjin(new Model7StarsTrue(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entityomega.class, new RenderNinjin(new Modelomega(2), 3.0F));
		RenderingRegistry.registerEntityRenderingHandler(Entityomega2.class, new RenderNinjin(new Modelomega2(2), 3.0F));
		// -- 其他GT角色 --
		RenderingRegistry.registerEntityRenderingHandler(EntityDragon.class, new RenderNinjin(new ModelDragon(), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGoldOozaru.class, new RenderNinjin(new ModelOozaru(2.3F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityLedgic.class, new RenderNinjin(new ModelLedgic(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entityhetilierde.class, new RenderNinjin(new Modelhetilierde(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entitylierde.class, new RenderNinjin(new Modellierde(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entitylude.class, new RenderNinjin(new Modellude(2.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityludeFullPower.class, new RenderNinjin(new Modellude(2.0F), 0.5F));
		// ===== DBS（龙珠超） =====
		// -- 孙悟空 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSuper.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSuperSsj.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSuperSsjb.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsjg.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsjb.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsjbk.class, new RenderNinjin(new ModelGeneral1(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuUI.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuUIM.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		// -- 黑悟空 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuBlackR.class, new RenderNinjin(new ModelGokuBlackRose(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuBlackSsj.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		// -- 贝吉塔 --
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaSuper.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaSuperSsj.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaSuperSsjb.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaSsjg.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaSsjb.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaSsjbe.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaZw.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaCopy.class, new RenderNinjin(new ModelVegeta(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaCopyBlue.class, new RenderNinjin(new ModelVegeta(0.9F), 0.5F));
		// -- 孙悟饭 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanBeast.class, new RenderNinjin(new ModelGeneral2(0.9778F), 0.5F));
		// -- 合体 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGogeta.class, new RenderNinjin(new ModelGeneral2(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGogetaSsj.class, new RenderNinjin(new ModelGeneral2(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGogetaSsjb.class, new RenderNinjin(new ModelGeneral2(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetoSsjb.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetoSsjbKisword.class, new RenderNinjin(new ModelVegetoKisword(0.91F), 0.5F));
		// -- 比克 --
		RenderingRegistry.registerEntityRenderingHandler(EntityPiccolo2.class, new RenderNinjin(new ModelPiccolo2(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityPiccolo3.class, new RenderNinjin(new ModelPiccolo2(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityPiccolo4.class, new RenderNinjin(new ModelPiccolo4(1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityPiccolo5.class, new RenderNinjin(new ModelPiccolo4(2.5F), 0.5F));
		// -- 未来特兰克斯 --
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksFuturSuper.class, new RenderNinjin(new ModelTrunks(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksFuturSuperSsj.class, new RenderNinjin(new ModelTrunksSsj(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksFuturSuperSsj2.class, new RenderNinjin(new ModelTrunksSsj(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksFuturSuperSsjG3.class, new RenderNinjin(new ModelTrunksArmorSsjG3(1.2F), 0.55F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTrunksFuturSuperSsjRage.class, new RenderNinjin(new ModelTrunksSsj(1.0F), 0.5F));
		// -- 那美克星人 --
		RenderingRegistry.registerEntityRenderingHandler(EntityPilina.class, new RenderNinjin(new ModelNamekian(1.1F, 1.0F, 1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntitySaonel.class, new RenderNinjin(new ModelNamekian(1.0F,1.0F,1.0F), 0.5F));
		// -- 力量大会 --
		RenderingRegistry.registerEntityRenderingHandler(EntityHit.class, new RenderNinjin(new ModelNPCNormal(), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityMonaka.class, new RenderNinjin(new ModelNPCNormalScale(0.7F, 0.7F, 0.7F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBergamoNinjin.class, new RenderNinjin(new ModelTrioDanger(1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityLavenderNinjin.class, new RenderNinjin(new ModelTrioDanger(0.8F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityCocotteNinjin.class, new RenderNinjin(new ModelNPCNormalScale(0.85F,0.9F,0.85F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKahseralNinjin.class, new RenderNinjin(new ModelNPCNormalScale(1.0F,1.0F,1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKettle.class, new RenderNinjin(new ModelNPCNormalScale(1.05F,1.0F,1.05F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKnsi.class, new RenderNinjin(new ModelNPCNormalScale(0.9F,0.8F,0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTupper.class, new RenderNinjin(new ModelNPCNormalScale(1.1F,1.1F,1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVewon.class, new RenderNinjin(new ModelNPCNormalScale(1.05F,1.05F,1.05F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityZoire.class, new RenderNinjin(new ModelNPCNormalScale(0.5F,0.5F,0.5F), 0.5F));
		// -- 超级英雄篇 --
		RenderingRegistry.registerEntityRenderingHandler(EntityCellmax.class, new RenderNinjin(new ModelCellmax(2.3F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGamma1.class, new RenderNinjin(new ModelGamma1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGamma2.class, new RenderNinjin(new ModelGamma2(1.0F), 0.5F));
		// -- 魔罗 / 格兰诺拉 / 加斯篇 --
		RenderingRegistry.registerEntityRenderingHandler(EntityMara.class, new RenderNinjin(new ModelMara(2), 1.0F));
		RenderingRegistry.registerEntityRenderingHandler(EntityMara_Young.class, new RenderNinjin(new ModelYoung_mara(2), 1.0F));
		RenderingRegistry.registerEntityRenderingHandler(EntityMara_Fusion.class, new RenderNinjin(new ModelFusion_Mara(2), 1.0F));
		RenderingRegistry.registerEntityRenderingHandler(EntityJs.class, new RenderNinjin(new ModelRaditzNinjin(1.05F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityJs2.class, new RenderNinjin(new ModelRaditzNinjin(1.05F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityJsChild.class, new RenderNinjin(new ModelRaditzNinjin(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entityglnl.class, new RenderNinjin(new ModelRaditzNinjin(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entityglnl1.class, new RenderNinjin(new Modelglnl(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entityglnl2.class, new RenderNinjin(new Modelglnl(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entityglnl3.class, new RenderNinjin(new Modelglnl(1.0F), 0.5F));
		// -- 其他 --
		RenderingRegistry.registerEntityRenderingHandler(EntityWhis.class, new RenderNinjin(new ModelWhis(), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBlackFrieza.class, new RenderNinjin(new ModelFr4(), 0.5F));
		// ===== DBAF（龙珠AF 同人） =====
		// -- AF 角色 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsj5.class, new RenderNinjin(new ModelGeneralSsj4(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityXicor.class, new RenderNinjin(new ModelXicor(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityXicorSsj.class, new RenderNinjin(new ModelXicorSsj(1.05F), 0.5F));
		// ===== DAIMA（龙珠大魔） =====
		// -- 孙悟空 --
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAGoku.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAGokuSsj.class, new RenderNinjin(new ModelGeneral1(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAGokuSsj2.class, new RenderNinjin(new ModelGeneral1(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAGokuSsj3.class, new RenderNinjin(new ModelGeneral1(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAGokuSsj4.class, new RenderNinjin(new ModelDAIMAGokuSsj4(1.0F), 0.5F));
		// -- 贝吉塔 --
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAVegeta.class, new RenderNinjin(new ModelGeneral1(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAVegetaSsj.class, new RenderNinjin(new ModelGeneral1(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAVegetaSsj2.class, new RenderNinjin(new ModelGeneral1(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAVegetaSsj3.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAVegetaSsj3Child.class, new RenderNinjin(new ModelGeneral1(0.65F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAVegetaSsj4.class, new RenderNinjin(new ModelDAIMAGokuSsj4(1.0F), 0.5F));
		// -- 魔人 --
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAMajinDuu.class, new RenderNinjin(new ModelMajinDuu(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAMajinDuuSsj3.class, new RenderNinjin(new ModelMajinDuuSsj3(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAMajinKuu.class, new RenderNinjin(new ModelMajinKuu(1.0F), 0.5F));
		// -- 其他 --
		RenderingRegistry.registerEntityRenderingHandler(EntityDAIMAPorunga.class, new RenderNinjin(new ModelPorungaNinjin(10.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGomahThirdEye.class, new RenderNinjin(new ModelGomahThirdEye(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGomahThirdEyeGigantic.class, new RenderNinjin(new ModelGomahThirdEye(2.3F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKaioshinChild.class, new RenderNinjin(new ModelKaioshinChild(0.55F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTamagami_1.class, new RenderNinjin(new Modeltamagami_1(1.0F), 1.0F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTamagami_2.class, new RenderNinjin(new Modeltamagami_2(1.0F), 1.0F));
		RenderingRegistry.registerEntityRenderingHandler(EntityTamagami_3.class, new RenderNinjin(new Modeltamagami_3(1.0F), 1.0F));
		// ===== XENO（龙珠英雄 / 时巡 XENO） =====
		// -- 孙悟空 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuXENO.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsjXENO.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsj2XENO.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsj3XENO.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGokuSsj4XENO.class, new RenderNinjin(new ModelGeneralSsj4(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGoku2XENO.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGoku2SsjXENO.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGoku2Ssj2XENO.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGoku2Ssj3XENO.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		// -- 孙悟饭 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanXENO.class, new RenderNinjin(new ModelGeneral3(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanSsjXENO.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanSsj2XENO.class, new RenderNinjin(new ModelGeneral3(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanSsj3XENO.class, new RenderNinjin(new ModelGeneral3(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanSsj4XENO.class, new RenderNinjin(new ModelGeneralSsj4(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanUltimateXENO.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohan2XENO.class, new RenderNinjin(new ModelGeneral3(0.9F), 0.5F));
		// -- 贝吉塔 --
		RenderingRegistry.registerEntityRenderingHandler(EntityvegetaXENO.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityvegetaSsjXENO.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityvegetaSsj2XENO.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaSsj3XENO.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetaSsj4XENO.class, new RenderNinjin(new ModelGeneralSsj4(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entityvegeta2XENO.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entityvegeta2SsjXENO.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(Entityvegeta2Ssj2XENO.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegeta2Ssj3XENO.class, new RenderNinjin(new ModelGeneral1(0.9F), 0.5F));
		// -- 贝吉特 --
		RenderingRegistry.registerEntityRenderingHandler(EntityvegetoXENO.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityvegetoSsjXENO.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		// -- 黑悟空 --
		RenderingRegistry.registerEntityRenderingHandler(EntityBlockGoku.class, new RenderNinjin(new ModelMask(1.0F), 1.0F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBlockGokuSsjR.class, new RenderNinjin(new ModelMaskSsj(1.0F), 1.0F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBlockGokuSsjR3.class, new RenderNinjin(new ModelGeneral1(0.91F), 1.0F));
		// -- 堪巴 --
		RenderingRegistry.registerEntityRenderingHandler(EntityKanba.class, new RenderNinjin(new ModelKanbaSsj3(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKanbassj.class, new RenderNinjin(new ModelKanbaSsj3(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKanbaSsj2.class, new RenderNinjin(new ModelKanbaSsj3(1.05F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKanbaSsj3.class, new RenderNinjin(new ModelKanbaSsj3(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityKanbaSsjoozaru.class, new RenderNinjin(new ModelKanbaSsj3(2.3F), 0.5F));
		// -- 黄金古拉 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGoldCooler.class, new RenderNinjin(new ModelCooler(0.95F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGoldCoolerFifthForm.class, new RenderNinjin(new ModelCoolerFifthForm(1.1F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGoldCoolerMetal.class, new RenderNinjin(new ModelCooler(0.95F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGoldCoolerMetalFifthForm.class, new RenderNinjin(new ModelGoldCoolerMetalFifthForm(1.0F), 0.5F));
		// -- 其他 --
		RenderingRegistry.registerEntityRenderingHandler(EntityFu.class, new RenderNinjin(new ModelDBCZed(1), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBzGokuSsj.class, new RenderNinjin(new ModelGeneral1(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBdkSsj4.class, new RenderNinjin(new ModelGeneralSsj4(0.93F), 0.5F));
		// ===== IF（假设剧情） =====
		// -- IF 角色 --
		RenderingRegistry.registerEntityRenderingHandler(EntityBlockGohanUltimate.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGohanSsj4.class, new RenderNinjin(new ModelGeneralSsj4(0.91F), 0.5F));
		// ===== doujin（同人） =====
		// -- 巴达克 --
		RenderingRegistry.registerEntityRenderingHandler(EntityBdkssj3Ninjin.class, new RenderNinjin(new ModelGeneral1(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBdkssjbNinjin.class, new RenderNinjin(new ModelGeneral1(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityBdkssjb3Ninjin.class, new RenderNinjin(new ModelGeneral1(0.91F), 0.5F));
		// -- 悟吉塔 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGogetaSsj2.class, new RenderNinjin(new ModelGeneral2(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGogetaSsj3.class, new RenderNinjin(new ModelGeneral1(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGogetaUi.class, new RenderNinjin(new ModelGeneral2(1.0F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityGogetaUw.class, new RenderNinjin(new ModelGeneral2(1.0F), 0.5F));
		// -- 贝吉特 --
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetoSsj2.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetoSsj3.class, new RenderNinjin(new ModelGeneral1(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetoUi.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityVegetoUw.class, new RenderNinjin(new ModelGeneral2(0.91F), 0.5F));
		// -- 布罗利 --
		RenderingRegistry.registerEntityRenderingHandler(EntityBrolyZLSsj3.class, new RenderNinjin(new ModelBrolySSJ3(), 0.5F));
		// -- 沙鲁 --
		RenderingRegistry.registerEntityRenderingHandler(EntityGoldcellNinjin.class, new RenderNinjin(new ModelRaditz(), 0.5F));
		RenderingRegistry.registerEntityRenderingHandler(EntityCellperfectmax.class, new RenderNinjin(new ModelCellmax(1.2F), 0.5F));
		// -- 古拉 --
		RenderingRegistry.registerEntityRenderingHandler(EntityZsCoolerFifthForm.class, new RenderNinjin(new ModelCoolerFifthForm(1.1F), 0.5F));
		// -- 弗利萨 --
		RenderingRegistry.registerEntityRenderingHandler(EntityZsfls.class, new RenderNinjin(new ModelFr4(), 0.5F));
		// -- 魔人布欧 --
		RenderingRegistry.registerEntityRenderingHandler(EntitysuperMajinBuuVegeto.class, new RenderNinjin(new ModelBuuSuper_Ultimate(), 0.5F));

		// ===== 基础 / 特效（不注册实体，只注册渲染器） =====
		RenderingRegistry.registerEntityRenderingHandler(EntityAura.class, new Aura());

	}
}
