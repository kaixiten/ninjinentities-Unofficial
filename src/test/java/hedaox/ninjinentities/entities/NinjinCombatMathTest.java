package hedaox.ninjinentities.entities;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import hedaox.ninjinentities.entities.EntityDBCNinjin.ArroganceStage;
import hedaox.ninjinentities.entities.EntityDBCNinjin.CombatProfile;
import hedaox.ninjinentities.entities.EntityDBCNinjin.Mentality;

public class NinjinCombatMathTest {

    @Test
    public void mentalityThresholdsAreInclusiveAtBoundaries() {
        assertEquals(Mentality.CONTEMPT, NinjinCombatMath.mentalityFromRatio(2.0D));
        assertEquals(Mentality.CONFIDENT, NinjinCombatMath.mentalityFromRatio(1.999D));
        assertEquals(Mentality.CONFIDENT, NinjinCombatMath.mentalityFromRatio(1.2D));
        assertEquals(Mentality.SERIOUS, NinjinCombatMath.mentalityFromRatio(1.199D));
        assertEquals(Mentality.SERIOUS, NinjinCombatMath.mentalityFromRatio(0.7D));
        assertEquals(Mentality.DESPERATE, NinjinCombatMath.mentalityFromRatio(0.699D));
        assertEquals(Mentality.DESPERATE, NinjinCombatMath.mentalityFromRatio(0.35D));
        assertEquals(Mentality.FEARFUL, NinjinCombatMath.mentalityFromRatio(0.349D));
    }

    @Test
    public void equalBaselineAtTwoTimesAttackAndThreeTimesHpGivesRatioOne() {
        double ratio = NinjinCombatMath.powerRatio(2.0D, 300.0D, 1.0D, 100.0D, 1.0D, 50, 2.0D, 3.0D, 1.0D);
        assertEquals(1.0D, ratio, 1.0E-9D);
        assertEquals(Mentality.SERIOUS, NinjinCombatMath.mentalityFromRatio(ratio));
    }

    @Test
    public void lowPlayerHpAndEmptyKiIncreaseArroganceRatio() {
        double base = NinjinCombatMath.powerRatio(2.0D, 300.0D, 1.0D, 100.0D, 1.0D, 50, 2.0D, 3.0D, 1.0D);
        double low = NinjinCombatMath.powerRatio(2.0D, 300.0D, 1.0D, 100.0D, 0.29D, 50, 2.0D, 3.0D, 1.0D);
        double noKi = NinjinCombatMath.powerRatio(2.0D, 300.0D, 1.0D, 100.0D, 1.0D, 0, 2.0D, 3.0D, 1.0D);
        assertEquals(base * 1.25D, low, 1.0E-9D);
        assertEquals(base * 1.15D, noKi, 1.0E-9D);
    }

    @Test
    public void invalidInputsDoNotProduceNaN() {
        double ratio = NinjinCombatMath.powerRatio(Double.NaN, 0.0D, -1.0D, Double.NaN,
            Double.NaN, 0, 0.0D, -5.0D, Double.NaN);
        assertTrue(Double.isFinite(ratio));
        assertTrue(Double.isFinite(NinjinCombatMath.powerRatio(1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1, 2.0D, 3.0D, 0.0D)));
    }

    @Test
    public void profileComesFromAttackFamilyWithBigKiFirst() {
        assertEquals(CombatProfile.SNIPER, NinjinCombatMath.profileFromAttacks(new byte[]{1, 5, 6}));
        assertEquals(CombatProfile.HARASSER, NinjinCombatMath.profileFromAttacks(new byte[]{1, 6}));
        assertEquals(CombatProfile.TANK, NinjinCombatMath.profileFromAttacks(new byte[]{4}));
        assertEquals(CombatProfile.BRAWLER, NinjinCombatMath.profileFromAttacks(new byte[]{1, 2}));
        assertEquals(CombatProfile.BRAWLER, NinjinCombatMath.profileFromAttacks(null));
    }

    @Test
    public void mentalityModifiersPreserveTunedValues() {
        assertEquals(1.2D, NinjinCombatMath.rangeMultiplier(Mentality.CONTEMPT, ArroganceStage.NONE), 0.0D);
        assertEquals(0.85D, NinjinCombatMath.rangeMultiplier(Mentality.CONTEMPT, ArroganceStage.ANNOYED), 0.0D);
        assertEquals(1.8D, NinjinCombatMath.volleyMultiplier(Mentality.CONTEMPT, ArroganceStage.NONE), 0.0D);
        assertEquals(0.7D, NinjinCombatMath.volleyMultiplier(Mentality.DESPERATE, ArroganceStage.NONE), 0.0D);
        assertEquals(0.65D, NinjinCombatMath.phaseChargeMultiplier(3, true), 0.0D);
        assertEquals(1.0D, NinjinCombatMath.phaseChargeMultiplier(3, false), 0.0D);
        assertEquals(3, NinjinCombatMath.phaseBarrageBonus(3, true));
        assertEquals(0, NinjinCombatMath.phaseBarrageBonus(3, false));
        assertEquals(-2, NinjinCombatMath.barrageBonus(Mentality.CONTEMPT, ArroganceStage.NONE));
        assertEquals(1, NinjinCombatMath.barrageBonus(Mentality.SERIOUS, ArroganceStage.ANNOYED));
    }

    @Test
    public void profileAndPhaseMultipliersAreDistinct() {
        assertEquals(1.15D, NinjinCombatMath.profileChargeMultiplier(CombatProfile.SNIPER), 0.0D);
        assertEquals(0.85D, NinjinCombatMath.profileChargeMultiplier(CombatProfile.HARASSER), 0.0D);
        assertEquals(0.7D, NinjinCombatMath.profileVolleyMultiplier(CombatProfile.HARASSER), 0.0D);
        assertEquals(1.1D, NinjinCombatMath.profileVolleyMultiplier(CombatProfile.BRAWLER), 0.0D);
        assertEquals(2, NinjinCombatMath.profileBarrageBonus(CombatProfile.HARASSER));
        assertEquals(0.9D, NinjinCombatMath.phaseVolleyMultiplier(1, true), 0.0D);
        assertEquals(0.6D, NinjinCombatMath.phaseVolleyMultiplier(3, true), 0.0D);
    }

    @Test
    public void disengageUsesProfileAndMentalityCaps() {
        assertEquals(12, NinjinCombatMath.disengageDivisor(CombatProfile.SNIPER, Mentality.SERIOUS));
        assertEquals(14, NinjinCombatMath.disengageDivisor(CombatProfile.TANK, Mentality.CONTEMPT));
        assertEquals(8, NinjinCombatMath.disengageDivisor(CombatProfile.TANK, Mentality.FEARFUL));
        assertEquals(80, NinjinCombatMath.disengageDivisor(CombatProfile.TANK, Mentality.SERIOUS));
        assertEquals(60, NinjinCombatMath.disengageDivisor(CombatProfile.BRAWLER, Mentality.DESPERATE));
    }

    @Test
    public void tauntRulesHandleBlacklistWhitelistAndAlwaysAllowed() {
        String self = "entitygokublack,black";
        assertFalse(NinjinCombatMath.tauntAllowed("BLACKLIST", "goku,vegeta", "", self));
        assertTrue(NinjinCombatMath.tauntAllowed("BLACKLIST", "goku,vegeta", "gokublack", self));
        assertFalse(NinjinCombatMath.tauntAllowed("WHITELIST", "goku,vegeta", "", "entityrandom,random"));
        assertTrue(NinjinCombatMath.tauntAllowed("WHITELIST", "goku,vegeta", "", "entityvegeta,vegeta"));
        assertTrue(NinjinCombatMath.tauntAllowed("NONE", "goku", "", self));
        assertTrue(NinjinCombatMath.tauntAllowed("BLACKLIST", "", "", self));
        assertFalse(NinjinCombatMath.containsToken(null, self));
        assertTrue(NinjinCombatMath.containsToken("goku, VEGETA", self));
    }
}
