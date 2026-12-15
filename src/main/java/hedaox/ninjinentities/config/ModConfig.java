package hedaox.ninjinentities.config;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;
import java.io.File;

public class ModConfig {

    // EntityMara 配置项
    public static int kiDrainInterval; // 时间间隔（ticks）
    public static double kiDrainRange; // 范围（格）
    public static String kiDrainAmount; // 扣除的 Ki 值（支持百分比或数值）

    // EntityMara_Young 配置项
    public static int kiDrainIntervalYoung; // 时间间隔（ticks）
    public static double kiDrainRangeYoung; // 范围（格）
    public static String kiDrainAmountYoung; // 扣除的 Ki 值（支持百分比或数值）

    // EntityMara_Fusion 配置项
    public static int kiDrainIntervalFusion; // 时间间隔（ticks）
    public static double kiDrainRangeFusion; // 范围（格）
    public static String kiDrainAmountFusion; // 扣除的 Ki 值（支持百分比或数值）

    // Ki 转换比例配置项
    public static double kiToHealthRatio; // Ki 转换为血量的比例（支持百分比或数值）
    public static String kiToMaxHealthRatio; // Ki 转换为血量上限的比例（支持百分比或数值）
    public static String kiToAttackRatio; // Ki 转换为攻击力的比例（支持百分比或数值）

    public static double kiToHealthRatioYoung; // Ki 转换为血量的比例（支持百分比或数值）
    public static String kiToMaxHealthRatioYoung; // Ki 转换为血量上限的比例（支持百分比或数值）
    public static String kiToAttackRatioYoung; // Ki 转换为攻击力的比例（支持百分比或数值）

    public static double kiToHealthRatioFusion; // Ki 转换为血量的比例（支持百分比或数值）
    public static String kiToMaxHealthRatioFusion; // Ki 转换为血量上限的比例（支持百分比或数值）
    public static String kiToAttackRatioFusion; // Ki 转换为攻击力的比例（支持百分比或数值）

    // Ki 转换上限配置项
    public static double maxHealthEnhancementLimit; // 血量上限增强的上限（百分比）
    public static double attackEnhancementLimit; // 攻击力增强的上限（百分比）

    //GokuUi
    public static double gokuUIDodgeRate;         // 闪避率
    public static double gokuUICounterChance;     // 闪避反击概率

    //GokuUiM
    public static double gokuUIMDodgeRate;         // 闪避率
    public static double gokuUIMCounterChance;     // 闪避反击概率

    //GogetaUI
    public static double GogetaUIDodgeRate;         // 闪避率
    public static double GogetaUICounterChance;     // 闪避反击概率

    //VegetoUI
    public static double VegetoUIDodgeRate;         // 闪避率
    public static double VegetoUICounterChance;     // 闪避反击概率

    //Whis
    public static double WhisDodgeRate;         // 闪避率
    public static double WhisCounterChance;     // 闪避反击概率

    //super17
    public static double attackBoostEnergyFactor;     // 能量伤害 → 提升量换算系数
    public static double attackBoostPercentPerHit;    // 每次最大提升量（相对于初始攻击力的百分比）
    public static double attackMaxPercent;            // 攻击力提升最大倍数（相对于初始攻击力）

    public static boolean useNewFlightAI; // 飞行

    // 战斗状态机
    public static boolean useNewCombatAI; // 战斗 AI 总开关
    public static double combatOrbitMinRange; // 环绕游走最近距离（格）
    public static double combatOrbitMaxRange; // 环绕游走最远距离（格）
    public static double combatMeleeRange; // 近战判定距离（格）

    // ==================== 战斗节奏 / 连发 / 性格 / 血量阶段 ====================
    public static int combatBarrageMin;            // 连发小气功：首发之后补打的最少发数
    public static int combatBarrageMax;            // 连发小气功：首发之后补打的最多发数
    public static int combatBarrageIntervalTicks;  // 连发每发间隔（tick）
    public static double combatSmallKiDamageDivisor; // 连发单发伤害除数（越小越疼，原本写死 5.0）
    public static int combatChargeTicks;           // 每轮齐射前的蓄力预告时长（tick，0 = 关闭）
    public static boolean combatPhasesEnabled;     // 血量阶段化（70/40/15%）
    public static String combatForcedProfile;      // 强制战斗性格（AUTO = 按攻击谱系自动判定）

    // ==================== 心态系统（属性压制 → 小瞧玩家）====================
    public static boolean combatDebugLog;            // Print [ninjin-mentality] tuning lines (off by default)
    public static String combatPreset;              // CUSTOM = keep individual settings; EASY/NORMAL/HARD = preset overrides
    public static boolean combatMentalityEnabled;   // 心态系统开关
    public static int combatMentalityRecheckTicks;  // 心态重估间隔（tick）
    public static double combatNpcPowerBias;        // NPC 实力评估偏置（>1 = 更容易小瞧玩家，调参用）
    public static String combatForcedMentality;     // 强制心态（AUTO = 按实力对比）
    public static double combatEvenAttackRatio;     // 势均力敌基准：NPC 攻击 ≤ 玩家这个倍数
    public static double combatEvenHealthRatio;     // 势均力敌基准：NPC 血量 ≤ 玩家这个倍数
    // 自大 → 烦躁 → 认真（三阶段）
    public static double combatArrogantTriggerHp;     // 玩家血量低于该% 且 NPC 占绝对优势 → 进入自大
    public static double combatArrogantRecoverHp;     // 玩家血量回到该% → 嘲讽几句后认真打
    public static double combatArrogantKeepDistance;  // 自大时保持的距离（格，绝不主动贴脸）
    public static int combatArrogantPotShotSeconds;   // 自大时低频率骚扰的间隔（秒）
    public static int combatArrogantPatienceSeconds;  // 玩家在自大状态下撑过这么多秒 → 烦躁，开始主动攻击
    public static int combatArroganceCooldownSeconds; // 认真之后的冷却（秒），期间不再自大
    public static boolean combatTauntMessages;        // 是否发嘲讽台词（自大/烦躁/初见时）
    public static int combatTauntIntervalSeconds;     // 嘲讽间隔（秒）
    public static String combatTauntFilterMode;       // BLACKLIST(名单里的不说) / WHITELIST(只有名单里的说) / NONE
    public static String combatTauntEntityList;       // 名单（类名或实体 ID 的模糊片段，逗号分隔）
    public static String combatTauntAlwaysAllowed;    // 强制允许（优先于名单，用于 GokuBlack 这类名字撞车的反派）
    // 气功开路（头顶被方块挡住时主动打掉）
    public static boolean combatBreakBlocks;          // 开关
    public static boolean combatBreakBlockDrops;      // 打掉的方块是否掉落物品
    public static boolean combatBreakBlockMine;       // 气功打不碎方块时，是否由 NPC 自己把方块拆掉（默认 false = 绕行）


    // 初始化配置
    public static void loadConfig(File configFile) {
        Configuration config = new Configuration(configFile);
        try {
            config.load();
            initConfig(config);
        } catch (Exception e) {
            // 处理异常
            e.printStackTrace();
        } finally {
            if (config.hasChanged()) {
                config.save();
            }
        }
    }
    /** Ki 扣除量格式：非负数值或百分比，例如 "1"、"1.5%" */
    private static final java.util.regex.Pattern KI_DRAIN_AMOUNT_PATTERN =
        java.util.regex.Pattern.compile("\\d+(?:\\.\\d+)?%?");

    /** 配置文件中数值/百分比列表的校验规则，防止负数和非法字符 */
    private static final java.util.regex.Pattern NUMBER_OR_PERCENT_PATTERN =
        java.util.regex.Pattern.compile("\\d+(?:\\.\\d+)?%?");

    /** 从配置数组中安全取值，越界或为空时回退到默认值 */
    private static String getValue(String[] values, int index, String defaultValue) {
        if (values == null || index < 0 || index >= values.length || values[index] == null) {
            return defaultValue;
        }
        return values[index];
    }

    /** 解析整数并限制在 [min, max] 之间，解析失败时返回默认值 */
    private static int parseInt(String value, int defaultValue, int min, int max) {
        try {
            double parsed = Double.parseDouble(value.trim());
            if (Double.isNaN(parsed)) {
                return defaultValue;
            }
            return (int) Math.max(min, Math.min(max, Math.floor(parsed)));
        } catch (Exception e) {
            return defaultValue;
        }
    }

    /** 解析浮点数并限制在 [min, max] 之间，NaN/解析失败时返回默认值 */
    private static double parseDouble(String value, double defaultValue, double min, double max) {
        try {
            double parsed = Double.parseDouble(value.trim());
            if (Double.isNaN(parsed)) {
                return defaultValue;
            }
            return Math.max(min, Math.min(max, parsed));
        } catch (Exception e) {
            return defaultValue;
        }
    }

    /**
     * 解析 "xx%" 形式的百分比（去掉百分号），结果限制在 [min, max] 之间。
     * 非法输入、缺少百分号时返回默认值。
     */
    private static double parsePercentage(String value, double defaultValue, double min, double max) {
        if (value == null || !value.trim().endsWith("%")) {
            return defaultValue;
        }
        String number = value.trim();
        number = number.substring(0, number.length() - 1).trim();
        try {
            double parsed = Double.parseDouble(number);
            if (Double.isNaN(parsed)) {
                return defaultValue;
            }
            return Math.max(min, Math.min(max, parsed));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /** 校验比例字符串（支持 "0.1" 或 "10%"），非法值/负数时回退到默认值 */
    private static String validateRatio(String value, String defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        String trimmed = value.trim();
        boolean percent = trimmed.endsWith("%");
        String number = percent ? trimmed.substring(0, trimmed.length() - 1).trim() : trimmed;
        try {
            double parsed = Double.parseDouble(number);
            if (Double.isNaN(parsed) || parsed < 0.0D) {
                return defaultValue;
            }
            return trimmed;
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /** 校验 Ki 扣除量，只允许非负数值或百分比 */
    private static String validateKiDrainAmount(String value, String defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        String trimmed = value.trim();
        if (!KI_DRAIN_AMOUNT_PATTERN.matcher(trimmed).matches()) {
            return defaultValue;
        }
        return trimmed;
    }
    // 初始化配置
    private static void initConfig(Configuration cfg) {
        cfg.addCustomCategoryComment(
            "ninjinentities-unofficial",
            "# Ninjin Entities configuration\n"
        );

        // 加载 EntityMara 配置项
        Property kiDrainProp = cfg.get(
            "ninjinentities-unofficial",
            "Ki Drain settings (Interval, Range, Amount) value from 0 to 1000 (defaults: 20, 10, 1%).",
            new String[]{"20", "10", "1%"},
            "Eldmoro-kidrain.\n" +
                "kiDrainAmount can be a fixed value (e.g., 1) or a percentage (e.g., 1%)."
        );
        kiDrainProp.setValidationPattern(NUMBER_OR_PERCENT_PATTERN); // 允许百分比或数值

        // 解析 EntityMara 配置项（越界/非法值自动回退到默认值）
        String[] kiDrainValues = kiDrainProp.getStringList();
        kiDrainInterval = parseInt(getValue(kiDrainValues, 0, "20"), 20, 1, 72000);
        kiDrainRange = parseDouble(getValue(kiDrainValues, 1, "10"), 10.0, 0.0, 64.0);
        kiDrainAmount = validateKiDrainAmount(getValue(kiDrainValues, 2, "1%"), "1%");

        // 加载 EntityMara_Young 配置项
        Property kiDrainPropYoung = cfg.get(
            "ninjinentities-unofficial",
            "Ki Drain settings (Interval, Range, Amount) value from 0 to 1000 (defaults: 18, 12, 1.5%).",
            new String[]{"18", "12", "1.5%"},
            "moro-kidrain.\n" +
                "kiDrainAmount can be a fixed value (e.g., 1) or a percentage (e.g., 1%)."
        );
        kiDrainPropYoung.setValidationPattern(NUMBER_OR_PERCENT_PATTERN); // 允许百分比或数值

        // 解析 EntityMara_Young 配置项
        String[] kiDrainValuesYoung = kiDrainPropYoung.getStringList();
        kiDrainIntervalYoung = parseInt(getValue(kiDrainValuesYoung, 0, "18"), 18, 1, 72000);
        kiDrainRangeYoung = parseDouble(getValue(kiDrainValuesYoung, 1, "12"), 12.0, 0.0, 64.0);
        kiDrainAmountYoung = validateKiDrainAmount(getValue(kiDrainValuesYoung, 2, "1.5%"), "1.5%");

        // 加载 EntityMara_Fusion 配置项
        Property kiDrainPropFusion = cfg.get(
            "ninjinentities-unofficial",
            "Ki Drain settings (Interval, Range, Amount) value from 0 to 1000 (defaults: 15, 16, 2.0%).",
            new String[]{"15", "16", "2.0%"},
            "moroFusion-kidrain.\n" +
                "kiDrainAmount can be a fixed value (e.g., 1) or a percentage (e.g., 1%)."
        );
        kiDrainPropFusion.setValidationPattern(NUMBER_OR_PERCENT_PATTERN); // 允许百分比或数值

        // 解析 EntityMara_Fusion 配置项
        String[] kiDrainValuesFusion = kiDrainPropFusion.getStringList();
        kiDrainIntervalFusion = parseInt(getValue(kiDrainValuesFusion, 0, "15"), 15, 1, 72000);
        kiDrainRangeFusion = parseDouble(getValue(kiDrainValuesFusion, 1, "16"), 16.0, 0.0, 64.0);
        kiDrainAmountFusion = validateKiDrainAmount(getValue(kiDrainValuesFusion, 2, "2.0%"), "2.0%");

        // 加载 Eldmoro Ki 转换比例配置项
        Property kiRatioProp = cfg.get(
            "ninjinentities-unofficial",
            "Ki Conversion settings (Regeneration, MaxHealth, Attack) value from 0 to 1000 (defaults: 1%, 1, 1).",
            new String[]{"1%", "1", "1"},
            "Eldmoro-Ki Conversion settings.\n" +
                "Regeneration must be a percentage (e.g., 10%). MaxHealth and Attack can be a fixed value (e.g., 0.1) or a percentage (e.g., 10%)."
        );
        kiRatioProp.setValidationPattern(NUMBER_OR_PERCENT_PATTERN); // 允许百分比或数值

        // 解析 Eldmoro Ki 转换比例配置项
        String[] kiRatioValues = kiRatioProp.getStringList();

        // 解析 kiToHealthRatio（仅支持百分比，最大 100%）
        kiToHealthRatio = parsePercentage(getValue(kiRatioValues, 0, "1%"), 0.1, 0.0, 100.0); // 默认值为 0.1%

        // 解析 kiToMaxHealthRatio 和 kiToAttackRatio（支持百分比或数值）
        kiToMaxHealthRatio = validateRatio(getValue(kiRatioValues, 1, "1"), "1");
        kiToAttackRatio = validateRatio(getValue(kiRatioValues, 2, "1"), "1");

        // 加载 moroYoung Ki 转换比例配置项
        Property kiRatioPropYoung = cfg.get(
            "ninjinentities-unofficial",
            "Ki Conversion settings (Regeneration, MaxHealth, Attack) value from 0 to 1000 (defaults: 1%, 1.1, 1.1).",
            new String[]{"1%", "1.1", "1.1"},
            "Youngmoro-Ki Conversion settings.\n" +
                "Regeneration must be a percentage (e.g., 10%). MaxHealth and Attack can be a fixed value (e.g., 0.1) or a percentage (e.g., 10%)."
        );
        kiRatioPropYoung.setValidationPattern(NUMBER_OR_PERCENT_PATTERN); // 允许百分比或数值

        // 解析 moroYoung Ki 转换比例配置项（原实现误读了 Eldmoro 的属性）
        String[] kiRatioValuesYoung = kiRatioPropYoung.getStringList();

        // 解析 kiToHealthRatioYoung（仅支持百分比，最大 100%）
        kiToHealthRatioYoung = parsePercentage(getValue(kiRatioValuesYoung, 0, "1%"), 0.1, 0.0, 100.0); // 默认值为 0.1%

        // 解析 kiToMaxHealthRatioYoung 和 kiToAttackRatioYoung（支持百分比或数值）
        kiToMaxHealthRatioYoung = validateRatio(getValue(kiRatioValuesYoung, 1, "1.1"), "1.1");
        kiToAttackRatioYoung = validateRatio(getValue(kiRatioValuesYoung, 2, "1.1"), "1.1");

        // 加载 moroFusion Ki 转换比例配置项
        Property kiRatioPropFusion = cfg.get(
            "ninjinentities-unofficial",
            "Ki Conversion settings (Regeneration, MaxHealth, Attack) value from 0 to 1000 (defaults: 1%, 1.15, 1.15).",
            new String[]{"1%", "1.15", "1.15"},
            "moroFusion-Ki Conversion settings.\n" +
                "Regeneration must be a percentage (e.g., 10%). MaxHealth and Attack can be a fixed value (e.g., 0.1) or a percentage (e.g., 10%)."
        );
        kiRatioPropFusion.setValidationPattern(NUMBER_OR_PERCENT_PATTERN); // 允许百分比或数值
        // 解析 moroFusion Ki 转换比例配置项（原实现误读了 Eldmoro 的属性）
        String[] kiRatioValuesFusion = kiRatioPropFusion.getStringList();

        // 解析 kiToHealthRatioFusion（仅支持百分比，最大 100%）
        kiToHealthRatioFusion = parsePercentage(getValue(kiRatioValuesFusion, 0, "1%"), 0.1, 0.0, 100.0); // 默认值为 0.1%

        // 解析 kiToMaxHealthRatioFusion 和 kiToAttackRatioFusion（支持百分比或数值）
        kiToMaxHealthRatioFusion = validateRatio(getValue(kiRatioValuesFusion, 1, "1.15"), "1.15");
        kiToAttackRatioFusion = validateRatio(getValue(kiRatioValuesFusion, 2, "1.15"), "1.15");

        // 加载 Ki 转换上限配置项
        maxHealthEnhancementLimit = cfg.getFloat(
            "maxHealthEnhancementLimit",
            "ninjinentities-unofficial",
            50.0f,
            0.0f,
            1000.0f,
            "Maximum percentage by which max health can be enhanced (default: 50%)."
        );

        attackEnhancementLimit = cfg.getFloat(
            "attackEnhancementLimit",
            "ninjinentities-unofficial",
            50.0f,
            0.0f,
            1000.0f,
            "Maximum percentage by which attack damage can be enhanced (default: 50%)."
        );
        // GokuUI配置
        Property gokuUICombatProp = cfg.get(
            "ninjinentities-unofficial",
            "gokuUI Combat (DodgeRate CounterChance QuadCounter DecaCounter)",
            new String[]{"50%", "30%"},
            "GokuUI combat settings in percentage (dodge, counter)"
        );
        String[] gokuUIValues = gokuUICombatProp.getStringList();

        gokuUIDodgeRate = parsePercentage(getValue(gokuUIValues, 0, "38%"), 50.0, 0.0, 100.0);
        gokuUICounterChance = parsePercentage(getValue(gokuUIValues, 1, "10%"), 30.0, 0.0, 100.0);

        // GokuUIM配置
        Property gokuUIMCombatProp = cfg.get(
            "ninjinentities-unofficial",
            "gokuUIM Combat (DodgeRate CounterChance QuadCounter DecaCounter)",
            new String[]{"50%", "30%"},
            "GokuUIM combat settings in percentage (dodge, counter)"
        );
        String[] gokuUIMValues = gokuUIMCombatProp.getStringList();

        gokuUIMDodgeRate = parsePercentage(getValue(gokuUIMValues, 0, "50%"), 50.0, 0.0, 100.0);
        gokuUIMCounterChance = parsePercentage(getValue(gokuUIMValues, 1, "30%"), 30.0, 0.0, 100.0);

        // GogetaUI配置
        Property GogetaUICombatProp = cfg.get(
            "ninjinentities-unofficial",
            "GogetaUI Combat (DodgeRate CounterChance QuadCounter DecaCounter)",
            new String[]{"50%", "30%"},
            "GogetaUI combat settings in percentage (dodge, counter)"
        );
        String[] GogetaUIValues = GogetaUICombatProp.getStringList();

        GogetaUIDodgeRate = parsePercentage(getValue(GogetaUIValues, 0, "50%"), 50.0, 0.0, 100.0);
        GogetaUICounterChance = parsePercentage(getValue(GogetaUIValues, 1, "30%"), 30.0, 0.0, 100.0);

        // VegetoUI配置
        Property VegetoUICombatProp = cfg.get(
            "ninjinentities-unofficial",
            "VegetoUI Combat (DodgeRate CounterChance QuadCounter DecaCounter)",
            new String[]{"50%", "30%"},
            "VegetoUI combat settings in percentage (dodge, counter)"
        );
        String[] VegetoUIValues = VegetoUICombatProp.getStringList();

        VegetoUIDodgeRate = parsePercentage(getValue(VegetoUIValues, 0, "50%"), 50.0, 0.0, 100.0);
        VegetoUICounterChance = parsePercentage(getValue(VegetoUIValues, 1, "30%"), 30.0, 0.0, 100.0);

        // Whis配置
        Property WhisCombatProp = cfg.get(
            "ninjinentities-unofficial",
            "Whis Combat (DodgeRate CounterChance QuadCounter DecaCounter)",
            new String[]{"70%", "50%"},
            "Whis combat settings in percentage (dodge, counter)"
        );
        String[] WhisValues = WhisCombatProp.getStringList();

        WhisDodgeRate = parsePercentage(getValue(WhisValues, 0, "70%"), 70.0, 0.0, 100.0);
        WhisCounterChance = parsePercentage(getValue(WhisValues, 1, "50%"), 50.0, 0.0, 100.0);

        //super17配置
        Property attackEnhanceProp = cfg.get(
            "ninjinentities-unofficial",
            "Super Android 17 ki attack absorption settings (EnergyFactor, BoostPercentPerHit, MaxPercent)",
            new String[]{"0.1", "5%", "300%"},
            "Attack enhancement settings.\n" +
                "EnergyFactor = how much attack increases per energy damage (e.g., 0.1).\n" +
                "BoostPercentPerHit = max boost per hit, relative to initial attack (e.g., 5%).\n" +
                "MaxPercent = maximum attack relative to initial (e.g., 300%)."
        );
        attackEnhanceProp.setValidationPattern(NUMBER_OR_PERCENT_PATTERN); // 允许百分比或数值
        String[] attackEnhanceValues = attackEnhanceProp.getStringList();

        // 解析（负数/NaN/过大值都会被限制在合理区间）
        attackBoostEnergyFactor = parseDouble(getValue(attackEnhanceValues, 0, "0.1"), 0.1, 0.0, 1000.0);

        // 每次提升百分比
        attackBoostPercentPerHit = parsePercentage(
            getValue(attackEnhanceValues, 1, "5%"),
            5.0, 0.0, 100.0
        ) / 100.0; // 转成 0.05

        // 最大百分比
        attackMaxPercent = parsePercentage(
            getValue(attackEnhanceValues, 2, "300%"),
            300.0, 0.0, 1000.0
        ) / 100.0; // 转成 3.0

        //飞行配置
        Property flightAIProp = cfg.get(
            "ninjinentities-unofficial",
            "Flight AI settings (use New Flight AI)",
            true,
            "Switch between new flight AI and old flight AI.\n" +
                "true = use new smooth 3D flight AI\n" +
                "false = use old height-based flight AI"
        );
        useNewFlightAI = flightAIProp.getBoolean(true);

        // 战斗 AI 配置
        Property combatAIProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat AI settings (use New Combat AI)",
            true,
            "Switch between new combat AI and old chase AI.\n" +
                "true = NPCs keep their distance, orbit/strafe around the target while firing ki volleys,\n" +
                "dash in for melee and disengage afterwards; obstacles are avoided in flight.\n" +
                "false = old behavior (chase the target in a straight line)"
        );
        useNewCombatAI = combatAIProp.getBoolean(true);

        // 战斗距离配置
        Property combatRangeProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat AI ranges (OrbitMin, OrbitMax, Melee) value in blocks (defaults: 8, 18, 4.5).",
            new String[]{"8", "18", "4.5"},
            "OrbitMin/OrbitMax = the distance band the NPC tries to keep while orbiting and firing ki.\n" +
                "Melee = distance below which the NPC switches to melee."
        );
        String[] combatRangeValues = combatRangeProp.getStringList();
        combatOrbitMinRange = parseDouble(getValue(combatRangeValues, 0, "8"), 8.0, 3.0, 32.0);
        combatOrbitMaxRange = parseDouble(getValue(combatRangeValues, 1, "18"), 18.0, 6.0, 64.0);
        combatMeleeRange = parseDouble(getValue(combatRangeValues, 2, "4.5"), 4.5, 2.0, 10.0);
        if (combatOrbitMaxRange <= combatOrbitMinRange) {
            combatOrbitMaxRange = combatOrbitMinRange + 4.0;
        }
        if (combatMeleeRange >= combatOrbitMinRange) {
            combatMeleeRange = combatOrbitMinRange - 1.0;
        }

        // ==================== 连发小气功（攻击类型 6）====================

        Property barrageProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: barrage shots (min,max)",
            new String[]{"4", "7"},
            "连发小气功（攻击类型 6）首发之后再补打的发数范围。\n"
                + "例：4,7 = 一轮连发共 5~8 发；每发间隔见 Combat: barrage interval ticks。"
        );
        String[] barrageValues = barrageProp.getStringList();
        combatBarrageMin = (int) parseDouble(getValue(barrageValues, 0, "4"), 4.0, 1.0, 24.0);
        combatBarrageMax = (int) parseDouble(getValue(barrageValues, 1, "7"), 7.0, 1.0, 32.0);
        if (combatBarrageMax < combatBarrageMin) {
            combatBarrageMax = combatBarrageMin;
        }

        Property barrageIntervalProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: barrage interval ticks",
            6,
            "连发每发间隔（tick，20 tick = 1 秒）。6 = 0.3 秒一发。"
        );
        combatBarrageIntervalTicks = Math.max(2, Math.min(40, barrageIntervalProp.getInt(6)));

        // F：让连发真的有存在感
        Property smallKiDmgProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: small ki damage divisor",
            "3.0",
            "连发小气功单发伤害的除数（越小越疼）：伤害 = 攻击力 × 1.2 ÷ 该值。\n"
                + "原本写死 5.0 —— 一整轮齐射才等于一发大波，玩家可以直接无视气功走过来。\n"
                + "3.0 ≈ 一轮 6 发齐射 ≈ 2.4 倍攻击力（有压迫感）；想温和就调回 5.0。"
        );
        combatSmallKiDamageDivisor = parseDouble(smallKiDmgProp.getString(), 3.0, 0.5, 20.0);

        // A：蓄力预告
        Property telegraphProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: charge-up telegraph ticks",
            14,
            "每轮齐射前的蓄力预告时长（tick）。蓄力期间 NPC 会站定悬停 + 聚气粒子 + 聚气音效，\n"
                + "给玩家反应窗口（侧闪 / 对撞 / 瞬移接近）。0 = 关闭预告，回到直接开火。"
        );
        combatChargeTicks = Math.max(0, Math.min(60, telegraphProp.getInt(14)));

        // B：血量阶段化
        Property phasesProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: health phases",
            true,
            "血量阶段化：70% / 40% / 15% 三档。越残血齐射越密、蓄力越短、环绕越贴近（Boss 战的段落感）。"
        );
        combatPhasesEnabled = phasesProp.getBoolean(true);

        // D：战斗性格
        Property profileProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: forced profile (AUTO/SNIPER/HARASSER/BRAWLER/TANK)",
            "AUTO",
            "战斗性格。AUTO = 按 NPC 的攻击谱系自动判定：\n"
                + "  含大波(5)      → SNIPER   狙击型（15~26 格，慢而重，爱撤离）\n"
                + "  含连发(6)      → HARASSER 骚扰型（7~15 格，连发最凶）\n"
                + "  含范围波(3/4)  → TANK     坦克型（9~18 格，站桩压制、几乎不撤）\n"
                + "  只有直弹(1/2)  → BRAWLER  近战型（3.5~9 格，频繁突进贴脸）\n"
                + "填 SNIPER/HARASSER/BRAWLER/TANK 可强制所有 NPC 用同一种性格（调试用）。"
        );
        combatForcedProfile = profileProp.getString().trim().toUpperCase();
        if (!combatForcedProfile.equals("SNIPER") && !combatForcedProfile.equals("HARASSER")
            && !combatForcedProfile.equals("BRAWLER") && !combatForcedProfile.equals("TANK")) {
            combatForcedProfile = "AUTO";
        }

        // ==================== 心态系统 ====================

        Property mentalityProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: mentality system",
            true,
            "心态系统：NPC 用任务系统给自身的攻击力/血量，对比玩家的属性 + 当前血量与气，决定战斗心态。\n"
                + "  CONTEMPT  小瞧（属性压制玩家）：放水、慢慢打；玩家残血时进入「戏耍」\n"
                + "  CONFIDENT 自信 / SERIOUS 认真 / DESPERATE 苦战 / FEARFUL 恐惧（实力被碾压，边打边退）"
        );
        combatMentalityEnabled = mentalityProp.getBoolean(true);

        Property mentalityRecheckProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: mentality recheck ticks",
            40,
            "每隔多少 tick 重新评估一次双方实力与心态（40 = 2 秒）。"
        );
        combatMentalityRecheckTicks = Math.max(10, Math.min(200, mentalityRecheckProp.getInt(40)));

        // ===== 自大 → 烦躁 → 认真 =====

        Property arrogantTriggerProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: arrogant trigger player HP %",
            "40",
            "「自大」触发血量：NPC 实力占绝对优势（心态=小瞧）且玩家血量低于该百分比时，进入自大状态 ——\n"
                + "不主动靠近玩家、开始嘲讽、只用低频率气功骚扰。"
        );
        combatArrogantTriggerHp = parseDouble(arrogantTriggerProp.getString(), 40.0, 5.0, 95.0);

        Property arrogantRecoverProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: arrogant recover player HP %",
            "60",
            "玩家血量回到该百分比以上 → NPC 嘲讽几句后「开始认真」，并进入冷却（期间不再自大）。"
        );
        combatArrogantRecoverHp = parseDouble(arrogantRecoverProp.getString(), 60.0, 10.0, 100.0);
        if (combatArrogantRecoverHp <= combatArrogantTriggerHp + 5.0) {
            combatArrogantRecoverHp = combatArrogantTriggerHp + 5.0;
        }

        Property arrogantKeepProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: arrogant keep distance",
            "12",
            "自大时保持的距离（格）：玩家靠近到这个距离以内，NPC 就后退 —— 自大期间绝不主动贴脸。"
        );
        combatArrogantKeepDistance = parseDouble(arrogantKeepProp.getString(), 12.0, 4.0, 40.0);

        Property potShotProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: arrogant pot-shot interval seconds",
            5,
            "自大时低频率骚扰的间隔（秒）：每这么多秒才随手打一发半伤气功（不连发、不蓄力）。"
        );
        combatArrogantPotShotSeconds = Math.max(1, Math.min(60, potShotProp.getInt(5)));

        Property patienceProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: arrogant patience seconds",
            25,
            "玩家在 NPC 自大状态下撑过这么多秒 → NPC 烦躁，开始主动攻击玩家（边打边骂）。"
        );
        combatArrogantPatienceSeconds = Math.max(5, Math.min(300, patienceProp.getInt(25)));

        Property arroganceCooldownProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: arrogance cooldown seconds",
            60,
            "转成「认真」之后的冷却（秒）：这段时间内即使实力仍然碾压、玩家又残血，也不再进入自大。"
        );
        combatArroganceCooldownSeconds = Math.max(5, Math.min(600, arroganceCooldownProp.getInt(60)));

        Property evenAtkProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: even attack ratio",
            "2.0",
            "势均力敌基准（攻击）：NPC 攻击力不超过玩家的这个倍数，就算打平。\n"
                + "例：2.0 = NPC 攻击是玩家的 2 倍以内都算势均力敌；超过越多越容易小瞧玩家。"
        );
        combatEvenAttackRatio = parseDouble(evenAtkProp.getString(), 2.0, 1.0, 20.0);

        Property evenHpProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: even health ratio",
            "3.0",
            "势均力敌基准（血量）：NPC 血量不超过玩家的这个倍数，就算打平。\n"
                + "例：3.0 = NPC 血量是玩家的 3 倍以内都算势均力敌。"
        );
        combatEvenHealthRatio = parseDouble(evenHpProp.getString(), 3.0, 1.0, 30.0);

        Property npcBiasProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: npc power bias",
            "1.0",
            "整体偏置（调参用）：>1 = NPC 更容易觉得玩家弱（更容易小瞧玩家），<1 相反。\n"
                + "实力比 = sqrt( (NPC攻/玩家攻 ÷ even attack ratio) × (NPC血/玩家血 ÷ even health ratio) ) × 该偏置\n"
                + "（即：攻击 ≤ 玩家 2 倍、血量 ≤ 玩家 3 倍时实力比 ≈ 1.0 = 势均力敌）；\n"
                + "日志里会打印 [ninjin-mentality] 的 atkRatio / hpRatio / ratio 原始数值，可按实际手感调。"
        );
        combatNpcPowerBias = parseDouble(npcBiasProp.getString(), 1.0, 0.05, 50.0);

        Property forcedMentalityProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: forced mentality (AUTO/CONTEMPT/CONFIDENT/SERIOUS/DESPERATE/FEARFUL)",
            "AUTO",
            "强制所有 NPC 用同一种心态（调试用）。AUTO = 按实力对比自动判定。"
        );
        combatForcedMentality = forcedMentalityProp.getString().trim().toUpperCase();
        if (!combatForcedMentality.equals("CONTEMPT") && !combatForcedMentality.equals("CONFIDENT")
            && !combatForcedMentality.equals("SERIOUS") && !combatForcedMentality.equals("DESPERATE")
            && !combatForcedMentality.equals("FEARFUL")) {
            combatForcedMentality = "AUTO";
        }

        Property tauntProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: taunt messages",
            true,
            "自大/烦躁时是否在聊天栏发嘲讽台词（自大状态的核心表现之一；嫌吵可以关掉）。"
        );
        combatTauntMessages = tauntProp.getBoolean(true);

        Property tauntIntervalProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: taunt interval seconds",
            15,
            "嘲讽台词的最短间隔（秒），至少 15 秒（写小了也会被强制到 15），避免刷屏。"
        );
        combatTauntIntervalSeconds = Math.max(15, Math.min(120, tauntIntervalProp.getInt(15)));

        // 正派不说话：用名单判定（不用 alignment —— 那个字段没认真填过）
        Property tauntFilterModeProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: taunt filter mode (BLACKLIST/WHITELIST/NONE)",
            "BLACKLIST",
            "嘲讽名单模式：\n"
                + "  BLACKLIST（默认）= 名单里的 NPC 不说嘲讽（把正派列进去）\n"
                + "  WHITELIST = 只有名单里的 NPC 才说嘲讽（把反派列进去）\n"
                + "  NONE = 所有 NPC 都说"
        );
        combatTauntFilterMode = tauntFilterModeProp.getString().trim().toUpperCase();
        if (!combatTauntFilterMode.equals("WHITELIST") && !combatTauntFilterMode.equals("NONE")) {
            combatTauntFilterMode = "BLACKLIST";
        }

        Property tauntListProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: taunt entity list",
            "goku,vegeta,vegeto,gogeta,trunks,gotenks,goten,piccolo,roshi,krillin,gohan",
            "正派名单（BLACKLIST 模式下这些人不说嘲讽台词）。默认 = 用户 2026-10-13 给的 11 位：\n"
                + "  悟空=goku  贝吉塔=vegeta  贝吉特=vegeto（本模组用这个拼法，不是 vegito）\n"
                + "  悟吉塔=gogeta  特兰克斯=trunks  悟天克斯=gotenks  悟天=goten\n"
                + "  比克=piccolo  龟仙人=roshi  克林=krillin  悟饭=gohan\n"
                + "写法：类名或实体 ID 的模糊片段，逗号分隔、不分大小写；写 goku 就命中所有悟空形态（含 GT/DAIMA/XENO）。\n"
                + "⚠ 会连带命中同名前缀的反派（Goku Black、比克大魔王），这类要在下面的「强制允许」里救回来。"
        );
        combatTauntEntityList = tauntListProp.getString().trim();

        Property tauntAllowProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: taunt always allowed entities",
            "gokuBlack,black,piccoloDaimao",
            "强制允许嘲讽名单（优先于上面的名单）：用于名字撞车的反派。\n"
                + "  gokuBlack     = 悟空 Black（会被正派名单的 goku 命中，救回来）\n"
                + "  black         = Black 系（黑弗利萨 EntityBlackFrieza 等）\n"
                + "  piccoloDaimao = 比克大魔王（会被正派名单的 piccolo 命中，救回来）"
        );
        combatTauntAlwaysAllowed = tauntAllowProp.getString().trim();

        // ===== 气功开路：头顶被方块挡住、玩家在上方时，主动用气功把挡路的方块打掉 =====
        Property breakBlocksProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: break blocking blocks",
            true,
            "头顶被方块挡住而玩家在上方时，NPC 会朝挡路的方块打一发放水气功，几 tick 后把那一层（3x3）打掉，\n"
                + "不再只能靠瞬移绕上去。（基岩等不可破坏方块会跳过）"
        );
        combatBreakBlocks = breakBlocksProp.getBoolean(true);

        Property breakDropsProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: break blocking blocks drop items",
            false,
            "NPC 打掉的方块是否掉落物品（默认 false = 直接消失，避免刷一地掉落物卡服）。"
        );
        combatBreakBlockDrops = breakDropsProp.getBoolean(false);

        Property breakMineProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: npc mines blocking blocks when ki cannot break",
            false,
            "当 DBC 配置为「气功不能破坏方块」（JRMCore 的 Explosion Griefing Off = true）时：\n"
                + "  false（默认）= 换方法：横向找缺口绕上去，实在不行交给瞬移\n"
                + "  true = NPC 自己把挡路的那一层（3x3）拆掉，并打出气功动作假装是气功打碎的"
        );
        combatBreakBlockMine = breakMineProp.getBoolean(false);

        Property debugLogProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: debug log",
            false,
            "打印 [ninjin-mentality] 调参日志（默认关闭，避免每个 NPC 刷屏）。\n"
                + "需要反复调 Combat: npc power bias 时临时开成 true。"
        );
        combatDebugLog = debugLogProp.getBoolean(false);

        // Difficulty presets are opt-in. CUSTOM (default) keeps every value above untouched.
        Property presetProp = cfg.get(
            "ninjinentities-unofficial",
            "Combat: difficulty preset (CUSTOM/EASY/NORMAL/HARD)",
            "CUSTOM",
            "可选的战斗难度预设（默认 CUSTOM = 使用上面的逐项配置，不改动已有配置）。\n"
                + "EASY   : 更长的蓄力预告(24t)、更少的连发(2~4)、更小的小气功伤害（除数 4.5）\n"
                + "NORMAL : 14t 蓄力、4~7 连发、除数 3.0（与默认值一致）\n"
                + "HARD   : 8t 蓄力、5~9 连发、更疼的小气功（除数 2.2）\n"
                + "注意：非 CUSTOM 预设会覆盖上面的蓄力/连发/伤害逐项值。"
        );
        combatPreset = presetProp.getString().trim().toUpperCase();
        if (!combatPreset.equals("EASY") && !combatPreset.equals("NORMAL") && !combatPreset.equals("HARD")) {
            combatPreset = "CUSTOM";
        }
        if ("EASY".equals(combatPreset)) {
            combatChargeTicks = 24;
            combatBarrageMin = 2;
            combatBarrageMax = 4;
            combatSmallKiDamageDivisor = 4.5D;
        } else if ("NORMAL".equals(combatPreset)) {
            combatChargeTicks = 14;
            combatBarrageMin = 4;
            combatBarrageMax = 7;
            combatSmallKiDamageDivisor = 3.0D;
        } else if ("HARD".equals(combatPreset)) {
            combatChargeTicks = 8;
            combatBarrageMin = 5;
            combatBarrageMax = 9;
            combatSmallKiDamageDivisor = 2.2D;
        }
    }
}
