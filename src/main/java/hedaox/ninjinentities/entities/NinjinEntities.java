package hedaox.ninjinentities.entities;

import cpw.mods.fml.common.registry.EntityRegistry;
import hedaox.ninjinentities.entities.DAIMA.*;
import hedaox.ninjinentities.entities.DB.*;
import hedaox.ninjinentities.entities.DBAF.EntityGokuSsj5;
import hedaox.ninjinentities.entities.DBAF.EntityXicor;
import hedaox.ninjinentities.entities.DBAF.EntityXicorSsj;
import hedaox.ninjinentities.entities.DBGT.*;
import hedaox.ninjinentities.entities.DBS.*;
import hedaox.ninjinentities.entities.DBZ.*;
import hedaox.ninjinentities.entities.IF.*;
import hedaox.ninjinentities.entities.Movies.*;
import hedaox.ninjinentities.entities.XENO.*;
import hedaox.ninjinentities.entities.doujin.*;
import hedaox.ninjinentities.lib.ModVars;

/**
 * Ninjin 实体注册表。
 * <p>
 * 分类以 {@code hedaox.ninjinentities.entities} 下的子包为准（DB / DBZ / Movies / DBGT /
 * DBS / DBAF / DAIMA / XENO / IF / doujin），每个分类内部再按角色分组。
 * 同一角色的追加形态如果被放在了别的包里（例如悟吉塔、贝吉特的同人形态在 doujin），
 * 也会出现在它真正的包所属的分类里，这里不再按角色把不同包的类混在一起。
 * <p>
 * 第三个参数是实体注册名，对应语言文件里的
 * {@code entity.ninjinentities.<注册名>.name}；改动注册名会让存档里已经生成的实体失效。
 * <p>
 * 新增实体：放进对应的子包 → 在这里按分类登记 → 补三个语言的 lang。
 * {@link EntityDBCNinjin} 是所有 Ninjin 生物的父类，{@link EntityAura} 是纯客户端光环特效，
 * 两者都不在 init() 里注册。
 */
public class NinjinEntities {

	private static int entityId = 0;

	public static void init()
	{
		// ===== DB（龙珠 无印） =====
		// -- 孙悟空（幼年） --
		createEntity(EntityGokuKid1.class, 64, "gokuKid1");
		createEntity(EntityGokuKid2.class, 64, "gokuKid2");
		// -- 克林（幼年） --
		createEntity(EntityKrillinKid1.class, 64, "krillinKid1");
		createEntity(EntityKrillinKid2.class, 64, "krillinKid2");
		// -- 雅木茶 --
		createEntity(EntityYamcha1.class, 64, "yamcha1");
		// -- 龟仙人 --
		createEntity(EntityRoshi.class, 64, "roshi");
		createEntity(EntityRoshiBuff.class, 64, "roshiBuff");
		// -- 饺子 --
		createEntity(EntityChiaotzu1.class, 64, "chiaotzu1");
		// -- 比克大魔王 --
		createEntity(EntityPiccoloDaimaoOld.class, 64, "piccoloDaimaoOld");
		createEntity(EntityPiccoloDaimaoYoung.class, 64, "piccoloDaimaoYoung");
		createEntity(EntityPiccoloDaimaoYoung2.class, 64, "piccoloDaimaoYoung2");
		// -- 桃白白（人造人） --
		createEntity(EntityCyborgTaopaipai.class, 64, "cyborgTaopaipai");
		// -- 巨猿 --
		createEntity(EntityOozaru.class, 64, "oozaru");
		// -- 波波先生 --
		createEntity(EntityMrpopo.class, 64, "Mrpopo");

		// ===== DBZ（龙珠Z） =====
		// -- 孙悟空 --
		createEntity(EntityGoku1.class, 64, "goku1");
		createEntity(EntityGoku2.class, 64, "goku2");
		createEntity(EntityGoku2Kaioken.class, 64, "goku2Kaioken");
		createEntity(EntityGokuArmor.class, 64, "gokuArmor");
		createEntity(EntityGokuArmorSsj.class, 64, "gokuArmorSsj");
		createEntity(EntityGokunoweight.class, 64, "gokunoweight");
		createEntity(EntityGokuSsj.class, 64, "gokuSsj");
		createEntity(EntityGokuSsj2.class, 64, "gokuSsj2");
		createEntity(EntityGokuSsj3.class, 64, "gokuSsj3");
		createEntity(EntityGokuYardrat.class, 64, "gokuYardrat");
		createEntity(EntityGokuYardratSsj.class, 64, "gokuYardratSsj");
		// -- 孙悟饭 --
		createEntity(EntityGohanKid1.class, 64, "gohanKid1");
		createEntity(EntityGohanKid2.class, 64, "gohanKid2");
		createEntity(EntityGohanKid3.class, 64, "gohanKid3");
		createEntity(EntityGohanKidArmor.class, 64, "gohanKidArmor");
		createEntity(EntityGohanTeen.class, 64, "gohanTeen");
		createEntity(EntityGohanTeenArmor.class, 64, "gohanTeenArmor");
		createEntity(EntityGohanTeenArmorSsj.class, 64, "gohanTeenArmorSsj");
		createEntity(EntityGohanTeenSsj.class, 64, "gohanTeenSsj");
		createEntity(EntityGohanTeenSsj2.class, 64, "gohanTeenSsj2");
		createEntity(EntityGohanAdult.class, 64, "gohanAdult");
		createEntity(EntityGohanAdultSsj.class, 64, "gohanAdultSsj");
		createEntity(EntityGohanAdultSsj2.class, 64, "gohanAdultSsj2");
		createEntity(EntityGohanUltimate.class, 64, "gohanUltimate");
		createEntity(EntityGohanHighSchool.class, 64, "GohanHighSchool");
		createEntity(EntityGohanSsjHighSchool.class, 64, "GohanSsjHighSchool");
		createEntity(EntityGohanSaiyamanSsj.class, 64, "GohanSaiyamanSsj");
		createEntity(EntityGohanSaiyamanSsj2.class, 64, "GohanSaiyamanSsj2");
		createEntity(EntityFutureGohan.class, 64, "FutureGohan");
		createEntity(EntityFutureGohan2.class, 64, "FutureGohan2");
		createEntity(EntityFutureGohanSsj.class, 64, "FutureGohanSsj");
		createEntity(EntityFutureGohan2Ssj.class, 64, "FutureGohan2Ssj");
		// -- 贝吉塔 --
		createEntity(EntityVegeta0.class, 64, "vegeta0");
		createEntity(EntityVegeta0Damaged.class, 64, "vegeta0Damaged");
		createEntity(EntityVegeta1.class, 64, "vegeta");
		createEntity(EntityVegeta2.class, 64, "vegeta2");
		createEntity(EntityVegeta2Ssj.class, 64, "vegeta2Ssj");
		createEntity(EntityVegeta2Ssj2.class, 64, "vegeta2Ssj2");
		createEntity(EntityVegeta3.class, 64, "vegeta3");
		createEntity(EntityVegetaMajin.class, 64, "vegetaMajin");
		createEntity(EntityVegetaOozaru.class, 64, "vegetaOozaru");
		createEntity(EntityVegetaSsj.class, 64, "vegetaSsj");
		createEntity(EntityVegetaSsjG2.class, 64, "vegetaSsjG2");
		// -- 特兰克斯 --
		createEntity(EntityTrunksArmor.class, 64, "trunksArmor");
		createEntity(EntityTrunksArmorSsj.class, 64, "trunksArmorSsj");
		createEntity(EntityTrunksArmorSsjG2.class, 64, "trunksArmorSsjG2");
		createEntity(EntityTrunksArmorSsjG3.class, 64, "trunksArmorSsjG3");
		createEntity(EntityTrunksFutur.class, 64, "trunksFutur");
		createEntity(EntityTrunksFuturSsj.class, 64, "trunksFuturSsj");
		createEntity(EntityTrunksKid.class, 64, "trunksKid");
		createEntity(EntityTrunksKidSsj.class, 64, "trunksKidSsj");
		// -- 孙悟天 --
		createEntity(EntityGoten.class, 64, "goten");
		createEntity(EntityGotenSsj.class, 64, "gotenSsj");
		// -- 悟天克斯 --
		createEntity(EntityGotenks.class, 64, "gotenks");
		createEntity(EntityGotenksSsj.class, 64, "gotenksSsj");
		createEntity(EntityGotenksSsj3.class, 64, "gotenksSsj3");
		// -- 比克 --
		createEntity(EntityPiccolo.class, 64, "piccolo");
		createEntity(EntityPiccoloInjury.class, 64, "PiccoloInjury");
		// -- 内鲁 --
		createEntity(EntityNail.class, 64, "nail");
		// -- 克林 --
		createEntity(EntityKrillin1.class, 64, "krillin1");
		createEntity(EntityKrillin2.class, 64, "krillin2");
		// -- 饺子 --
		createEntity(EntityChiaotzu2.class, 64, "chiaotzu2");
		// -- 雅木茶 --
		createEntity(EntityYamcha2.class, 64, "yamcha2");
		createEntity(EntityYamcha3.class, 64, "yamcha3");
		// -- 贝吉特 --
		createEntity(EntityVegeto.class, 64, "vegeto");
		createEntity(EntityVegetoSsj.class, 64, "vegetoSsj");
		createEntity(EntityVegetoSsjKisword.class, 64, "VegetoSsjKiSword");
		// -- 沙鲁 --
		createEntity(EntityCell4Ninjin.class, 64, "cell4");
		// -- 弗利萨 --
		createEntity(EntityFreeza5Damaged.class, 64, "freeza5Damaged");
		createEntity(EntityFreeza6Damaged.class, 64, "freeza6Damaged");
		// -- 赛亚人 / 弗利萨军 --
		createEntity(EntityRaditz.class, 64, "raditz");
		createEntity(EntityNappa.class, 64, "nappa");
		createEntity(EntityNappaDamaged.class, 64, "nappaDamaged");
		createEntity(EntityGinyuGoku.class, 64, "ginyuGoku");
		createEntity(EntityRecoomeDamaged.class, 64, "recoomeDamaged");
		// -- 魔人布欧篇 --
		createEntity(EntityMajinSoldier1.class, 64, "majinSoldier1");
		createEntity(EntityMajinSoldier2.class, 64, "majinSoldier2");
		createEntity(EntitySpopovich.class, 64, "spopovich");
		createEntity(EntityYamu.class, 64, "yamu");
		// -- 界王神 / 其他 --
		createEntity(EntityKaioshin.class, 64, "Kaioshin");
		createEntity(EntityKibito.class, 64, "Kibito");
		createEntity(EntityoldKaioshin.class, 64, "oldKaioshin");
		createEntity(EntityHercule.class, 64, "hercule");
		createEntity(EntityMasterBaba.class, 64, "masterBaba");
		createEntity(EntityPikkon.class, 64, "Pikkon");
		createEntity(EntityPorungaNinjin.class, 64, "PorungaNinjin");

		// ===== Movies（剧场版） =====
		// -- 加里克Jr. --
		createEntity(EntityGarlicJr.class, 64, "garlicJr");
		createEntity(EntityGarlicJrSuper.class, 64, "garlicJrSuper");
		createEntity(EntityGinger.class, 64, "ginger");
		createEntity(EntityNicky.class, 64, "nicky");
		createEntity(EntitySansho.class, 64, "sansho");
		createEntity(EntityAngila.class, 64, "angila");
		// -- 威洛博士 --
		createEntity(EntityDrWheelo.class, 64, "drWheelo");
		createEntity(EntityEbifurya.class, 64, "ebifurya");
		createEntity(EntityKishime.class, 64, "kishime");
		createEntity(EntityMisokatsun.class, 64, "misokatsun");
		// -- 达列斯 --
		createEntity(EntityTurles1.class, 64, "turles1");
		createEntity(EntityTurles2.class, 64, "turles2");
		createEntity(EntityTurles3.class, 64, "turles3");
		createEntity(EntityAmond.class, 64, "amond");
		createEntity(EntityCacao.class, 64, "cacao");
		createEntity(EntityDaiz.class, 64, "daiz");
		createEntity(EntityRasin.class, 64, "rasin");
		createEntity(EntityLakasei.class, 64, "lakasei");
		createEntity(EntityBiomen.class, 64, "biomen");
		// -- 史拉格 --
		createEntity(EntitySlugOld.class, 64, "slugOld");
		createEntity(EntitySlugYoung.class, 64, "slugYoung");
		createEntity(EntitySlugGiant.class, 64, "slugGiant");
		createEntity(EntitySlugSoldier.class, 64, "slugSoldier");
		createEntity(EntityMedamatcha.class, 64, "medamatcha");
		createEntity(EntityMedamatchaClone.class, 64, "medamatchaClone");
		createEntity(EntityWings.class, 64, "wings");
		createEntity(EntityZeeun.class, 64, "zeeun");
		// -- 古拉 --
		createEntity(EntityCooler.class, 64, "cooler");
		createEntity(EntityCoolerFifthForm.class, 64, "coolerFifthForm");
		createEntity(EntityCoolerMetal.class, 64, "coolerMetal");
		createEntity(EntityCoolerMetalTrueForm.class, 64, "coolerMetalTrueForm");
		createEntity(EntitySalza.class, 64, "salza");
		createEntity(EntityDore.class, 64, "dore");
		createEntity(EntityNeiz.class, 64, "neiz");
		// -- 人造人 13 / 14 / 15 号 --
		createEntity(EntityAndroid13.class, 64, "android13");
		createEntity(EntityAndroid13Super.class, 64, "android13Super");
		createEntity(EntityAndroid14.class, 64, "android14");
		createEntity(EntityAndroid15.class, 64, "android15");
		// -- 布罗利 --
		createEntity(EntityBrolyZBase.class, 64, "brolyZBase");
		createEntity(EntityBrolyZSsj.class, 64, "brolyZSsj");
		createEntity(EntityBrolyZLSsj.class, 64, "brolyZLSsj");
		createEntity(EntityBrolyZ2Ssj.class, 64, "brolyZ2Ssj");
		createEntity(EntityBrolyZBio.class, 64, "brolyZBio");
		createEntity(EntityParagus.class, 64, "paragus");
		createEntity(EntityParagusSoldier.class, 64, "paragusSoldier");
		createEntity(EntityMoah.class, 64, "moah");
		// -- 波杰克 --
		createEntity(EntityBojack.class, 64, "bojack");
		createEntity(EntityBojackSuper.class, 64, "bojackSuper");
		createEntity(EntityZangya.class, 64, "zangya");
		createEntity(EntityBujin.class, 64, "bujin");
		createEntity(EntityKogu.class, 64, "kogu");
		createEntity(EntityKoguSuper.class, 64, "koguSuper");
		createEntity(EntityAngol.class, 64, "angol");
		// -- 邪念波 --
		createEntity(EntityJanemba.class, 64, "janemba");
		createEntity(EntityJanembaSuper.class, 64, "janembaSuper");
		createEntity(EntityHoi.class, 64, "hoi");
		// -- 希尔德刚 --
		createEntity(EntityHirudegarnPre.class, 64, "hirudegarnPre");
		createEntity(EntityHirudegarnPost.class, 64, "hirudegarnPost");
		createEntity(EntityHirudegarnUpper.class, 64, "hirudegarnUpper");
		createEntity(EntityHirudegarnBottom.class, 64, "hirudegarnBottom");
		// -- 哈奇亚克 --
		createEntity(EntityHatchiyack.class, 64, "hatchiyack");
		createEntity(EntityHatchiyackSuper.class, 64, "hatchiyackSuper");
		createEntity(EntityHatchiyackGiant.class, 64, "hatchiyackGiant");
		createEntity(EntityCyclopianGuard.class, 64, "cyclopianGuard");
		// -- 巴达克 --
		createEntity(EntityBdkNinjin.class, 64, "bdk"); // 巴达克
		createEntity(EntityBdkssjNinjin.class, 64, "bdkssj"); // 巴达克超一
		// -- 其他剧场版角色 --
		createEntity(EntityAbo.class, 64, "abo");
		createEntity(EntityAka.class, 64, "aka");
		createEntity(EntityKado.class, 64, "kado");
		createEntity(EntityChilled.class, 64, "qed"); // 齐尔德
		createEntity(EntityBioWarrior1.class, 64, "bioWarrior1");
		createEntity(EntityBioWarrior2.class, 64, "bioWarrior2");
		createEntity(EntityBioWarrior3.class, 64, "bioWarrior3");
		createEntity(EntityBioWarrior4.class, 64, "bioWarrior4");
		createEntity(EntityBioWarrior5.class, 64, "bioWarrior5");
		createEntity(EntityBioWarrior6.class, 64, "bioWarrior6");
		createEntity(EntityArbee.class, 64, "arbee");
		createEntity(EntityBido.class, 64, "bido");
		createEntity(EntityBudo.class, 64, "budo");
		createEntity(EntityGure.class, 64, "gure");
		createEntity(EntityJiku.class, 64, "jiku");
		createEntity(EntityKawazu.class, 64, "kawazu");
		createEntity(EntityKinkarn.class, 64, "kinkarn");
		createEntity(EntityPonkarn.class, 64, "ponkarn");
		createEntity(EntitySkud.class, 64, "skud");

		// ===== DBGT（龙珠GT） =====
		// -- 孙悟空 --
		createEntity(EntityGTgoku.class, 64, "GTgoku");
		createEntity(EntityGTgokuChild.class, 64, "GTgokuChild");
		createEntity(EntityGTgokuSsj.class, 64, "GTgokuSsj");
		createEntity(EntityGTgokuSsjChild.class, 64, "GTgokudSsjChil"); // 注册名沿用历史拼写（GTgokuSsjChild 的笔误，改名会让存档里的旧实体失效）
		createEntity(EntityGTgokuSsj2.class, 64, "GTgokuSsj2");
		createEntity(EntityGTgokuSsj2Child.class, 64, "GTgokuSsj2Child");
		createEntity(EntityGTgokuSsj3.class, 64, "GTgokuSsj3");
		createEntity(EntityGTgokuSsj3Child.class, 64, "GTgokuSsj3Child");
		createEntity(EntityGokuSsj4.class, 64, "gokuSsj4");
		// -- 贝吉塔 --
		createEntity(EntityGTvegeta.class, 64, "GTvegeta");
		createEntity(EntityGTvegetaSsj.class, 64, "GTvegetaSsj");
		createEntity(EntityGTvegeta2.class, 64, "GTvegeta2");
		createEntity(EntityGTvegeta2Ssj.class, 64, "GTvegeta2Ssj");
		createEntity(EntityGTvegeta2Ssj2.class, 64, "GTvegeta2Ssj2");
		createEntity(EntityGTvegetaSsj2.class, 64, "GTvegetaSsj2");
		createEntity(EntityVegetaSsj4.class, 64, "VegetaSsj4");
		// -- 特兰克斯 --
		createEntity(EntityGTTrunks.class, 64, "GTTrunks");
		createEntity(EntityGTTrunksSsj.class, 64, "GTTrunksSsj");
		// -- 孙悟天 --
		createEntity(EntityGTGoten.class, 64, "GTGoten");
		createEntity(EntityGTGotenSsj.class, 64, "GTGotenSsj");
		// -- 孙悟饭 --
		createEntity(EntityGTgohan.class, 64, "GTgohan");
		createEntity(EntityGTgohan2.class, 64, "GTgohan2");
		createEntity(EntityGTgohanSsj.class, 64, "GTgohanSsj");
		// -- 悟吉塔 --
		createEntity(EntityGTGogetaSsj4.class, 64, "gogetaSsj4");
		// -- 贝比 --
		createEntity(EntityBb.class, 64, "beibi");
		createEntity(EntityBb2.class, 64, "beibi2");
		createEntity(EntityBbssj.class, 64, "beibissj");
		createEntity(EntityBbssj2.class, 64, "beibissj2");
		createEntity(EntityBbGoldOozaru.class, 64, "beibiGoldOozaru");
		// -- 超级17号 --
		createEntity(EntitySuper17.class, 64, "super17");
		// -- 邪恶龙 --
		createEntity(Entity2Stars.class, 64, "2Stars"); // 二星龙
		createEntity(Entity3Stars.class, 64, "3Stars"); // 三星龙
		createEntity(Entity4Stars.class, 64, "4Stars"); // 四星龙
		createEntity(Entity4StarsFullPower.class, 64, "4StarsFullPower");
		createEntity(Entity5Stars.class, 64, "5Stars"); // 五星龙
		createEntity(Entity5StarsFullPower.class, 64, "5StarsFullPower");
		createEntity(Entity6Stars.class, 64, "6Stars"); // 六星龙
		createEntity(Entity6StarsTrueform.class, 64, "6StarsTrueform");
		createEntity(Entity7Stars.class, 64, "7Stars"); // 七星龙
		createEntity(Entity7StarsPan.class, 64, "7StarsPan");
		createEntity(Entity7StarsTrue.class, 64, "7StarsTrue");
		createEntity(Entityomega.class, 64, "omega");
		createEntity(Entityomega2.class, 64, "omega2");
		// -- 其他GT角色 --
		createEntity(EntityDragon.class, 64, "GTDragon");
		createEntity(EntityGoldOozaru.class, 64, "GoldOozaru");
		createEntity(EntityLedgic.class, 64, "Ledgic");
		createEntity(Entityhetilierde.class, 64, "hetilierde");
		createEntity(Entitylierde.class, 64, "lierde");
		createEntity(Entitylude.class, 64, "lude");
		createEntity(EntityludeFullPower.class, 64, "ludeFullPower");

		// ===== DBS（龙珠超） =====
		// -- 孙悟空 --
		createEntity(EntityGokuSuper.class, 64, "gokuSuper");
		createEntity(EntityGokuSuperSsj.class, 64, "gokuSuperSsj");
		createEntity(EntityGokuSuperSsjb.class, 64, "gokuSuperSsjb");
		createEntity(EntityGokuSsjg.class, 64, "gokuSsjg");
		createEntity(EntityGokuSsjb.class, 64, "gokuSsjb");
		createEntity(EntityGokuSsjbk.class, 64, "gokuSsjbk");
		createEntity(EntityGokuUI.class, 64, "gokuUi");
		createEntity(EntityGokuUIM.class, 64, "gokuUiM");
		// -- 黑悟空 --
		createEntity(EntityGokuBlackR.class, 64, "gokuBlackR");
		createEntity(EntityGokuBlackSsj.class, 64, "gokuBlackSsj");
		// -- 贝吉塔 --
		createEntity(EntityVegetaSuper.class, 64, "vegetaSuper");
		createEntity(EntityVegetaSuperSsj.class, 64, "vegetaSuperSsj");
		createEntity(EntityVegetaSuperSsjb.class, 64, "vegetaSuperSsjb");
		createEntity(EntityVegetaSsjg.class, 64, "vegetaSsjg");
		createEntity(EntityVegetaSsjb.class, 64, "vegetaSsjb");
		createEntity(EntityVegetaSsjbe.class, 64, "vegetaSsjbe");
		createEntity(EntityVegetaZw.class, 64, "Vegetazw");
		createEntity(EntityVegetaCopy.class, 64, "vegetaCopy");
		createEntity(EntityVegetaCopyBlue.class, 64, "vegetaBlueCopy");
		// -- 孙悟饭 --
		createEntity(EntityGohanBeast.class, 64, "gohanBeast");
		// -- 合体 --
		createEntity(EntityGogeta.class, 64, "gogeta");
		createEntity(EntityGogetaSsj.class, 64, "gogetaSsj");
		createEntity(EntityGogetaSsjb.class, 64, "gogetaSsjb");
		createEntity(EntityVegetoSsjb.class, 64, "vegetoSsjb");
		createEntity(EntityVegetoSsjbKisword.class, 64, "VegetoSsjbKisword");
		// -- 比克 --
		createEntity(EntityPiccolo2.class, 64, "Piccolo2");
		createEntity(EntityPiccolo3.class, 64, "Piccolo3");
		createEntity(EntityPiccolo4.class, 64, "Piccolo4");
		createEntity(EntityPiccolo5.class, 64, "Piccolo5");
		// -- 未来特兰克斯 --
		createEntity(EntityTrunksFuturSuper.class, 64, "trunksFuturSuper");
		createEntity(EntityTrunksFuturSuperSsj.class, 64, "trunksFuturSuperSsj");
		createEntity(EntityTrunksFuturSuperSsj2.class, 64, "trunksFuturSuperSsj2");
		createEntity(EntityTrunksFuturSuperSsjG3.class, 64, "trunksFuturSuperSsjG3");
		createEntity(EntityTrunksFuturSuperSsjRage.class, 64, "trunksFuturSuperSsjRage");
		// -- 那美克星人 --
		createEntity(EntityPilina.class, 64, "pilina");
		createEntity(EntitySaonel.class, 64, "saonel");
		// -- 力量大会 --
		createEntity(EntityHit.class, 64, "hit");
		createEntity(EntityMonaka.class, 64, "monaka");
		createEntity(EntityBergamoNinjin.class, 64, "bergamo");
		createEntity(EntityLavenderNinjin.class, 64, "lavender");
		createEntity(EntityCocotteNinjin.class, 64, "cocotte");
		createEntity(EntityKahseralNinjin.class, 64, "kahseral");
		createEntity(EntityKettle.class, 64, "kettle");
		createEntity(EntityKnsi.class, 64, "knsi");
		createEntity(EntityTupper.class, 64, "tupper");
		createEntity(EntityVewon.class, 64, "vewon");
		createEntity(EntityZoire.class, 64, "zoire");
		// -- 超级英雄篇 --
		createEntity(EntityCellmax.class, 64, "cellmax");
		createEntity(EntityGamma1.class, 64, "Gamma1");
		createEntity(EntityGamma2.class, 64, "Gamma2");
		// -- 魔罗 / 格兰诺拉 / 加斯篇 --
		createEntity(EntityMara.class, 64, "mara"); // 魔罗
		createEntity(EntityMara_Young.class, 64, "mara2"); // 年轻魔罗
		createEntity(EntityMara_Fusion.class, 64, "mara3"); // 魔罗（融合）
		createEntity(EntityJs.class, 64, "jiasi"); // 加斯
		createEntity(EntityJs2.class, 64, "jiasi2"); // 加斯（变身）
		createEntity(EntityJsChild.class, 64, "jiasiChild"); // 加斯（幼年）
		createEntity(Entityglnl.class, 64, "glnl"); // 格兰诺拉
		createEntity(Entityglnl1.class, 64, "glnl1"); // 格兰诺拉形态一
		createEntity(Entityglnl2.class, 64, "glnl2"); // 格兰诺拉形态二
		createEntity(Entityglnl3.class, 64, "glnl3"); // 格兰诺拉形态三
		// -- 其他 --
		createEntity(EntityWhis.class, 64, "whis");
		createEntity(EntityBlackFrieza.class, 64, "hsfls"); // 黑金弗利萨

		// ===== DBAF（龙珠AF 同人） =====
		// -- AF 角色 --
		createEntity(EntityGokuSsj5.class, 64, "gokuSsj5");
		createEntity(EntityXicor.class, 64, "Xicor");
		createEntity(EntityXicorSsj.class, 64, "XicorSsj");

		// ===== DAIMA（龙珠大魔） =====
		// -- 孙悟空 --
		createEntity(EntityDAIMAGoku.class, 64, "DAIMAGoku");
		createEntity(EntityDAIMAGokuSsj.class, 64, "DAIMAGokuSsj");
		createEntity(EntityDAIMAGokuSsj2.class, 64, "DAIMAGokuSsj2");
		createEntity(EntityDAIMAGokuSsj3.class, 64, "DAIMAGokuSsj3");
		createEntity(EntityDAIMAGokuSsj4.class, 64, "DAIMAGokuSsj4");
		// -- 贝吉塔 --
		createEntity(EntityDAIMAVegeta.class, 64, "DAIMAVegeta");
		createEntity(EntityDAIMAVegetaSsj.class, 64, "DAIMAVegetaSsj");
		createEntity(EntityDAIMAVegetaSsj2.class, 64, "DAIMAVegetaSsj2");
		createEntity(EntityDAIMAVegetaSsj3.class, 64, "DAIMAVegetaSsj3");
		createEntity(EntityDAIMAVegetaSsj3Child.class, 64, "DAIMAVegetaSsj3Child");
		createEntity(EntityDAIMAVegetaSsj4.class, 64, "DAIMAVegetaSsj4");
		// -- 魔人 --
		createEntity(EntityDAIMAMajinDuu.class, 64, "MajinDuu");
		createEntity(EntityDAIMAMajinDuuSsj3.class, 64, "MajinDuu2");
		createEntity(EntityDAIMAMajinKuu.class, 64, "MajinKuu");
		// -- 其他 --
		createEntity(EntityDAIMAPorunga.class, 64, "DAIMAPorunga");
		createEntity(EntityGomahThirdEye.class, 64, "GomahThirdEye");
		createEntity(EntityGomahThirdEyeGigantic.class, 64, "GomahThirdEyeGigantic");
		createEntity(EntityKaioshinChild.class, 64, "KaioshinChild");
		createEntity(EntityTamagami_1.class, 64, "Tamagami1");
		createEntity(EntityTamagami_2.class, 64, "Tamagami2");
		createEntity(EntityTamagami_3.class, 64, "Tamagami3");

		// ===== XENO（龙珠英雄 / 时巡 XENO） =====
		// -- 孙悟空 --
		createEntity(EntityGokuXENO.class, 64, "XENOGoku");
		createEntity(EntityGokuSsjXENO.class, 64, "XENOGokuSsj");
		createEntity(EntityGokuSsj2XENO.class, 64, "XENOGokuSsj2");
		createEntity(EntityGokuSsj3XENO.class, 64, "XENOGokuSsj3");
		createEntity(EntityGokuSsj4XENO.class, 64, "XENOGokuSsj4");
		createEntity(EntityGoku2XENO.class, 64, "XENOGoku2");
		createEntity(EntityGoku2SsjXENO.class, 64, "XENOGoku2Ssj");
		createEntity(EntityGoku2Ssj2XENO.class, 64, "XENOGoku2Ssj2");
		createEntity(EntityGoku2Ssj3XENO.class, 64, "XENOGoku2Ssj3");
		// -- 孙悟饭 --
		createEntity(EntityGohanXENO.class, 64, "XENOgohan");
		createEntity(EntityGohanSsjXENO.class, 64, "XENOgohanSsj");
		createEntity(EntityGohanSsj2XENO.class, 64, "XENOgohanSsj2");
		createEntity(EntityGohanSsj3XENO.class, 64, "XENOgohanSsj3");
		createEntity(EntityGohanSsj4XENO.class, 64, "XENOgohanSsj4");
		createEntity(EntityGohanUltimateXENO.class, 64, "gohanUltimateXENO");
		createEntity(EntityGohan2XENO.class, 64, "XENOgohan2");
		// -- 贝吉塔 --
		createEntity(EntityvegetaXENO.class, 64, "XENOvegeta");
		createEntity(EntityvegetaSsjXENO.class, 64, "XENOvegetaSsj");
		createEntity(EntityvegetaSsj2XENO.class, 64, "XENOvegetaSsj2");
		createEntity(EntityVegetaSsj3XENO.class, 64, "XENOvegetaSsj3");
		createEntity(EntityVegetaSsj4XENO.class, 64, "XENOVegetaSsj4");
		createEntity(Entityvegeta2XENO.class, 64, "XENOvegeta2");
		createEntity(Entityvegeta2SsjXENO.class, 64, "XENOvegeta2Ssj");
		createEntity(Entityvegeta2Ssj2XENO.class, 64, "XENOvegeta2Ssj2");
		createEntity(EntityVegeta2Ssj3XENO.class, 64, "XENOvegeta2Ssj3");
		// -- 贝吉特 --
		createEntity(EntityvegetoXENO.class, 64, "XENOvegeto");
		createEntity(EntityvegetoSsjXENO.class, 64, "XENOvegetoSsj");
		// -- 黑悟空 --
		createEntity(EntityBlockGoku.class, 64, "BlockGoku");
		createEntity(EntityBlockGokuSsjR.class, 64, "BlockGokuSsjR");
		createEntity(EntityBlockGokuSsjR3.class, 64, "BlockGokuSsjR3");
		// -- 堪巴 --
		createEntity(EntityKanba.class, 64, "kanba");
		createEntity(EntityKanbassj.class, 64, "kanbassj");
		createEntity(EntityKanbaSsj2.class, 64, "kanbassj2");
		createEntity(EntityKanbaSsj3.class, 64, "kanbassj3");
		createEntity(EntityKanbaSsjoozaru.class, 64, "kanbassjoozaru");
		// -- 黄金古拉 --
		createEntity(EntityGoldCooler.class, 64, "GoldCooler");
		createEntity(EntityGoldCoolerFifthForm.class, 64, "hjgl"); // 黄金古拉
		createEntity(EntityGoldCoolerMetal.class, 64, "GoldCoolerMetal");
		createEntity(EntityGoldCoolerMetalFifthForm.class, 64, "GoldCoolerMetalFifthForm");
		// -- 其他 --
		createEntity(EntityFu.class, 64, "fu");
		createEntity(EntityBzGokuSsj.class, 64, "Bzgokussj"); // 暴走超赛悟空
		createEntity(EntityBdkSsj4.class, 64, "bdkssj4");

		// ===== IF（假设剧情） =====
		// -- IF 角色 --
		createEntity(EntityBlockGohanUltimate.class, 64, "BlockGohan");
		createEntity(EntityGohanSsj4.class, 64, "gohanSsj4");

		// ===== doujin（同人） =====
		// -- 巴达克 --
		createEntity(EntityBdkssj3Ninjin.class, 64, "bdkssj3"); // 巴达克超三
		createEntity(EntityBdkssjbNinjin.class, 64, "bdkssjb"); // 巴达克超蓝
		createEntity(EntityBdkssjb3Ninjin.class, 64, "bdkssjb3"); // 巴达克超蓝三
		// -- 悟吉塔 --
		createEntity(EntityGogetaSsj2.class, 64, "gogetaSsj2");
		createEntity(EntityGogetaSsj3.class, 64, "gogetaSsj3");
		createEntity(EntityGogetaUi.class, 64, "gogetaUi");
		createEntity(EntityGogetaUw.class, 64, "gogetaUw");
		// -- 贝吉特 --
		createEntity(EntityVegetoSsj2.class, 64, "vegetoSsj2");
		createEntity(EntityVegetoSsj3.class, 64, "vegetoSsj3");
		createEntity(EntityVegetoUi.class, 64, "vegetoUi");
		createEntity(EntityVegetoUw.class, 64, "vegetoUw");
		// -- 布罗利 --
		createEntity(EntityBrolyZLSsj3.class, 64, "brolyZLSsj3");
		// -- 沙鲁 --
		createEntity(EntityGoldcellNinjin.class, 64, "hjcell"); // 黄金沙鲁
		createEntity(EntityCellperfectmax.class, 64, "cellperfectmax");
		// -- 古拉 --
		createEntity(EntityZsCoolerFifthForm.class, 64, "zsgl"); // 钻石古拉
		// -- 弗利萨 --
		createEntity(EntityZsfls.class, 64, "zsfls"); // 钻石弗利萨
		// -- 魔人布欧 --
		createEntity(EntitysuperMajinBuuVegeto.class, 64, "MajinBuuVegeto");

	}

	// simpleEntity
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void createEntity(Class entityClass, int trackingRange, String entityName)
	{
		EntityRegistry.registerModEntity(entityClass, entityName, entityId, ModVars.MOD_ID, trackingRange, 1, true);
		entityId++;
	}
}
