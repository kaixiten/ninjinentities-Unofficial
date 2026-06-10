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

public class NinjinEntities {

	private static int entityId = 0;

	public static void init()
	{
		// ===== 入口 / 特殊 =====
		createEntity(EntityHercule.class, 64, "hercule");
		createEntity(EntityKaioshin.class, 64, "Kaioshin");
		createEntity(EntityKaioshinChild.class, 64, "KaioshinChild");
		createEntity(EntityKibito.class, 64, "Kibito");
		createEntity(EntityMasterBaba.class, 64, "masterBaba");
		createEntity(EntityMrpopo.class, 64, "Mrpopo");
		createEntity(EntityoldKaioshin.class, 64, "oldKaioshin");

		// ===== DB (原始龙珠) =====
		createEntity(EntityChiaotzu1.class, 64, "chiaotzu1");
		createEntity(EntityChiaotzu2.class, 64, "chiaotzu2");
		createEntity(EntityCyborgTaopaipai.class, 64, "cyborgTaopaipai");
		createEntity(EntityGoku1.class, 64, "goku1");
		createEntity(EntityGokuKid1.class, 64, "gokuKid1");
		createEntity(EntityGokuKid2.class, 64, "gokuKid2");
		createEntity(EntityGoldOozaru.class, 64, "GoldOozaru");
		createEntity(EntityKrillinKid1.class, 64, "krillinKid1");
		createEntity(EntityKrillinKid2.class, 64, "krillinKid2");
		createEntity(EntityKrillin1.class, 64, "krillin1");
		createEntity(EntityKrillin2.class, 64, "krillin2");
		createEntity(EntityOozaru.class, 64, "oozaru");
		createEntity(EntityPiccoloDaimaoOld.class, 64, "piccoloDaimaoOld");
		createEntity(EntityPiccoloDaimaoYoung.class, 64, "piccoloDaimaoYoung");
		createEntity(EntityPiccoloDaimaoYoung2.class, 64, "piccoloDaimaoYoung2");
		createEntity(EntityRoshi.class, 64, "roshi");
		createEntity(EntityRoshiBuff.class, 64, "roshiBuff");
		createEntity(EntityYamcha1.class, 64, "yamcha1");
		createEntity(EntityYamcha2.class, 64, "yamcha2");
		createEntity(EntityYamcha3.class, 64, "yamcha3");

		// ===== DBZ (龙珠Z) =====
		// -- Freeza / Cell
		createEntity(EntityCell4Ninjin.class, 64, "cell4");
		createEntity(EntityChilled.class, 64, "qed");
		createEntity(EntityFreeza5Damaged.class, 64, "freeza5Damaged");
		createEntity(EntityFreeza6Damaged.class, 64, "freeza6Damaged");
		createEntity(EntityGoldcellNinjin.class, 64, "hjcell");
		createEntity(EntityBlackFrieza.class, 64, "hsfls");
		// -- Fusion (Z)
		createEntity(EntityGogeta.class, 64, "gogeta");
		createEntity(EntityGogetaSsj.class, 64, "gogetaSsj");
		createEntity(EntityGogetaSsj2.class, 64, "gogetaSsj2");
		createEntity(EntityGogetaSsj3.class, 64, "gogetaSsj3");
		createEntity(EntityGogetaSsjb.class, 64, "gogetaSsjb");
		createEntity(EntityGogetaUi.class, 64, "gogetaUi");
		createEntity(EntityGogetaUw.class, 64, "gogetaUw");
		createEntity(EntityVegeto.class, 64, "vegeto");
		createEntity(EntityVegetoSsj.class, 64, "vegetoSsj");
		createEntity(EntityVegetoSsjKisword.class, 64, "VegetoSsjKiSword");
		createEntity(EntityVegetoSsj2.class, 64, "vegetoSsj2");
		createEntity(EntityVegetoSsj3.class, 64, "vegetoSsj3");
		createEntity(EntityVegetoSsjb.class, 64, "vegetoSsjb");
		createEntity(EntityVegetoSsjbKisword.class, 64, "VegetoSsjbKisword");
		createEntity(EntityVegetoUi.class, 64, "vegetoUi");
		createEntity(EntityVegetoUw.class, 64, "vegetoUw");
		// -- Gohan (Z)
		createEntity(EntityFutureGohan.class, 64, "FutureGohan");
		createEntity(EntityFutureGohan2.class, 64, "FutureGohan2");
		createEntity(EntityFutureGohanSsj.class, 64, "FutureGohanSsj");
		createEntity(EntityFutureGohan2Ssj.class, 64, "FutureGohan2Ssj");
		createEntity(EntityGohanAdult.class, 64, "gohanAdult");
		createEntity(EntityGohanAdultSsj.class, 64, "gohanAdultSsj");
		createEntity(EntityGohanAdultSsj2.class, 64, "gohanAdultSsj2");
		createEntity(EntityGohanBeast.class, 64, "gohanBeast");
		createEntity(EntityGohanHighSchool.class, 64, "GohanHighSchool");
		createEntity(EntityGohanKid1.class, 64, "gohanKid1");
		createEntity(EntityGohanKid2.class, 64, "gohanKid2");
		createEntity(EntityGohanKid3.class, 64, "gohanKid3");
		createEntity(EntityGohanKidArmor.class, 64, "gohanKidArmor");
		createEntity(EntityGohanSaiyamanSsj.class, 64, "GohanSaiyamanSsj");
		createEntity(EntityGohanSaiyamanSsj2.class, 64, "GohanSaiyamanSsj2");
		createEntity(EntityGohanSsjHighSchool.class, 64, "GohanSsjHighSchool");
		createEntity(EntityGohanTeen.class, 64, "gohanTeen");
		createEntity(EntityGohanTeenArmor.class, 64, "gohanTeenArmor");
		createEntity(EntityGohanTeenArmorSsj.class, 64, "gohanTeenArmorSsj");
		createEntity(EntityGohanTeenSsj.class, 64, "gohanTeenSsj");
		createEntity(EntityGohanTeenSsj2.class, 64, "gohanTeenSsj2");
		createEntity(EntityGohanUltimate.class, 64, "gohanUltimate");
		// -- Goku (Z)
		createEntity(EntityGoku2.class, 64, "goku2");
		createEntity(EntityGoku2Kaioken.class, 64, "goku2Kaioken");
		createEntity(EntityGokuArmor.class, 64, "gokuArmor");
		createEntity(EntityGokuArmorSsj.class, 64, "gokuArmorSsj");
		createEntity(EntityGokunoweight.class, 64, "gokunoweight");
		createEntity(EntityGokuSsj.class, 64, "gokuSsj");
		createEntity(EntityGokuSsj2.class, 64, "gokuSsj2");
		createEntity(EntityGokuSsj3.class, 64, "gokuSsj3");
		createEntity(EntityGokuSsjg.class, 64, "gokuSsjg");
		createEntity(EntityGokuSsjb.class, 64, "gokuSsjb");
		createEntity(EntityGokuSsjbk.class, 64, "gokuSsjbk");
		// -- Goten / Gotenks
		createEntity(EntityGoten.class, 64, "goten");
		createEntity(EntityGotenSsj.class, 64, "gotenSsj");
		createEntity(EntityGotenks.class, 64, "gotenks");
		createEntity(EntityGotenksSsj.class, 64, "gotenksSsj");
		createEntity(EntityGotenksSsj3.class, 64, "gotenksSsj3");
		// -- Majin / Babidi
		createEntity(EntityMajinSoldier1.class, 64, "majinSoldier1");
		createEntity(EntityMajinSoldier2.class, 64, "majinSoldier2");
		createEntity(EntitySpopovich.class, 64, "spopovich");
		createEntity(EntitysuperMajinBuuVegeto.class, 64, "MajinBuuVegeto");
		createEntity(EntityYamu.class, 64, "yamu");
		// -- Nappa / Raditz / Saiyans
		createEntity(EntityGinyuGoku.class, 64, "ginyuGoku");
		createEntity(EntityGinyuGoku.class, 64, "ginyuGoku"); // duplicate
		createEntity(EntityNappa.class, 64, "nappa");
		createEntity(EntityNappaDamaged.class, 64, "nappaDamaged");
		createEntity(EntityRaditz.class, 64, "raditz");
		createEntity(EntityRecoomeDamaged.class, 64, "recoomeDamaged");
		// -- Piccolo (Z)
		createEntity(EntityPiccolo.class, 64, "piccolo");
		createEntity(EntityPiccoloInjury.class, 64, "PiccoloInjury");
		// -- Trunks (Z)
		createEntity(EntityTrunksArmor.class, 64, "trunksArmor");
		createEntity(EntityTrunksArmorSsj.class, 64, "trunksArmorSsj");
		createEntity(EntityTrunksArmorSsjG2.class, 64, "trunksArmorSsjG2");
		createEntity(EntityTrunksArmorSsjG3.class, 64, "trunksArmorSsjG3");
		createEntity(EntityTrunksFutur.class, 64, "trunksFutur");
		createEntity(EntityTrunksFuturSsj.class, 64, "trunksFuturSsj");
		createEntity(EntityTrunksFuturSuper.class, 64, "trunksFuturSuper");
		createEntity(EntityTrunksFuturSuperSsj.class, 64, "trunksFuturSuperSsj");
		createEntity(EntityTrunksFuturSuperSsj2.class, 64, "trunksFuturSuperSsj2");
		createEntity(EntityTrunksFuturSuperSsjG3.class, 64, "trunksFuturSuperSsjG3");
		createEntity(EntityTrunksFuturSuperSsjRage.class, 64, "trunksFuturSuperSsjRage");
		createEntity(EntityTrunksKid.class, 64, "trunksKid");
		createEntity(EntityTrunksKidSsj.class, 64, "trunksKidSsj");
		// -- Vegeta (Z)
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
		createEntity(EntityVegetaSsjbe.class, 64, "vegetaSsjbe");
		createEntity(EntityVegetaSsjg.class, 64, "vegetaSsjg");
		createEntity(EntityVegetaSsjb.class, 64, "vegetaSsjb");
		createEntity(EntityVegetaZw.class, 64, "Vegetazw");

		// ===== DBZ Movies (剧场版) =====
		// -- Abo / Kado / Aka
		createEntity(EntityAbo.class, 64, "abo");
		createEntity(EntityAka.class, 64, "aka");
		createEntity(EntityKado.class, 64, "kado");
		// -- Android 13-15
		createEntity(EntityAndroid13.class, 64, "android13");
		createEntity(EntityAndroid13Super.class, 64, "android13Super");
		createEntity(EntityAndroid14.class, 64, "android14");
		createEntity(EntityAndroid15.class, 64, "android15");
		// -- Bio-Warriors
		createEntity(EntityArbee.class, 64, "arbee");
		createEntity(EntityBido.class, 64, "bido");
		createEntity(EntityBioWarrior1.class, 64, "bioWarrior1");
		createEntity(EntityBioWarrior2.class, 64, "bioWarrior2");
		createEntity(EntityBioWarrior3.class, 64, "bioWarrior3");
		createEntity(EntityBioWarrior4.class, 64, "bioWarrior4");
		createEntity(EntityBioWarrior5.class, 64, "bioWarrior5");
		createEntity(EntityBioWarrior6.class, 64, "bioWarrior6");
		createEntity(EntityBudo.class, 64, "budo");
		createEntity(EntityGure.class, 64, "gure");
		createEntity(EntityJiku.class, 64, "jiku");
		createEntity(EntityKawazu.class, 64, "kawazu");
		createEntity(EntityKinkarn.class, 64, "kinkarn");
		createEntity(EntityPonkarn.class, 64, "ponkarn");
		createEntity(EntitySkud.class, 64, "skud");
		// -- Bojack
		createEntity(EntityAngol.class, 64, "angol");
		createEntity(EntityBojack.class, 64, "bojack");
		createEntity(EntityBojackSuper.class, 64, "bojackSuper");
		createEntity(EntityBujin.class, 64, "bujin");
		createEntity(EntityKogu.class, 64, "kogu");
		createEntity(EntityKoguSuper.class, 64, "koguSuper");
		createEntity(EntityZangya.class, 64, "zangya");
		// -- Broly (Z)
		createEntity(EntityBrolyZBase.class, 64, "brolyZBase");
		createEntity(EntityBrolyZBio.class, 64, "brolyZBio");
		createEntity(EntityBrolyZLSsj.class, 64, "brolyZLSsj");
		createEntity(EntityBrolyZLSsj3.class, 64, "brolyZLSsj3");
		createEntity(EntityBrolyZSsj.class, 64, "brolyZSsj");
		createEntity(EntityBrolyZ2Ssj.class, 64, "brolyZ2Ssj");
		createEntity(EntityMoah.class, 64, "moah");
		createEntity(EntityParagus.class, 64, "paragus");
		createEntity(EntityParagusSoldier.class, 64, "paragusSoldier");
		// -- Cooler
		createEntity(EntityCooler.class, 64, "cooler");
		createEntity(EntityCoolerFifthForm.class, 64, "coolerFifthForm");
		createEntity(EntityCoolerMetal.class, 64, "coolerMetal");
		createEntity(EntityCoolerMetalTrueForm.class, 64, "coolerMetalTrueForm");
		createEntity(EntityGoldCooler.class, 64, "GoldCooler");
		createEntity(EntityGoldCoolerFifthForm.class, 64, "hjgl");
		createEntity(EntityGoldCoolerMetal.class, 64, "GoldCoolerMetal");
		createEntity(EntityGoldCoolerMetalFifthForm.class, 64, "GoldCoolerMetalFifthForm");
		createEntity(EntityZsCoolerFifthForm.class, 64, "zsgl");
		// -- Cooler's Armored Squadron
		createEntity(EntityDore.class, 64, "dore");
		createEntity(EntityNeiz.class, 64, "neiz");
		createEntity(EntitySalza.class, 64, "salza");
		// -- Dr. Wheelo
		createEntity(EntityDrWheelo.class, 64, "drWheelo");
		createEntity(EntityEbifurya.class, 64, "ebifurya");
		createEntity(EntityKishime.class, 64, "kishime");
		createEntity(EntityMisokatsun.class, 64, "misokatsun");
		// -- Garlic Jr
		createEntity(EntityAngila.class, 64, "angila");
		createEntity(EntityGarlicJr.class, 64, "garlicJr");
		createEntity(EntityGarlicJrSuper.class, 64, "garlicJrSuper");
		createEntity(EntityGinger.class, 64, "ginger");
		createEntity(EntityNicky.class, 64, "nicky");
		createEntity(EntitySansho.class, 64, "sansho");
		// -- Hatchiyack
		createEntity(EntityCyclopianGuard.class, 64, "cyclopianGuard");
		createEntity(EntityHatchiyack.class, 64, "hatchiyack");
		createEntity(EntityHatchiyackGiant.class, 64, "hatchiyackGiant");
		createEntity(EntityHatchiyackSuper.class, 64, "hatchiyackSuper");
		// -- Hirudegarn
		createEntity(EntityHirudegarnBottom.class, 64, "hirudegarnBottom");
		createEntity(EntityHirudegarnPost.class, 64, "hirudegarnPost");
		createEntity(EntityHirudegarnPre.class, 64, "hirudegarnPre");
		createEntity(EntityHirudegarnUpper.class, 64, "hirudegarnUpper");
		createEntity(EntityHoi.class, 64, "hoi");
		// -- Janemba
		createEntity(EntityJanemba.class, 64, "janemba");
		createEntity(EntityJanembaSuper.class, 64, "janembaSuper");
		// -- Slug
		createEntity(EntityMedamatcha.class, 64, "medamatcha");
		createEntity(EntityMedamatchaClone.class, 64, "medamatchaClone");
		createEntity(EntitySlugGiant.class, 64, "slugGiant");
		createEntity(EntitySlugOld.class, 64, "slugOld");
		createEntity(EntitySlugSoldier.class, 64, "slugSoldier");
		createEntity(EntitySlugYoung.class, 64, "slugYoung");
		createEntity(EntityWings.class, 64, "wings");
		createEntity(EntityZeeun.class, 64, "zeeun");
		// -- Turles
		createEntity(EntityAmond.class, 64, "amond");
		createEntity(EntityBiomen.class, 64, "biomen");
		createEntity(EntityCacao.class, 64, "cacao");
		createEntity(EntityDaiz.class, 64, "daiz");
		createEntity(EntityLakasei.class, 64, "lakasei");
		createEntity(EntityRasin.class, 64, "rasin");
		createEntity(EntityTurles1.class, 64, "turles1");
		createEntity(EntityTurles2.class, 64, "turles2");
		createEntity(EntityTurles3.class, 64, "turles3");

		// ===== DBGT =====
		// -- Baby
		createEntity(EntityBb.class, 64, "beibi");
		createEntity(EntityBb2.class, 64, "beibi2");
		createEntity(EntityBbGoldOozaru.class, 64, "beibiGoldOozaru");
		createEntity(EntityBbssj.class, 64, "beibissj");
		createEntity(EntityBbssj2.class, 64, "beibissj2");
		// -- Fusion (GT)
		createEntity(EntityGTGogetaSsj4.class, 64, "gogetaSsj4");
		// -- Gohan (GT)
		createEntity(EntityGTgohan.class, 64, "GTgohan");
		createEntity(EntityGTgohan2.class, 64, "GTgohan2");
		createEntity(EntityGTgohanSsj.class, 64, "GTgohanSsj");
		// -- Goku (GT)
		createEntity(EntityGTgoku.class, 64, "GTgoku");
		createEntity(EntityGTgokuChild.class, 64, "GTgokuChild");
		createEntity(EntityGTgokuSsj.class, 64, "GTgokuSsj");
		createEntity(EntityGTgokuSsj2.class, 64, "GTgokuSsj2");
		createEntity(EntityGTgokuSsj3.class, 64, "GTgokuSsj3");
		createEntity(EntityGTgokuSsjChild.class, 64, "GTgokudSsjChil");
		createEntity(EntityGTgokuSsj2Child.class, 64, "GTgokuSsj2Child");
		createEntity(EntityGTgokuSsj3Child.class, 64, "GTgokuSsj3Child");
		createEntity(EntityGokuSsj4.class, 64, "gokuSsj4");
		// -- GT Other
		createEntity(EntityDragon.class, 64, "GTDragon");
		createEntity(EntityFu.class, 64, "fu");
		createEntity(Entityhetilierde.class, 64, "hetilierde");
		createEntity(EntityJs.class, 64, "jiasi");
		createEntity(EntityLedgic.class, 64, "Ledgic");
		createEntity(Entitylierde.class, 64, "lierde");
		createEntity(Entitylude.class, 64, "lude");
		createEntity(EntityludeFullPower.class, 64, "ludeFullPower");
		createEntity(EntityMara.class, 64, "mara");
		createEntity(EntityMara_Fusion.class, 64, "mara3");
		createEntity(EntityMara_Young.class, 64, "mara2");
		createEntity(Entityomega.class, 64, "omega");
		createEntity(Entityomega2.class, 64, "omega2");
		createEntity(EntityPikkon.class, 64, "Pikkon");
		createEntity(EntityZsfls.class, 64, "zsfls");
		// -- Shadow Dragons
		createEntity(Entity2Stars.class, 64, "2Stars");
		createEntity(Entity3Stars.class, 64, "3Stars");
		createEntity(Entity4Stars.class, 64, "4Stars");
		createEntity(Entity4StarsFullPower.class, 64, "4StarsFullPower");
		createEntity(Entity5Stars.class, 64, "5Stars");
		createEntity(Entity5StarsFullPower.class, 64, "5StarsFullPower");
		createEntity(Entity6Stars.class, 64, "6Stars");
		createEntity(Entity6StarsTrueform.class, 64, "6StarsTrueform");
		createEntity(Entity7Stars.class, 64, "7Stars");
		createEntity(Entity7StarsPan.class, 64, "7StarsPan");
		createEntity(Entity7StarsTrue.class, 64, "7StarsTrue");
		// -- Super 17
		createEntity(EntitySuper17.class, 64, "super17");
		// -- Trunks (GT)
		createEntity(EntityGTTrunks.class, 64, "GTTrunks");
		createEntity(EntityGTTrunksSsj.class, 64, "GTTrunksSsj");
		// -- Vegeta (GT)
		createEntity(EntityGTvegeta.class, 64, "GTvegeta");
		createEntity(EntityGTvegeta2.class, 64, "GTvegeta2");
		createEntity(EntityGTvegeta2Ssj.class, 64, "GTvegeta2Ssj");
		createEntity(EntityGTvegeta2Ssj2.class, 64, "GTvegeta2Ssj2");
		createEntity(EntityGTvegetaSsj.class, 64, "GTvegetaSsj");
		createEntity(EntityGTvegetaSsj2.class, 64, "GTvegetaSsj2");
		createEntity(EntityVegetaSsj4.class, 64, "VegetaSsj4");

		// ===== DBS (龙珠超) =====
		// -- Pride Troopers
		createEntity(EntityBergamoNinjin.class, 64, "bergamo");
		createEntity(EntityCocotteNinjin.class, 64, "cocotte");
		createEntity(EntityKahseralNinjin.class, 64, "kahseral");
		createEntity(EntityKettle.class, 64, "kettle");
		createEntity(EntityKnsi.class, 64, "knsi");
		createEntity(EntityLavenderNinjin.class, 64, "lavender");
		createEntity(EntityTupper.class, 64, "tupper");
		createEntity(EntityVewon.class, 64, "vewon");
		createEntity(EntityZoire.class, 64, "zoire");
		// -- DBS Characters
		createEntity(EntityGokuBlackR.class, 64, "gokuBlackR");
		createEntity(EntityGokuBlackSsj.class, 64, "gokuBlackSsj");
		createEntity(EntityHit.class, 64, "hit");
		createEntity(EntityMonaka.class, 64, "monaka");
		createEntity(EntityWhis.class, 64, "whis");
		// -- Goku (DBS)
		createEntity(EntityGokuSuper.class, 64, "gokuSuper");
		createEntity(EntityGokuSuperSsj.class, 64, "gokuSuperSsj");
		createEntity(EntityGokuSuperSsjb.class, 64, "gokuSuperSsjb");
		createEntity(EntityGokuUI.class, 64, "gokuUi");
		createEntity(EntityGokuUIM.class, 64, "gokuUiM");
		createEntity(EntityGokuYardrat.class, 64, "gokuYardrat");
		createEntity(EntityGokuYardratSsj.class, 64, "gokuYardratSsj");
		// -- Namekians (DBS)
		createEntity(EntityNail.class, 64, "nail");
		createEntity(EntityPilina.class, 64, "pilina");
		createEntity(EntitySaonel.class, 64, "saonel");
		// -- Piccolo (DBS)
		createEntity(EntityPiccolo2.class, 64, "Piccolo2");
		createEntity(EntityPiccolo3.class, 64, "Piccolo3");
		createEntity(EntityPiccolo4.class, 64, "Piccolo4");
		createEntity(EntityPiccolo5.class, 64, "Piccolo5");
		// -- Super Hero
		createEntity(EntityCellmax.class, 64, "cellmax");
		createEntity(EntityCellperfectmax.class, 64, "cellperfectmax");
		createEntity(EntityGamma1.class, 64, "Gamma1");
		createEntity(EntityGamma2.class, 64, "Gamma2");
		// -- Vegeta (DBS)
		createEntity(EntityVegetaCopy.class, 64, "vegetaCopy");
		createEntity(EntityVegetaCopyBlue.class, 64, "vegetaBlueCopy");
		createEntity(EntityVegetaSuper.class, 64, "vegetaSuper");
		createEntity(EntityVegetaSuperSsj.class, 64, "vegetaSuperSsj");
		createEntity(EntityVegetaSuperSsjb.class, 64, "vegetaSuperSsjb");

		// ===== DBAF (同人/AF) =====
		createEntity(EntityBzGokuSsj.class, 64, "Bzgokussj");
		createEntity(EntityGokuSsj5.class, 64, "gokuSsj5");
		createEntity(EntityXicor.class, 64, "Xicor");
		createEntity(EntityXicorSsj.class, 64, "XicorSsj");

		// ===== DAIMA (龙珠大魔) =====
		createEntity(EntityDAIMAGoku.class, 64, "DAIMAGoku");
		createEntity(EntityDAIMAGokuSsj.class, 64, "DAIMAGokuSsj");
		createEntity(EntityDAIMAGokuSsj2.class, 64, "DAIMAGokuSsj2");
		createEntity(EntityDAIMAGokuSsj3.class, 64, "DAIMAGokuSsj3");
		createEntity(EntityDAIMAGokuSsj4.class, 64, "DAIMAGokuSsj4");
		createEntity(EntityDAIMAMajinDuu.class, 64, "MajinDuu");
		createEntity(EntityDAIMAMajinDuuSsj3.class, 64, "MajinDuu2");
		createEntity(EntityDAIMAMajinKuu.class, 64, "MajinKuu");
		createEntity(EntityDAIMAPorunga.class, 64, "DAIMAPorunga");
		createEntity(EntityDAIMAVegetaSsj3.class, 64, "DAIMAVegetaSsj3");
		createEntity(EntityGomahThirdEye.class, 64, "GomahThirdEye");
		createEntity(EntityGomahThirdEyeGigantic.class, 64, "GomahThirdEyeGigantic");
		createEntity(EntityPorungaNinjin.class, 64, "PorungaNinjin");
		createEntity(EntityTamagami_1.class, 64, "Tamagami1");
		createEntity(EntityTamagami_2.class, 64, "Tamagami2");
		createEntity(EntityTamagami_3.class, 64, "Tamagami3");

		// ===== XENO =====
		// -- Gohan (XENO)
		createEntity(EntityGohan2XENO.class, 64, "XENOgohan2");
		createEntity(EntityGohanSsj2XENO.class, 64, "XENOgohanSsj2");
		createEntity(EntityGohanSsj3XENO.class, 64, "XENOgohanSsj3");
		createEntity(EntityGohanSsj4XENO.class, 64, "XENOgohanSsj4");
		createEntity(EntityGohanSsjXENO.class, 64, "XENOgohanSsj");
		createEntity(EntityGohanUltimateXENO.class, 64, "gohanUltimateXENO");
		createEntity(EntityGohanXENO.class, 64, "XENOgohan");
		// -- Goku (XENO)
		createEntity(EntityGoku2Ssj2XENO.class, 64, "XENOGoku2Ssj2");
		createEntity(EntityGoku2Ssj3XENO.class, 64, "XENOGoku2Ssj3");
		createEntity(EntityGoku2SsjXENO.class, 64, "XENOGoku2Ssj");
		createEntity(EntityGoku2XENO.class, 64, "XENOGoku2");
		createEntity(EntityGokuSsj2XENO.class, 64, "XENOGokuSsj2");
		createEntity(EntityGokuSsj3XENO.class, 64, "XENOGokuSsj3");
		createEntity(EntityGokuSsj4XENO.class, 64, "XENOGokuSsj4");
		createEntity(EntityGokuSsjXENO.class, 64, "XENOGokuSsj");
		createEntity(EntityGokuXENO.class, 64, "XENOGoku");
		// -- Vegeta (XENO)
		createEntity(EntityVegeta2Ssj3XENO.class, 64, "XENOvegeta2Ssj3");
		createEntity(EntityVegetaSsj3XENO.class, 64, "XENOvegetaSsj3");
		createEntity(EntityVegetaSsj4XENO.class, 64, "XENOVegetaSsj4");
		createEntity(Entityvegeta2Ssj2XENO.class, 64, "XENOvegeta2Ssj2");
		createEntity(Entityvegeta2SsjXENO.class, 64, "XENOvegeta2Ssj");
		createEntity(Entityvegeta2XENO.class, 64, "XENOvegeta2");
		createEntity(EntityvegetaSsj2XENO.class, 64, "XENOvegetaSsj2");
		createEntity(EntityvegetaSsjXENO.class, 64, "XENOvegetaSsj");
		createEntity(EntityvegetaXENO.class, 64, "XENOvegeta");
		// -- Vegeto (XENO)
		createEntity(EntityvegetoSsjXENO.class, 64, "XENOvegetoSsj");
		createEntity(EntityvegetoXENO.class, 64, "XENOvegeto");

		// ===== IF (IF系列) =====
		createEntity(EntityBlockGohanUltimate.class, 64, "BlockGohan");
		createEntity(EntityBlockGoku.class, 64, "BlockGoku");
		createEntity(EntityBlockGokuSsjR.class, 64, "BlockGokuSsjR");
		createEntity(EntityBlockGokuSsjR3.class, 64, "BlockGokuSsjR3");
		createEntity(EntityGohanSsj4.class, 64, "gohanSsj4");
		createEntity(EntityKanba.class, 64, "kanba");
		createEntity(EntityKanbaSsj2.class, 64, "kanbassj2");
		createEntity(EntityKanbaSsj3.class, 64, "kanbassj3");
		createEntity(EntityKanbaSsjoozaru.class, 64, "kanbassjoozaru");
		createEntity(EntityKanbassj.class, 64, "kanbassj");

		// ===== doujin (同人/其他) =====
		createEntity(EntityBdkNinjin.class, 64, "bdk");
		createEntity(EntityBdkSsj4.class, 64, "bdkssj4");
		createEntity(EntityBdkssj3Ninjin.class, 64, "bdkssj3");
		createEntity(EntityBdkssjb3Ninjin.class, 64, "bdkssjb3");
		createEntity(EntityBdkssjbNinjin.class, 64, "bdkssjb");
		createEntity(EntityBdkssjNinjin.class, 64, "bdkssj");
		createEntity(Entityglnl.class, 64, "glnl");
	}

	// simpleEntity
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void createEntity(Class entityClass, int trackingRange, String entityName)
	{
		EntityRegistry.registerModEntity(entityClass, entityName, entityId, ModVars.MOD_ID, trackingRange, 1, true);
		entityId++;
	}
}
