package hedaox.ninjinentities.entities;

/**
 * Pure combat-tuning math extracted from EntityDBCNinjin.
 *
 * <p>No Minecraft classes, global state or config reads here: callers pass
 * the current values in, which makes these rules unit-testable and keeps the
 * big entity class as a thin orchestrator.</p>
 */
public final class NinjinCombatMath {

    private NinjinCombatMath() {}

    public static EntityDBCNinjin.Mentality mentalityFromRatio(double ratio) {
        if (ratio >= 2.0D) return EntityDBCNinjin.Mentality.CONTEMPT;
        if (ratio >= 1.2D) return EntityDBCNinjin.Mentality.CONFIDENT;
        if (ratio >= 0.7D) return EntityDBCNinjin.Mentality.SERIOUS;
        if (ratio >= 0.35D) return EntityDBCNinjin.Mentality.DESPERATE;
        return EntityDBCNinjin.Mentality.FEARFUL;
    }

    /**
     * Geometric-mean power ratio used by the mentality system. Bad/zero
     * denominators fall back to sane positive values instead of producing
     * NaN/infinity across the whole AI.
     */
    public static double powerRatio(double npcAtk, double npcHp, double pAtk, double pMaxHp,
                                    double hpFrac, int playerKi, double evenAtk, double evenHp,
                                    double npcPowerBias) {
        double atk = finitePositiveOr(npcAtk, 1.0D);
        double hp = finitePositiveOr(npcHp, 1.0D);
        double pa = finitePositiveOr(pAtk, 1.0D);
        double ph = finitePositiveOr(pMaxHp, 1.0D);
        double ea = evenAtk > 0.1D && Double.isFinite(evenAtk) ? evenAtk : 2.0D;
        double eh = evenHp > 0.1D && Double.isFinite(evenHp) ? evenHp : 3.0D;
        double bias = Double.isFinite(npcPowerBias) ? npcPowerBias : 1.0D;
        double ratio = Math.sqrt((atk / pa / ea) * (hp / ph / eh)) * bias;
        if (hpFrac < 0.30D) ratio *= 1.25D;
        if (playerKi <= 0) ratio *= 1.15D;
        return Double.isFinite(ratio) ? ratio : 0.0D;
    }

    private static double finitePositiveOr(double value, double fallback) {
        return Double.isFinite(value) && value > 0.0D ? value : fallback;
    }

    public static EntityDBCNinjin.CombatProfile profileFromAttacks(byte[] attacks) {
        boolean hasBig = false, hasSmall = false, hasWave = false;
        if (attacks != null) {
            for (byte t : attacks) {
                if (t == 5) hasBig = true;
                else if (t == 6) hasSmall = true;
                else if (t == 3 || t == 4) hasWave = true;
            }
        }
        if (hasBig) return EntityDBCNinjin.CombatProfile.SNIPER;
        if (hasSmall) return EntityDBCNinjin.CombatProfile.HARASSER;
        if (hasWave) return EntityDBCNinjin.CombatProfile.TANK;
        return EntityDBCNinjin.CombatProfile.BRAWLER;
    }

    // ===== mentality modifiers (preserve the in-game tuning values) =====

    public static double rangeMultiplier(EntityDBCNinjin.Mentality mentality,
                                         EntityDBCNinjin.ArroganceStage arrogance) {
        if (arrogance == EntityDBCNinjin.ArroganceStage.ANNOYED) return 0.85D;
        switch (mentality) {
            case FEARFUL: return 1.5D;
            case CONTEMPT: return 1.2D;
            case DESPERATE: return 0.75D;
            default: return 1.0D;
        }
    }

    public static double volleyMultiplier(EntityDBCNinjin.Mentality mentality,
                                          EntityDBCNinjin.ArroganceStage arrogance) {
        if (arrogance == EntityDBCNinjin.ArroganceStage.ANNOYED) return 0.85D;
        switch (mentality) {
            case CONTEMPT: return 1.8D;
            case CONFIDENT: return 1.2D;
            case DESPERATE: return 0.7D;
            case FEARFUL: return 1.3D;
            default: return 1.0D;
        }
    }

    public static double chargeMultiplier(EntityDBCNinjin.Mentality mentality,
                                          EntityDBCNinjin.ArroganceStage arrogance) {
        if (arrogance == EntityDBCNinjin.ArroganceStage.ANNOYED) return 0.9D;
        switch (mentality) {
            case CONTEMPT: return 1.5D;
            case CONFIDENT: return 1.15D;
            case DESPERATE: return 0.75D;
            case FEARFUL: return 1.2D;
            default: return 1.0D;
        }
    }

    public static int barrageBonus(EntityDBCNinjin.Mentality mentality,
                                   EntityDBCNinjin.ArroganceStage arrogance) {
        if (arrogance == EntityDBCNinjin.ArroganceStage.ANNOYED) return 1;
        switch (mentality) {
            case CONTEMPT: return -2;
            case DESPERATE: return 2;
            case FEARFUL: return -2;
            default: return 0;
        }
    }

    // ===== profile modifiers =====

    public static double profileChargeMultiplier(EntityDBCNinjin.CombatProfile profile) {
        switch (profile) {
            case SNIPER: return 1.15D;
            case HARASSER: return 0.85D;
            default: return 1.0D;
        }
    }

    public static double profileVolleyMultiplier(EntityDBCNinjin.CombatProfile profile) {
        switch (profile) {
            case SNIPER: return 1.25D;
            case HARASSER: return 0.7D;
            case TANK: return 0.95D;
            default: return 1.1D;
        }
    }

    public static int profileBarrageBonus(EntityDBCNinjin.CombatProfile profile) {
        switch (profile) {
            case HARASSER: return 2;
            case SNIPER: return -1;
            case BRAWLER: return -1;
            default: return 0;
        }
    }

    public static int disengageDivisor(EntityDBCNinjin.CombatProfile profile,
                                       EntityDBCNinjin.Mentality mentality) {
        int base;
        switch (profile) {
            case SNIPER: base = 12; break;
            case HARASSER: base = 20; break;
            case BRAWLER: base = 40; break;
            default: base = 80; break;
        }
        switch (mentality) {
            case CONTEMPT: base = Math.min(base, 14); break;
            case FEARFUL: base = 8; break;
            case DESPERATE: base = Math.max(base, 60); break;
            default: break;
        }
        return Math.max(4, base);
    }

    // ===== health-phase modifiers =====

    public static double phaseChargeMultiplier(int phase, boolean enabled) {
        if (!enabled) return 1.0D;
        switch (phase) {
            case 1: return 0.9D;
            case 2: return 0.8D;
            case 3: return 0.65D;
            default: return 1.0D;
        }
    }

    public static double phaseVolleyMultiplier(int phase, boolean enabled) {
        if (!enabled) return 1.0D;
        switch (phase) {
            case 1: return 0.9D;
            case 2: return 0.75D;
            case 3: return 0.6D;
            default: return 1.0D;
        }
    }

    public static int phaseBarrageBonus(int phase, boolean enabled) {
        return enabled ? Math.min(3, phase) : 0;
    }

    // ===== taunt entity filter =====

    /** Case-insensitive token list membership: comma separated fragments against a haystack. */
    public static boolean containsToken(String list, String haystack) {
        if (list == null || list.isEmpty() || haystack == null) return false;
        for (String token : list.split(",")) {
            String t = token.trim().toLowerCase();
            if (!t.isEmpty() && haystack.contains(t)) return true;
        }
        return false;
    }

    /**
     * BLACKLIST: listed names are muted. WHITELIST: only listed names speak.
     * alwaysAllowed wins even when a substring also hits a blacklist entry
     * (e.g. "gokuBlack" when "goku" is blacklisted).
     */
    public static boolean tauntAllowed(String mode, String list, String alwaysAllowed, String self) {
        if (mode == null || "NONE".equals(mode) || list == null || list.isEmpty()) return true;
        boolean listed = containsToken(list, self);
        if (listed && containsToken(alwaysAllowed, self)) return true;
        if ("WHITELIST".equals(mode)) return listed;
        return !listed;
    }
}
