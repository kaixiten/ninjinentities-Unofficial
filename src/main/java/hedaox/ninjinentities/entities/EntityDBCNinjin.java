package hedaox.ninjinentities.entities;

import JinRyuu.DragonBC.common.DBCConfig;
import JinRyuu.DragonBC.common.Npcs.EntityDBCNeut;
import JinRyuu.JRMCore.JRMCoreH;
import JinRyuu.JRMCore.client.config.jrmc.JGConfigClientSettings;
import JinRyuu.JRMCore.entity.EntityCusPar;
import JinRyuu.JRMCore.entity.EntityEnergyAtt;
import hedaox.ninjinentities.Main;
import hedaox.ninjinentities.config.ModConfig;
import hedaox.ninjinentities.lib.ModVars;
import hedaox.ninjinentities.network.MessageSendEntityToSpark;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EntityDBCNinjin extends EntityDBCNeut {

    private EntityPlayer spwner = null;
    private int noSpwnr = DBCConfig.mdat;
    // angerLevel 继承自 EntityDBC (public)，不可在此遮蔽，否则父类 EntityDBCNeut.becomeAngryAt() 
    // 设置的是父类字段而 updateEntityActionState() 读取的是子类遮蔽字段，导致攻击块永不执行
    protected int aggroCooldown = 0;
    public int prevAttackCounter = 0;
    public int attackCounter = 0;
    private byte data1 = 1;
    private byte data2 = 0;
    private byte data3 = 0;
    private byte data4 = 0;
    // Attack Type : 1/KiAttack 2/disk 3/wave 4/whirled wave 5/Big Ki Attack 6/SmallKiAttack
    // 数组即该 NPC 的攻击谱系，每轮齐射结束后会从中切换下一个（见 pickNextAttack）
    private byte[] attacksType = {1};
    // Attack Color : 1/white 2/blue 3/purple 4/red 5/black 6/green 7/yellow 8/orange
    private byte[] attacksColor = {0};
    // 当前使用攻击谱系中的第几种攻击
    private int attackIndex = 0;
    public int alignment = 83;
    public boolean isTrainer = false;
    public boolean hasAnAura = false;
    public float auraRed = 100.0F;
    public float auraGreen = 125.0F;
    public float auraBlue = 255.0F;
    public float auraRed2 = 100.0F;
    public float auraGreen2 = 125.0F;
    public float auraBlue2 = 255.0F;
    public MindState mindState = MindState.NEUTRAL;
    public boolean canTeleport = false;
    private int wait = 0;
    private int m = 1;
    private int rang = 0;
    public boolean auraLightning = false;
    private int lightningCount = 0;
    private int randomSeed = 0; // 改为 int，避免全局随机同步
    public boolean hasAGodAura = false;
    private boolean updtd = false;
    private final double moveSpeed = DBCConfig.EnemyDefaultMoveSpeed;
    private int outOfRangeHits = 0; // 记录近战范围外被攻击次数
    private static final double MELEE_RANGE = 3.5; // 近战范围
    private static final int TELEPORT_TRIGGER_HITS = 5; // 触发瞬移的攻击次数
    private int nextTeleportTick = 100;
    private int teleportCooldown = 160;
    private Map<EntityLivingBase, Integer> hateMap = new HashMap<>();

    // 地面行走追踪相关变量
    private boolean isFlying = false;
    private int flightEscapeTicks = 0; // 持续脱困计数器

    // 战斗状态机（服务端决策，经数据观察器同步给客户端）
    private CombatStance stance = CombatStance.APPROACH;
    private int stanceTicks = 0; // 当前状态持续的 tick 数
    private int orbitDir = 1; // 环绕方向（1 / -1）
    private int orbitFlipTimer = 0; // 环绕换向计时
    private int disengageTicks = 0; // 撤离冲刺剩余 tick

    // 飞行卡住自救
    private double stuckCheckX = 0.0D;
    private double stuckCheckY = 0.0D;
    private double stuckCheckZ = 0.0D;
    private int stuckCheckTimer = 0;
    private int stuckFlightTicks = 0;

    // ==================== 连发小气功（攻击类型 6）专用状态 ====================
    // 原实现把连发交给 DBC 父类的 kiBarrageType0，而父类字段 data1 被本类遮蔽（父类另有 setData1），
    // 父类永远不知道当前打的是 type 6，因此 kiBarrageType0 恒为 false，连发永远打不出来。
    // 现在由本类自管：首发后按固定间隔把剩余发数打完，与父类状态无关。
    /** 本轮连发剩余发数（0 = 不在连发中） */
    private int barrageShotsLeft = 0;
    /** 距下一发的 tick 数 */
    private int barrageCooldown = 0;
    /** 左右手交替标记（弹丸起点横向偏移方向） */
    private int barrageSide = 1;
    /** 连发每发间隔（tick），6 tick = 0.3 秒 */
    private static final int BARRAGE_SHOT_INTERVAL = 6;
    /** 一轮连发在首发之后再补打的发数范围 */
    private static final int BARRAGE_MIN_SHOTS = 4;
    private static final int BARRAGE_MAX_SHOTS = 7;
    /** 一轮连发打完后到下一轮齐射的冷却（tick） */
    private static final int BARRAGE_VOLLEY_COOLDOWN = 25;

    // ==================== 战斗节奏 / 性格 / 血量阶段 ====================
    /** 本轮齐射的蓄力剩余 tick（>0 = 蓄力中，客户端据此画聚气粒子） */
    private int chargeTicks = 0;
    /** 战斗性格缓存（首次按攻击谱系判定） */
    private CombatProfile cachedProfile = null;
    /** 血量阶段 0~3（0 = 70% 以上，3 = 濒死） */
    private int combatPhase = 0;

    // ==================== 心态系统 ====================
    /** 当前心态（服务端评估；影响齐射节奏与是否放水） */
    private Mentality mentality = Mentality.SERIOUS;
    /** 心态重估倒计时 */
    private int mentalityTimer = 20;
    /** 自大阶段（NONE / 自大 / 烦躁） */
    private ArroganceStage arrogance = ArroganceStage.NONE;
    /** 自大已持续 tick 数（撑太久 → 烦躁） */
    private int arrogantTicks = 0;
    /** 自大时低频率骚扰的冷却 */
    private int potShotCooldown = 40;
    /** 认真状态冷却（期间不再自大） */
    private int arroganceCooldown = 0;
    /** 嘲讽冷却（初值只留 2 秒，免得初见台词被吃掉） */
    private int tauntCooldown = 40;
    /** 上一次的攻击目标 ID（换目标 = 初见，丢一句碾压台词） */
    private int lastTargetId = -1;
    /** 初见台词的延迟计时（看到玩家 1 秒后才开口） */
    private int encounterTicks = 0;
    /** 玩家正在逃跑的剩余 tick（检测到远离时置 40） */
    private int fleeTicks = 0;
    /** 逃跑距离档位：0 = 6~16 格，1 = 16~32 格，2 = 32 格以上 */
    private int fleeTier = 0;
    /** 嘲讽过滤结果缓存（名单是静态配置，算一次就够） */
    private Boolean tauntAllowedCache = null;
    /** 上一次说的台词编号与池子（避免连着说同一句） */
    private int lastTauntLine = -1;
    private TauntKind lastTauntKind = null;

    // ==================== 瞬移音效检测 / 气功开路 ====================
    /** 上一 tick 的位置（位置突变 = 瞬移，任何路径的瞬移都能被检测到） */
    private double lastSeenX, lastSeenY, lastSeenZ;
    private boolean lastSeenInit = false;
    /** 气功开路的冷却（tick） */
    private int breakCooldown = 0;
    /** 气功打出后延迟破坏方块（仅在"NPC 自己拆"模式下使用） */
    private int pendingBreakTicks = 0;
    private int pendingBreakX, pendingBreakY, pendingBreakZ;
    /** 绕行（气功打不碎方块时的替代方案） */
    private int detourTicks = 0;
    private int detourScanCooldown = 0;
    private double detourX, detourY, detourZ;
    /** DBC「气功能否破坏方块」缓存（读 JRMCore 配置，只读一次） */
    private static Boolean dbcKiGriefCache = null;
    /** 台词扫描上限：语言文件里 message.ninjin.taunt.*.N 最多扫到第几句 */
    private static final int TAUNT_MAX_SCAN = 24;
    /** 心态日志计数（前几次 + 每次变化才打印，避免刷日志） */
    private static int mentalityLogs = 0;

    // 肢体动画相关
    public float limbSwingAmount;
    public float prevLimbSwingAmount;
    public float limbSwing;

    // 数据观察器同步ID
    private static final int DATAWATCHER_LIMB_SWING_AMOUNT = 20;
    private static final int DATAWATCHER_LIMB_SWING = 21;
    private static final int DATAWATCHER_STANCE = 24;

    public enum MindState {
        NEUTRAL, AGGRESSIVE, PACIFIC
    }

    // 战斗状态：接近 / 环绕游走 / 近战压制 / 撤离 / 蓄力预告
    public enum CombatStance {
        APPROACH, ORBIT, MELEE, DISENGAGE, CHARGING
    }

    // 战斗心态：由双方实力对比决定（属性压制玩家 = 小瞧）
    public enum Mentality {
        CONTEMPT,   // 小瞧：放水、慢慢打，玩家残血时戏耍
        CONFIDENT,  // 自信：优势，正常压制
        SERIOUS,    // 认真：势均力敌
        DESPERATE,  // 苦战：处于劣势，打得更凶
        FEARFUL     // 恐惧：被碾压，边打边退想跑
    }

    // 嘲讽类型：对应语言文件键名前缀 message.ninjin.taunt.<prefix>N
    private enum TauntKind {
        ENCOUNTER("encounter."),   // 初见（属性碾压时丢一句"你是哪来的蝼蚁"）
        ARROGANT("arrogant."),     // 自大期间
        IMPATIENT("impatient."),   // 烦躁期间
        FLEE("flee."),             // 玩家逃跑时（6~16 格）
        FLEE16("flee16."),         // 玩家逃到 16 格以外（"别跑！"）
        FLEE32("flee32."),         // 玩家逃到 32 格以外（"你只会跑吗？"）
        TELEPORT("teleport.");     // 瞬移追上来时（"别想逃！"）

        private final String prefix;

        TauntKind(String prefix) {
            this.prefix = prefix;
        }
    }

    // 自大状态的三阶段
    public enum ArroganceStage {
        NONE,       // 没在自大
        DISMISSIVE, // 自大：不主动靠近 + 嘲讽 + 低频率半伤骚扰
        ANNOYED     // 烦躁：玩家撑太久，开始主动攻击（边打边骂）
    }

    // 战斗性格：环绕距离、齐射节奏、蓄力时长、撤离倾向都按性格走（按攻击谱系自动判定）
    public enum CombatProfile {
        SNIPER,     // 狙击型：远距离大波，慢而重
        HARASSER,   // 骚扰型：中距离连发，最凶
        BRAWLER,    // 近战型：贴脸突进
        TANK        // 坦克型：站桩压制，几乎不撤
    }

    public String getTexture() {
        return null; // 子类重写返回实际纹理路径
    }

    public EntityDBCNinjin(World par1World) {
        super(par1World);
    }

    public EntityDBCNinjin(World par1World, int _alignment, MindState _mindState, boolean _isTrainer, boolean _canTeleport, byte[] _attacksType, byte[] _attacksColors) {
        super(par1World);
        setMediumDifficulty();
        alignment = _alignment;
        this.isTrainer = _isTrainer;
        mindState = _mindState;
        canTeleport = _canTeleport;
        attacksType = _attacksType;
        attacksColor = _attacksColors;
        if (mindState == MindState.AGGRESSIVE) {
            angerLevel = 400;
            // 原版 AI 索敌任务：被攻击时反击 + 主动搜索附近玩家
            this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, false));
            this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 0, true));
        }
        // 初始化攻击类型/颜色（限制范围，避免越界值传入弹幕逻辑）
        if (attacksType != null && attacksType.length > 0) this.data1 = clampByte(attacksType[0], 1, 6, (byte) 1);
        if (attacksColor != null && attacksColor.length > 0) this.data2 = clampByte(attacksColor[0], 0, 8, (byte) 0);
    }

    public EntityDBCNinjin(World par1World, int _alignment, MindState _mindState, boolean _isTrainer, boolean _canTeleport, byte[] _attacksType, byte[] _attacksColors, boolean _hasAnAura) {
        this(par1World, _alignment, _mindState, _isTrainer, _canTeleport, _attacksType, _attacksColors);
        hasAnAura = _hasAnAura;
    }

    public EntityDBCNinjin(World par1World, int _alignment, MindState _mindState, boolean _isTrainer, boolean _canTeleport, byte[] _attacksType, byte[] _attacksColors, float _auraRed, float _auraGreen, float _auraBlue) {
        this(par1World, _alignment, _mindState, _isTrainer, _canTeleport, _attacksType, _attacksColors);
        auraRed = _auraRed;
        auraGreen = _auraGreen;
        auraBlue = _auraBlue;
        hasAnAura = true;
    }

    public EntityDBCNinjin(World par1World, int _alignment, MindState _mindState, boolean _isTrainer, boolean _canTeleport, byte[] _attacksType, byte[] _attacksColors, float _auraRed, float _auraGreen, float _auraBlue, boolean _auraLightning) {
        this(par1World, _alignment, _mindState, _isTrainer, _canTeleport, _attacksType, _attacksColors, _auraRed, _auraGreen, _auraBlue);
        auraLightning = _auraLightning;
    }

    public EntityDBCNinjin(World par1World, int _alignment, MindState _mindState, boolean _isTrainer, boolean _canTeleport, byte[] _attacksType, byte[] _attacksColors, float _auraRed, float _auraGreen, float _auraBlue, boolean _auraLightning, boolean _auraGod) {
        this(par1World, _alignment, _mindState, _isTrainer, _canTeleport, _attacksType, _attacksColors, _auraRed, _auraGreen, _auraBlue, _auraLightning);
        hasAGodAura = _auraGod;
    }

    public EntityDBCNinjin(World par1World, int _alignment, MindState _mindState, boolean _isTrainer, boolean _canTeleport, byte[] _attacksType, byte[] _attacksColors, float _auraRed, float _auraGreen, float _auraBlue, boolean _auraLightning, boolean _auraGod, float _auraRed2, float _auraGreen2, float _auraBlue2) {
        this(par1World, _alignment, _mindState, _isTrainer, _canTeleport, _attacksType, _attacksColors, _auraRed, _auraGreen, _auraBlue, _auraLightning, _auraGod);
        auraRed2 = _auraRed2;
        auraGreen2 = _auraGreen2;
        auraBlue2 = _auraBlue2;
    }

    public EntityDBCNinjin(World par1World, int _alignment, MindState _mindState, boolean _isTrainer, boolean _canTeleport, byte[] _attacksType, byte[] _attacksColors, float _auraRed, float _auraGreen, float _auraBlue, boolean _auraLightning, boolean _auraGod, float _auraRed2, float _auraGreen2, float _auraBlue2, boolean _hasAnAura) {
        this(par1World, _alignment, _mindState, _isTrainer, _canTeleport, _attacksType, _attacksColors, _auraRed, _auraGreen, _auraBlue, _auraLightning, _auraGod, _auraRed2, _auraGreen2, _auraBlue2);
        hasAnAura = _hasAnAura;
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(DATAWATCHER_LIMB_SWING_AMOUNT, 0.0F);
        this.dataWatcher.addObject(DATAWATCHER_LIMB_SWING, 0.0F);
        this.dataWatcher.addObject(DATAWATCHER_STANCE, (byte) 0);
    }

    @Override
    protected void updateEntityActionState() {
        if (mindState == MindState.PACIFIC) {
            angerLevel = 0;
        } else if (mindState == MindState.AGGRESSIVE) {
            becomeAngryAtAllPlayer();
        }
        if (this.angerLevel > 0) {
            this.fallDistance = 0.0F;

            this.prevAttackCounter = this.attackCounter;
            EntityLivingBase attackTarget = this.getAttackTarget();
            if ((attackTarget != null) && (attackTarget.isDead)) {
                this.setAttackTarget(null);
                this.dataWatcher.updateObject(23, 0);
                super.updateEntityActionState();
            }
            if ((attackTarget == null) || (this.aggroCooldown-- <= 0)) {
                EntityPlayer closestPlayer = this.worldObj.getClosestVulnerablePlayerToEntity(this, 100.0D);
                // 检查创造模式 - 但仍然允许作为生成者
                if (closestPlayer != null) {
                    super.updateEntityActionState();
                    if (closestPlayer.capabilities.isCreativeMode) {
                        // 如果是创造模式，但没有攻击目标，仍然设置为生成者
                        if (this.spwner == null) {
                            this.spwner = closestPlayer;
                        }
                    } else {
                        // 非创造模式玩家优先作为攻击目标
                        this.setAttackTarget(closestPlayer);
                        this.dataWatcher.updateObject(23, closestPlayer.getEntityId());
                        this.aggroCooldown = 20;
                    }
                }
            }
            if (attackTarget != null) {
                float r = this.width / 2.0F + 3.5F;
                if ((this.entityToAttack != null) && (this.entityToAttack.isEntityAlive()) && (this.entityToAttack.getDistanceToEntity(this) < r)) {
                    AxisAlignedBB aabb = AxisAlignedBB.getBoundingBox(this.posX - r, this.posY - r, this.posZ - r, this.posX + r, this.posY + r, this.posZ + r);
                    List<EntityPlayer> list = this.worldObj.getEntitiesWithinAABB(EntityPlayer.class, aabb);
                    double distance = getXZDistanceToEntity(attackTarget);
                    if (this.attackTime - ((!DBCConfig.AaiDisabled && distance < 0.5D) ? (DBCConfig.EnemyDefaultAttackTimer - DBCConfig.EnemyDefaultShortRangeAttackTimer) : 0) <= 0) {
                        boolean hitPlayer = false;
                        for (int i = 0; i < list.size(); i++) {
                            EntityPlayer player = list.get(i);
                            // 跳过创造模式玩家
                            if (player.capabilities.isCreativeMode) continue;
                            if (attackEntityAsMob(player)) {
                                hitPlayer = true;
                            }
                        }
                        this.attackTime = DBCConfig.EnemyDefaultAttackTimer;
                        // CN: 只有真正命中才播放挥拳音效，空挥不再响。
                        // EN: Only play the swing sound when at least one player was actually hit.
                        if (hitPlayer) {
                            this.worldObj.playSoundAtEntity(this, "jinryuudragonbc:DBC3.force", 0.5F, this.worldObj.rand.nextFloat() * 0.1F + 0.9F);
                        }
                    }
                }
                // 血量阶段（0 满血 → 3 濒死）：越残血打得越凶
                if (ModConfig.combatPhasesEnabled) {
                    float maxHp = Math.max(1.0F, this.getMaxHealth());
                    float hpFrac = this.getHealth() / maxHp;
                    this.combatPhase = hpFrac <= 0.15F ? 3 : (hpFrac <= 0.40F ? 2 : (hpFrac <= 0.70F ? 1 : 0));
                } else {
                    this.combatPhase = 0;
                }

                if (attackTarget != null && attackTarget.isEntityAlive()
                    && attackTarget.getDistanceSqToEntity(this) < 4096.0D) {
                    double distanceMulti = attackTarget.getDistanceSqToEntity(this) / 50.0D * 0.1D + 1.0D;
                    int fireAttackRate = (int)(distanceMulti * 80);
                    if (fireAttackRate < this.kiAttackTimerMin) {fireAttackRate = this.kiAttackTimerMin;
                    }
                    // 性格 + 残血阶段调节齐射频率
                    fireAttackRate = Math.max(10, (int) Math.round(fireAttackRate
                        * this.profileVolleyMultiplier() * this.phaseVolleyMultiplier()
                        * this.mentalityVolleyMultiplier()));
                    double d5 = attackTarget.posX - this.posX;
                    double d6 = (attackTarget.posY + attackTarget.getEyeHeight()) - (this.posY + this.height / 2.0F);
                    double d7 = attackTarget.posZ - this.posZ;

                    this.renderYawOffset = this.rotationYaw = -((float)Math.atan2(d5, d7)) * 180.0F / (float)Math.PI;

                    double horizontalDist = Math.hypot(d5, d7);

                    this.rotationPitch = (float)(-Math.atan2(d6, horizontalDist) * 180.0D / Math.PI);


                    if (this.canFireKiAttacks && canEntityBeSeen(attackTarget)) {
                        if (this.chargeTicks > 0) {
                            // ===== 蓄力预告中：站定聚气，蓄满就打出去 =====
                            if (--this.chargeTicks <= 0) {
                                this.releaseVolley();
                            }
                        } else if (this.barrageShotsLeft > 0) {
                            // ===== 连发进行中：按固定间隔把剩余发数打完 =====
                            // 不再看蓄力门控：首发已经过了那道门，后面几发就是连续喷出去的
                            if (--this.barrageCooldown <= 0) {
                                this.fireKiShot();
                                this.barrageShotsLeft--;
                                this.barrageCooldown = this.barrageInterval();
                                this.barrageSide = -this.barrageSide;
                                if (this.barrageShotsLeft <= 0) {
                                    // 一轮连发结束：短冷却后换下一个攻击方式
                                    this.attackCounter = -(BARRAGE_VOLLEY_COOLDOWN + this.rand.nextInt(20));
                                    this.pickNextAttack();
                                }
                            }
                        } else if (this.arrogance == ArroganceStage.DISMISSIVE) {
                            // ===== 自大：不下杀手，只低频率"点"一发半伤气功 =====
                            this.attackCounter = 0;
                            if (--this.potShotCooldown <= 0) {
                                this.potShotCooldown = this.arrogantPotShotTicks();
                                this.fireKiShot(0.5D);
                            }
                        } else if (!this.hasAAiKiChargeSystem || this.chargingKiAttack) {
                            this.attackCounter++;
                            if (this.attackCounter >= fireAttackRate) {
                                int telegraph = this.telegraphTicks();
                                if (telegraph > 0) {
                                    // 先蓄力（可读的预告），蓄满再由 releaseVolley() 打出齐射
                                    this.startCharge(telegraph);
                                } else {
                                    this.releaseVolley();
                                }
                            }
                        }
                    } else if (this.chargeTicks > 0) {
                        // 目标脱离视野：蓄力中断，别让 NPC 定在原地
                        this.abortCharge();
                    } else if (this.attackCounter > 0 && this.barrageShotsLeft <= 0)
                    {
                        this.attackCounter -= 1;
                    }
                } else if (this.chargeTicks > 0) {
                    this.abortCharge();
                } else if (this.attackCounter > 0 && this.barrageShotsLeft <= 0) {
                    this.attackCounter -= 1;
                }
            } else {
                // 目标没了：连发 / 蓄力一起中断，别让 NPC 定在原地
                this.barrageShotsLeft = 0;
                this.abortCharge();
                super.updateEntityActionState();
            }
        }
    }

    protected NBTTagCompound nbt(EntityPlayer p, String s) {
        if (p == null) {
            return new NBTTagCompound();
        }
        NBTTagCompound nbt;
        if (s != null && s.contains("pres")) {
            if (!p.getEntityData().hasKey("PlayerPersisted")) {
                nbt = new NBTTagCompound();
                p.getEntityData().setTag("PlayerPersisted", nbt);
            } else {
                nbt = p.getEntityData().getCompoundTag("PlayerPersisted");
            }
        } else {
            nbt = p.getEntityData();
        }
        return nbt;
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.7D);
    }

    public void onDeath(DamageSource par1DamageSource) {
        Entity entitySource = par1DamageSource.getEntity();
        if ((entitySource instanceof EntityPlayer)) {
            List<?> listCloseEntities = this.worldObj
                .getEntitiesWithinAABBExcludingEntity(this,
                    this.boundingBox.expand(32.0D, 32.0D, 32.0D));
            for (int i = 0; i < listCloseEntities.size(); i++) {
                Entity entity = (Entity) listCloseEntities.get(i);
                if ((entity instanceof EntityDBCNinjin entityTrain)) {
                    // 仅向 AGGRESSIVE 类型 NPC 传播仇恨，避免波及 NEUTRAL/PACIFIC
                    if (entityTrain.mindState == MindState.AGGRESSIVE) {
                        entityTrain.becomeAngryAt(entitySource);
                    }
                }
            }
            if (this.mindState == MindState.AGGRESSIVE) {
                becomeAngryAt(entitySource);
            }
        }

        if (entitySource instanceof EntityPlayer) {
            int e = 1;
            if (entitySource instanceof EntityPlayer player) {
                JRMCoreH.expPls(player, e);
            }
        }

        if (ForgeHooks.onLivingDeath(this, par1DamageSource)) return;
        Entity entity = par1DamageSource.getEntity();
        EntityLivingBase entitylivingbase = this.func_94060_bK();

        if (this.scoreValue >= 0 && entitylivingbase != null)
        {
            entitylivingbase.addToPlayerScore(this, this.scoreValue);
        }

        if (entity != null)
        {
            entity.onKillEntity(this);
        }

        this.dead = true;
        this.func_110142_aN().func_94549_h();

        if (!this.worldObj.isRemote)
        {
            int i = 0;

            if (entity instanceof EntityPlayer)
            {
                i = EnchantmentHelper.getLootingModifier((EntityLivingBase)entity);
            }

            captureDrops = true;
            capturedDrops.clear();
            int j = 0;

            if (this.func_146066_aG() && this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot"))
            {
                this.dropFewItems(this.recentlyHit > 0, i);
                this.dropEquipment(this.recentlyHit > 0, i);

                if (this.recentlyHit > 0)
                {
                    j = this.rand.nextInt(200) - i;

                    if (j < 5)
                    {
                        this.dropRareDrop(j <= 0 ? 1 : 0);
                    }
                }
            }

            captureDrops = false;

            if (!ForgeHooks.onLivingDrops(this, par1DamageSource, capturedDrops, i, recentlyHit > 0, j))
            {
                for (EntityItem item : capturedDrops)
                {
                    worldObj.spawnEntityInWorld(item);
                }
            }
        }

        this.worldObj.setEntityState(this, (byte)3);
    }

    public void writeEntityToNBT(NBTTagCompound par1NBTTagCompound) {
        super.writeEntityToNBT(par1NBTTagCompound);
        par1NBTTagCompound.setShort("Anger", (short) this.angerLevel);
        par1NBTTagCompound.setBoolean("CanTeleport", this.canTeleport);
        par1NBTTagCompound.setBoolean("HasAnAura", this.hasAnAura);
        par1NBTTagCompound.setBoolean("AuraLightning", this.auraLightning);
        par1NBTTagCompound.setBoolean("HasAGodAura", this.hasAGodAura);
        par1NBTTagCompound.setFloat("AuraRed", this.auraRed);
        par1NBTTagCompound.setFloat("AuraGreen", this.auraGreen);
        par1NBTTagCompound.setFloat("AuraBlue", this.auraBlue);
        par1NBTTagCompound.setFloat("AuraRed2", this.auraRed2);
        par1NBTTagCompound.setFloat("AuraGreen2", this.auraGreen2);
        par1NBTTagCompound.setFloat("AuraBlue2", this.auraBlue2);
        par1NBTTagCompound.setByte("Data1", this.data1);
        par1NBTTagCompound.setByte("Data2", this.data2);
    }

    public void readEntityFromNBT(NBTTagCompound par1NBTTagCompound) {
        super.readEntityFromNBT(par1NBTTagCompound);
        if (par1NBTTagCompound == null) {
            return;
        }
        this.angerLevel = par1NBTTagCompound.getShort("Anger");
        this.canTeleport = par1NBTTagCompound.getBoolean("CanTeleport");
        this.hasAnAura = par1NBTTagCompound.getBoolean("HasAnAura");
        this.auraLightning = par1NBTTagCompound.getBoolean("AuraLightning");
        this.hasAGodAura = par1NBTTagCompound.getBoolean("HasAGodAura");
        // 颜色/攻击类型会被直接用于渲染和弹幕生成，必须限制在合法范围内
        this.auraRed = clampColor(par1NBTTagCompound.getFloat("AuraRed"));
        this.auraGreen = clampColor(par1NBTTagCompound.getFloat("AuraGreen"));
        this.auraBlue = clampColor(par1NBTTagCompound.getFloat("AuraBlue"));
        this.auraRed2 = clampColor(par1NBTTagCompound.getFloat("AuraRed2"));
        this.auraGreen2 = clampColor(par1NBTTagCompound.getFloat("AuraGreen2"));
        this.auraBlue2 = clampColor(par1NBTTagCompound.getFloat("AuraBlue2"));
        this.data1 = clampByte(par1NBTTagCompound.getByte("Data1"), 1, 6, (byte) 1);
        this.data2 = clampByte(par1NBTTagCompound.getByte("Data2"), 0, 8, (byte) 0);
    }

    /** 颜色分量必须是 0-255 之间的有限值 */
    private static float clampColor(float value) {
        if (Float.isNaN(value)) {
            return 0.0F;
        }
        return Math.max(0.0F, Math.min(255.0F, value));
    }

    /** 限制 byte 型数据范围，防止 NBT 中的越界值被当作数组下标使用 */
    private static byte clampByte(byte value, int min, int max, byte defaultValue) {
        if (value < min || value > max) {
            return defaultValue;
        }
        return value;
    }

    /**
     * 一轮齐射结束后，从该 NPC 的攻击谱系（构造器传入的数组）中随机切换下一个攻击方式。
     * 这就是 DBC 原版（如布罗利）的设计：数组里的每一种攻击都会被用到，
     * 包括 type 6 连发小气功；连发结束后也会自然切到别的攻击。
     */
    private void pickNextAttack() {
        if (this.attacksType == null || this.attacksType.length <= 1) {
            return;
        }
        int next = this.rand.nextInt(this.attacksType.length);
        if (next == this.attackIndex) {
            next = (next + 1) % this.attacksType.length;
        }
        this.attackIndex = next;
        this.data1 = clampByte(this.attacksType[next], 1, 6, (byte) 1);
        byte color = (this.attacksColor != null && this.attacksColor.length > 0)
            ? this.attacksColor[Math.min(next, this.attacksColor.length - 1)] : (byte) 0;
        this.data2 = clampByte(color, 0, 8, (byte) 0);
    }

    // ==================== 心态系统 ====================

    /**
     * 评估心态：NPC 用任务系统给自身的攻击力/血量，对比玩家属性 + 当前血量与气。
     * 实力比 = NPC攻击 × NPC血量 ÷ (玩家攻击 × 玩家血量) × 偏置
     * 属性压过玩家 → 小瞧（CONTEMPT）；玩家残血/气空 → 更被小瞧 → 进入戏耍。
     */
    private void evaluateMentality(EntityLivingBase target) {
        if (!ModConfig.combatMentalityEnabled) {
            this.mentality = Mentality.SERIOUS;
            this.arrogance = ArroganceStage.NONE;
            return;
        }
        if (!(target instanceof EntityPlayer)) {
            this.mentality = Mentality.SERIOUS;
            this.arrogance = ArroganceStage.NONE;
            return;
        }
        EntityPlayer p = (EntityPlayer) target;
        if (p.capabilities.isCreativeMode) {
            this.mentality = Mentality.SERIOUS;
            this.arrogance = ArroganceStage.NONE;
            return;
        }

        double npcAtk = this.npcAttackPower();
        double npcHp = this.npcMaxHealthPower();
        double pAtk = playerAttackPower(p);
        // 玩家血量必须走 DBC 的 Body 系统：原版 getHealth()/getMaxHealth() 在 DBC 玩家身上恒为 20/20，
        // 于是"血量百分比"永远是 100%，自大的触发条件（<40%）永远不成立（这就是"从不嘲讽"的根因）。
        double[] body = playerBodyPair(p);
        double pCurHp = Math.max(0.0D, body[0]);
        double pMaxHp = Math.max(1.0D, body[1]);
        double hpFrac = Math.min(1.0D, pCurHp / pMaxHp);
        int pKi = dbcInt(p, "jrmcEnrgy", 0);

        // 分轴比较：攻击、血量各除以"势均力敌基准"再取几何平均
        // 基准（用户定）：NPC 攻击 ≤ 玩家 2 倍、血量 ≤ 玩家 3 倍 都算势均力敌 → ratio ≈ 1.0
        double atkRatio = npcAtk / pAtk;
        double hpRatio = npcHp / pMaxHp;
        double evenAtk = ModConfig.combatEvenAttackRatio > 0.1D ? ModConfig.combatEvenAttackRatio : 2.0D;
        double evenHp = ModConfig.combatEvenHealthRatio > 0.1D ? ModConfig.combatEvenHealthRatio : 3.0D;
        double ratio = Math.sqrt((atkRatio / evenAtk) * (hpRatio / evenHp))
            * ModConfig.combatNpcPowerBias;

        // 状态修正：玩家残血 / 气空 → 更被小瞧
        if (hpFrac < 0.30D) ratio *= 1.25D;
        if (pKi <= 0) ratio *= 1.15D;

        Mentality m;
        String forced = ModConfig.combatForcedMentality;
        if (forced != null && !forced.isEmpty() && !"AUTO".equals(forced)) {
            try {
                m = Mentality.valueOf(forced);
            } catch (IllegalArgumentException e) {
                m = mentalityFromRatio(ratio);
            }
        } else {
            m = mentalityFromRatio(ratio);
        }

        // ===== 自大 → 烦躁 → 认真 的状态推进 =====
        int recheck = Math.max(10, ModConfig.combatMentalityRecheckTicks);
        if (this.arroganceCooldown > 0) {
            this.arroganceCooldown -= recheck;
        }
        double triggerHp = ModConfig.combatArrogantTriggerHp / 100.0D;
        double recoverHp = ModConfig.combatArrogantRecoverHp / 100.0D;
        boolean canBeArrogant = (m == Mentality.CONTEMPT)
            && this.arroganceCooldown <= 0
            && hpFrac < triggerHp;

        if (canBeArrogant) {
            if (this.arrogance == ArroganceStage.NONE) {
                // 刚进入自大：摆出瞧不起人的姿态，先说一句
                this.arrogance = ArroganceStage.DISMISSIVE;
                this.arrogantTicks = 0;
                this.potShotCooldown = 30;
                this.taunt(p, TauntKind.ARROGANT);
                this.tauntCooldown = this.tauntIntervalTicks();
            }
            this.arrogantTicks += recheck;

            if (hpFrac >= recoverHp) {
                // 玩家恢复状态：嘲讽几句，然后开始认真
                this.taunt(p, TauntKind.IMPATIENT);
                this.arrogance = ArroganceStage.NONE;
                this.arroganceCooldown = Math.max(200, ModConfig.combatArroganceCooldownSeconds * 20);
                m = Mentality.SERIOUS;
            } else if (this.arrogance == ArroganceStage.DISMISSIVE
                && this.arrogantTicks >= Math.max(100, ModConfig.combatArrogantPatienceSeconds * 20)) {
                // 玩家在自大状态下活太久 → 烦躁，开始主动攻击
                this.arrogance = ArroganceStage.ANNOYED;
                this.taunt(p, TauntKind.IMPATIENT);
                this.tauntCooldown = this.tauntIntervalTicks();
            }
        } else if (this.arrogance != ArroganceStage.NONE) {
            if (hpFrac >= recoverHp) {
                // 玩家恢复：嘲讽 + 认真 + 冷却
                this.taunt(p, TauntKind.IMPATIENT);
                this.arroganceCooldown = Math.max(200, ModConfig.combatArroganceCooldownSeconds * 20);
                m = Mentality.SERIOUS;
            }
            this.arrogance = ArroganceStage.NONE;
        }

        boolean changed = this.mentality != m;
        this.mentality = m;

        // 日志：心态变化或前几次评估（方便按实际手感调 npc power bias）
        if (changed || mentalityLogs < 6) {
            mentalityLogs++;
            System.out.println("[ninjin-mentality] " + this.getCommandSenderName()
                + " mentality=" + m
                + (this.arrogance != ArroganceStage.NONE ? "(自大:" + this.arrogance + ")" : "")
                + " ratio=" + String.format("%.2f", ratio)
                + " atkRatio=" + String.format("%.2f", atkRatio)
                + " hpRatio=" + String.format("%.2f", hpRatio)
                + " npcAtk=" + String.format("%.1f", npcAtk)
                + " npcHp=" + String.format("%.1f", npcHp)
                + " playerAtk=" + String.format("%.1f", pAtk)
                + " playerHp=" + String.format("%.0f/%.0f", pCurHp, pMaxHp)
                + " playerHpPct=" + String.format("%.0f", hpFrac * 100.0D)
                + " playerKi=" + pKi
                + " profile=" + profile());
        }
    }

    /**
     * 实力比 → 心态。1.0 = 势均力敌（NPC 攻击 ≤ 玩家 2 倍、血量 ≤ 玩家 3 倍）。
     * 2.0 ≈ 两轴各再翻一倍（攻击 ~4 倍 + 血量 ~6 倍）→ 小瞧。
     */
    private Mentality mentalityFromRatio(double ratio) {
        if (ratio >= 2.0D) return Mentality.CONTEMPT;      // 属性压制 → 小瞧玩家
        if (ratio >= 1.2D) return Mentality.CONFIDENT;     // 占优
        if (ratio >= 0.7D) return Mentality.SERIOUS;       // 势均力敌
        if (ratio >= 0.35D) return Mentality.DESPERATE;
        return Mentality.FEARFUL;
    }

    /** NPC 攻击力：优先用 DBC 生成时写入的值（任务系统给的），否则用当前属性 */
    private double npcAttackPower() {
        double v = 0.0D;
        try {
            NBTTagCompound data = this.getEntityData();
            if (data.hasKey("jrmcSpawnInitiatedCAT")) {
                v = data.getDouble("jrmcSpawnInitiatedCAT");
            }
        } catch (Throwable ignored) {
        }
        if (v <= 0.0D) {
            v = this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
        }
        return Math.max(1.0D, v);
    }

    /** NPC 血量：优先用 DBC 生成时写入的值 */
    private double npcMaxHealthPower() {
        double v = 0.0D;
        try {
            NBTTagCompound data = this.getEntityData();
            if (data.hasKey("jrmcSpawnInitiatedCHP")) {
                v = data.getDouble("jrmcSpawnInitiatedCHP");
            }
        } catch (Throwable ignored) {
        }
        if (v <= 0.0D) {
            v = this.getMaxHealth();
        }
        return Math.max(1.0D, v);
    }

    /** 玩家攻击力：先用原版攻击属性（DBC 会按力量改写），退化时用 jrmcStr 兜底估算 */
    private static double playerAttackPower(EntityPlayer p) {
        double v = 1.0D;
        try {
            v = p.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
        } catch (Throwable ignored) {
        }
        if (v <= 1.5D) {
            int str = dbcInt(p, "jrmcStr", 0);
            if (str > 0) {
                v = str * 0.5D;
            }
        }
        return Math.max(1.0D, v);
    }

    /**
     * 玩家血量 [当前, 上限]。
     *
     * <p>DBC 玩家的血量是它自己的 Body 系统（NBT 键 {@code jrmcBdy} = 当前血量），
     * 原版 {@code getMaxHealth()} 对 DBC 玩家恒为 20 —— 直接用它算血量百分比会永远得到 100%。
     * 上限照 npcdbc 的 {@code DBCDataStats.getMaxBody()}：
     * {@code JRMCoreH.stat(player, 2, powertype, 2, CON, race, class, 0)}（键名也照 DBCData：
     * {@code jrmcCnsI / jrmcPwrtyp / jrmcRace / jrmcClass}）；
     * 拿不到就用"见过的最高 Body"近似（往下取整安全：宁可低估优势，也不会误判成残血）。</p>
     */
    private static double[] playerBodyPair(EntityPlayer p) {
        int cur = dbcInt(p, "jrmcBdy", 0);
        if (cur > 0) {
            int max = dbcMaxBody(p);
            if (max <= 0) {
                Integer seen = DBC_MAX_BODY.get(p);
                max = seen == null ? cur : Math.max(seen, cur);
            }
            if (max > 0) {
                DBC_MAX_BODY.put(p, max);
                return new double[]{ cur, max };
            }
        }
        return new double[]{ p.getHealth(), Math.max(1.0F, p.getMaxHealth()) };
    }

    /** 玩家 DBC 血量上限（读不到返回 0，由调用方兜底） */
    private static int dbcMaxBody(EntityPlayer p) {
        try {
            int con = dbcInt(p, "jrmcCnsI", 0);
            if (con <= 0) {
                return 0;
            }
            int powertype = dbcInt(p, "jrmcPwrtyp", 1);
            int race = dbcInt(p, "jrmcRace", 0);
            int cls = dbcInt(p, "jrmcClass", 0);
            return JinRyuu.JRMCore.JRMCoreH.stat(p, 2, powertype, 2, con, race, cls, 0.0F);
        } catch (Throwable t) {
            return 0;
        }
    }

    /** 玩家血量上限记忆（DBC stat 读不到时用"见过的最高值"近似） */
    private static final java.util.Map<EntityPlayer, Integer> DBC_MAX_BODY = new java.util.WeakHashMap<>();

    /** 读 DBC 玩家数据（字段不存在/未加载时返回兜底值） */
    private static int dbcInt(EntityPlayer p, String key, int fallback) {
        try {
            return JinRyuu.JRMCore.JRMCoreH.getInt(p, key);
        } catch (Throwable t) {
            return fallback;
        }
    }

    /** 心态对环绕距离的影响：恐惧 = 拉远，苦战 = 贴近，小瞧 = 稍微拉远逗你 */
    private double mentalityRangeMultiplier() {
        if (this.arrogance == ArroganceStage.ANNOYED) return 0.85D; // 烦躁：主动压上去
        switch (this.mentality) {
            case FEARFUL: return 1.5D;
            case CONTEMPT: return 1.2D;
            case DESPERATE: return 0.75D;
            default: return 1.0D;
        }
    }

    /** 心态对一轮齐射间隔的影响 */
    private double mentalityVolleyMultiplier() {
        if (this.arrogance == ArroganceStage.ANNOYED) return 0.85D; // 烦躁：不再放水，加压
        switch (this.mentality) {
            case CONTEMPT: return 1.8D;     // 小瞧：慢慢打，放水
            case CONFIDENT: return 1.2D;
            case DESPERATE: return 0.7D;    // 苦战：火力全开
            case FEARFUL: return 1.3D;
            default: return 1.0D;
        }
    }

    /** 心态对蓄力预告时长的影响 */
    private double mentalityChargeMultiplier() {
        if (this.arrogance == ArroganceStage.ANNOYED) return 0.9D;  // 烦躁：蓄力变短
        switch (this.mentality) {
            case CONTEMPT: return 1.5D;     // 小瞧：慢悠悠蓄力，给你机会
            case CONFIDENT: return 1.15D;
            case DESPERATE: return 0.75D;
            case FEARFUL: return 1.2D;
            default: return 1.0D;
        }
    }

    /** 心态对连发发数的影响 */
    private int mentalityBarrageBonus() {
        if (this.arrogance == ArroganceStage.ANNOYED) return 1;     // 烦躁：开始连发压制
        switch (this.mentality) {
            case CONTEMPT: return -2;       // 小瞧：懒得连发
            case DESPERATE: return 2;       // 苦战：一梭子打满
            case FEARFUL: return -2;
            default: return 0;
        }
    }

    /**
     * 自大时的移动：绝不主动靠近玩家 —— 玩家靠近就后退，保持距离悬停；
     * 玩家跑远了也只是从上方慢慢跟，不贴脸。
     */
    private void arrogantMovement(EntityLivingBase target, boolean shouldFly) {
        double dx = this.posX - target.posX;
        double dz = this.posZ - target.posZ;
        double dist = Math.hypot(dx, dz);
        double keep = Math.max(6.0D, ModConfig.combatArrogantKeepDistance);

        if (dist < keep) {
            // 玩家靠过来了：后退到保持距离之外（带避障）
            double h = Math.max(0.01D, dist);
            Vec3 away = Vec3.createVectorHelper(dx / h, 0.12D, dz / h).normalize();
            Vec3 steered = steerAroundObstacles(away);
            if (steered != null) {
                this.motionX += steered.xCoord * 0.16D;
                this.motionY += steered.yCoord * 0.10D + (shouldFly ? 0.02D : 0.0D);
                this.motionZ += steered.zCoord * 0.16D;
            }
            capMotion(shouldFly ? 0.9D : 0.45D);
        } else if (dist > keep + 10.0D) {
            // 玩家跑远了：从上方慢慢跟，不贴脸
            flyToward(target.posX, target.posY + 5.0D, target.posZ, 0.6D);
        } else {
            // 保持距离悬停 + 轻微横向游走（"居高临下"的姿态）
            double h = Math.max(0.01D, dist);
            double tangentX = -dz / h * this.orbitDir;
            double tangentZ = dx / h * this.orbitDir;
            double desiredY = target.posY + target.getEyeHeight() + (shouldFly ? 3.0D : 0.5D);
            double moveY = Math.max(-0.15D, Math.min(0.15D, (desiredY - this.posY) * 0.08D));
            Vec3 desired = Vec3.createVectorHelper(tangentX * 0.35D, moveY, tangentZ * 0.35D).normalize();
            Vec3 steered = steerAroundObstacles(desired);
            if (steered != null) {
                this.motionX += steered.xCoord * 0.07D;
                this.motionY += steered.yCoord * 0.07D;
                this.motionZ += steered.zCoord * 0.07D;
            }
            capMotion(0.45D);
        }
        this.fallDistance = 0.0F;
        if (++this.orbitFlipTimer > 160 + this.rand.nextInt(80)) {
            this.orbitFlipTimer = 0;
            this.orbitDir = -this.orbitDir;
        }
    }

    // ==================== 气功开路（头顶被方块挡住）====================

    /**
     * 头顶有实心方块挡住、而目标在上方时：朝方块打一发放水气功，几 tick 后把那一层打掉。
     * 返回 true = 这一 tick 在专心开路（跳过常规战斗移动）。
     */
    private boolean tryBreakCeiling(EntityLivingBase target) {
        if (!ModConfig.combatBreakBlocks || this.worldObj.isRemote) {
            return false;
        }
        // 只在"目标明显在上方 + 水平不远"时开路（否则该绕就绕）
        if (target.posY <= this.posY + 2.0D) {
            return false;
        }
        double hdist = Math.hypot(target.posX - this.posX, target.posZ - this.posZ);
        if (hdist > 8.0D) {
            return false;
        }
        if (this.breakCooldown > 0) {
            this.breakCooldown--;
            return this.pendingBreakTicks > 0;
        }

        int bx = MathHelper.floor_double(this.posX);
        int bz = MathHelper.floor_double(this.posZ);
        int headY = MathHelper.floor_double(this.posY + this.height);
        int blockY = -1;
        for (int y = headY; y <= headY + 3; y++) {
            if (this.isBreakableAt(bx, y, bz)) {
                blockY = y;
                break;
            }
        }
        if (blockY < 0) {
            return false; // 头顶是通的，正常打
        }

        // 先瞄准方块中心（开火 / 绕行都用这个朝向）
        double cx = bx + 0.5D;
        double cy = blockY + 0.5D;
        double cz = bz + 0.5D;
        double dx = cx - this.posX;
        double dy = cy - (this.posY + this.height * 0.5D);
        double dz = cz - this.posZ;
        double horiz = Math.hypot(dx, dz);
        this.renderYawOffset = this.rotationYaw = -((float)Math.atan2(dx, dz)) * 180.0F / (float)Math.PI;
        this.rotationPitch = (float)(-Math.atan2(dy, horiz) * 180.0D / Math.PI);

        if (dbcKiBreaksBlocks()) {
            // 【DBC 气功能打碎方块】直接开火，破坏交给 DBC 自己结算（我们不用手拆）
            this.fireKiShot(0.5D);
            this.pendingBreakTicks = 0;
            this.breakCooldown = 30;
            return true;
        }

        if (ModConfig.combatBreakBlockMine) {
            // 【可选】气功打不碎方块：自己拆那一层，并打出气功动作假装是气功打碎的
            this.fireKiShot(0.5D);
            this.pendingBreakX = bx;
            this.pendingBreakY = blockY;
            this.pendingBreakZ = bz;
            this.pendingBreakTicks = 6;
            this.breakCooldown = 30;
            return true;
        }

        // 【默认】气功打不碎 → 换方法：横向找缺口绕上去（找不到就交回常规 AI，该瞬移就瞬移）
        this.breakCooldown = 20;
        return this.tryDetourCeiling(target, headY);
    }

    /**
     * 气功打不碎方块时的替代方案：横向找一条通到上方的缺口，飞过去绕上。
     * 返回 true = 这一 tick 在绕行（跳过常规战斗移动）。
     */
    private boolean tryDetourCeiling(EntityLivingBase target, int headY) {
        if (this.detourTicks > 0) {
            this.detourTicks--;
            this.flyToward(this.detourX, this.detourY, this.detourZ, 0.95D);
            return true;
        }
        if (this.detourScanCooldown > 0) {
            this.detourScanCooldown--;
            return false;
        }
        this.detourScanCooldown = 10;   // 每 10 tick 扫一次，避免每 tick 扫几百个方块

        int bx = MathHelper.floor_double(this.posX);
        int bz = MathHelper.floor_double(this.posZ);
        int bestX = 0;
        int bestZ = 0;
        int bestScore = Integer.MAX_VALUE;
        boolean found = false;
        for (int r = 2; r <= 6 && !found; r++) {
            for (int ddx = -r; ddx <= r; ddx++) {
                for (int ddz = -r; ddz <= r; ddz++) {
                    if (Math.max(Math.abs(ddx), Math.abs(ddz)) != r) {
                        continue;   // 只看当前这一圈
                    }
                    int gx = bx + ddx;
                    int gz = bz + ddz;
                    boolean clear = true;
                    for (int y = headY; y <= headY + 3 && clear; y++) {
                        if (this.isBreakableAt(gx, y, gz)) {
                            clear = false;
                        }
                    }
                    if (clear) {
                        int score = ddx * ddx + ddz * ddz;
                        if (score < bestScore) {
                            bestScore = score;
                            bestX = gx;
                            bestZ = gz;
                            found = true;
                        }
                    }
                }
            }
        }
        if (!found) {
            return false;   // 整片都被盖住：交回常规 AI（能瞬移的会瞬移上去）
        }
        this.detourX = bestX + 0.5D;
        this.detourY = headY + 2.5D;
        this.detourZ = bestZ + 0.5D;
        this.detourTicks = 25;
        this.flyToward(this.detourX, this.detourY, this.detourZ, 0.95D);
        return true;
    }

    /** 打掉那一层的 3x3（只打可破坏的实心方块） */
    private void breakCeilingLayer(int bx, int by, int bz) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (this.isBreakableAt(bx + dx, by, bz + dz)) {
                    this.worldObj.func_147480_a(bx + dx, by, bz + dz, ModConfig.combatBreakBlockDrops);
                }
            }
        }
    }

    /**
     * DBC 的「气功能否破坏方块」——读 JRMCore 的 Explosion Griefing 配置。
     * 字段：{@code JRMCoreConfig.cexpGriOff}（运行时值）/ {@code expGriOff}（配置值）；
     * {@code ...GriOff = true} 表示"破坏关闭"→ 气功打不碎方块。
     * 读不到时按"能破坏"处理（反正有兜底逻辑：方块还在就改走绕行）。
     */
    public static boolean dbcKiBreaksBlocks() {
        if (dbcKiGriefCache != null) {
            return dbcKiGriefCache;
        }
        boolean breaks = true;
        try {
            Class<?> cfgCls = Class.forName("JinRyuu.JRMCore.JRMCoreConfig");
            Boolean griOff = null;
            try {
                griOff = (Boolean) cfgCls.getField("cexpGriOff").get(null);
            } catch (Throwable ignored) {
                // 换配置值字段
            }
            if (griOff == null) {
                try {
                    griOff = (Boolean) cfgCls.getField("expGriOff").get(null);
                } catch (Throwable ignored) {
                    // 两个都读不到就保持默认
                }
            }
            if (griOff != null) {
                breaks = !griOff;
            }
        } catch (Throwable ignored) {
            // DBC 不在（单测/独立环境）时按"能破坏"处理
        }
        dbcKiGriefCache = breaks;
        return breaks;
    }

    /** 是否是可被气功打掉的实心方块（基岩这类硬度 < 0 的跳过） */
    private boolean isBreakableAt(int x, int y, int z) {
        try {
            net.minecraft.block.Block block = this.worldObj.getBlock(x, y, z);
            if (block == null || block.isAir(this.worldObj, x, y, z)) {
                return false;
            }
            if (!block.getMaterial().isSolid()) {
                return false;
            }
            return block.getBlockHardness(this.worldObj, x, y, z) >= 0.0F;
        } catch (Throwable t) {
            return false;
        }
    }

    /** 自大时低频率骚扰的间隔（tick） */
    private int arrogantPotShotTicks() {
        int seconds = Math.max(1, ModConfig.combatArrogantPotShotSeconds);
        return seconds * 20 + this.rand.nextInt(20);
    }

    /** 嘲讽间隔（tick）：至少 15 秒，配置写小了也按 15 秒算 */
    private int tauntIntervalTicks() {
        return Math.max(15, ModConfig.combatTauntIntervalSeconds) * 20;
    }

    /** 按间隔发嘲讽（间隔 ≥15 秒，且要通过正派过滤） */
    private void maybeTaunt(EntityPlayer p, TauntKind kind) {
        if (this.worldObj.isRemote || !this.tauntsAllowed()) {
            return;
        }
        // 初见第一句不受冷却限制（否则任务召唤后 10 秒内打起来，那句"你是哪来的蝼蚁"会被吃掉）
        boolean firstLine = this.lastTauntKind == null;
        if (this.tauntCooldown > 0 && !(kind == TauntKind.ENCOUNTER && firstLine)) {
            return;
        }
        this.tauntCooldown = this.tauntIntervalTicks();
        this.taunt(p, kind);
    }

    /**
     * 是否允许说嘲讽台词：正派 NPC 不说（名单过滤，不用 alignment —— 那个字段没认真填过）。
     * 匹配方式：类名 + 实体 ID 的小写串，对名单里的片段做包含判断。
     */
    private boolean tauntsAllowed() {
        if (this.tauntAllowedCache != null) {
            return this.tauntAllowedCache;
        }
        this.tauntAllowedCache = computeTauntsAllowed();
        return this.tauntAllowedCache;
    }

    /** 名单是静态配置（改完要重进游戏），算一次即可 */
    private boolean computeTauntsAllowed() {
        if (!ModConfig.combatTauntMessages) {
            return false;
        }
        String mode = ModConfig.combatTauntFilterMode;
        String list = ModConfig.combatTauntEntityList;
        if (mode == null || "NONE".equals(mode) || list == null || list.isEmpty()) {
            return true;
        }
        String self = this.entityMatchString();
        boolean listed = containsToken(list, self);
        if (listed && containsToken(ModConfig.combatTauntAlwaysAllowed, self)) {
            return true; // 名字撞车的反派（如 GokuBlack）
        }
        if ("WHITELIST".equals(mode)) {
            return listed;
        }
        return !listed; // BLACKLIST：名单里的（正派）不说
    }

    /** 用于名单匹配的自身标识（类名 + 实体 ID，均小写） */
    private String entityMatchString() {
        StringBuilder sb = new StringBuilder(this.getClass().getSimpleName().toLowerCase());
        try {
            String reg = net.minecraft.entity.EntityList.getEntityString(this);
            if (reg != null) {
                sb.append(',').append(reg.toLowerCase());
            }
        } catch (Throwable ignored) {
        }
        return sb.toString();
    }

    /** 逗号分隔名单里是否有片段命中（不分大小写） */
    private static boolean containsToken(String list, String haystack) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (String token : list.split(",")) {
            String t = token.trim().toLowerCase();
            if (!t.isEmpty() && haystack.contains(t)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 嘲讽台词：走语言文件，键名 message.ninjin.taunt.encounter.N / arrogant.N / impatient.N / flee.N
     * （zh_CN / en_US / fr_FR 三份都写了；其他语言由 MC 自动回退 en_US）。
     * 用 ChatComponentTranslation：服务端只发键名，客户端按自己的语言显示。
     */
    private void taunt(EntityPlayer p, TauntKind kind) {
        // 自动探测语言文件里实际存在到第几句（加台词只改 lang 文件，不用动代码）
        String prefix = "message.ninjin.taunt." + kind.prefix;
        // 先收集语言文件里"实际存在"的句子，再等概率挑一句。
        // （旧写法从随机起点往后找第一个存在的 → 严重偏向 1 号，导致只听到"别跑"那一句）
        int[] existing = new int[TAUNT_MAX_SCAN];
        int count = 0;
        for (int n = 1; n <= TAUNT_MAX_SCAN; n++) {
            String candidate = prefix + n;
            // 1.7.10 里查不到的键会原样返回，用它判断该句是否存在
            if (!net.minecraft.util.StatCollector.translateToLocal(candidate).equals(candidate)) {
                existing[count++] = n;
            }
        }
        String key;
        if (count > 0) {
            // 避免和上一句重复：把上一句从候选里排除（剩下一句时就不再排除）
            int pick = existing[this.rand.nextInt(count)];
            if (count > 1 && kind == this.lastTauntKind && pick == this.lastTauntLine) {
                int retry = existing[this.rand.nextInt(count)];
                if (retry != pick) {
                    pick = retry;
                } else {
                    // 随机又撞上同一句：顺移一位
                    for (int i = 0; i < count; i++) {
                        if (existing[i] != pick) {
                            pick = existing[i];
                            break;
                        }
                    }
                }
            }
            this.lastTauntKind = kind;
            this.lastTauntLine = pick;
            key = prefix + pick;
        } else {
            key = prefix + 1; // 语言文件整个缺失时的兜底（聊天栏会显示键名，属于异常情况）
        }
        net.minecraft.util.IChatComponent msg = new net.minecraft.util.ChatComponentText(
            "\u00a77[" + this.getCommandSenderName() + "]\u00a7r ");
        msg.appendSibling(new ChatComponentTranslation(key));
        p.addChatMessage(msg);
    }

    // ==================== 战斗节奏 / 性格 / 阶段 辅助方法 ====================

    /** 连发每发间隔（tick）：配置没加载时回退到默认值 */
    private int barrageInterval() {
        int v = ModConfig.combatBarrageIntervalTicks;
        return v >= 2 ? v : BARRAGE_SHOT_INTERVAL;
    }

    /** 本轮连发在首发之后还要补打的发数（配置 + 性格 + 残血阶段） */
    private int barrageExtraShots() {
        int min = ModConfig.combatBarrageMin > 0 ? ModConfig.combatBarrageMin : BARRAGE_MIN_SHOTS;
        int max = ModConfig.combatBarrageMax >= min ? ModConfig.combatBarrageMax : BARRAGE_MAX_SHOTS;
        int extra = min + this.rand.nextInt(Math.max(1, max - min + 1))
            + this.profileBarrageBonus() + this.phaseBarrageBonus() + this.mentalityBarrageBonus();
        return Math.max(1, extra);
    }

    /** 蓄力结束：打出一轮齐射（首发 + 连发的后续发数），并把状态切回常规 */
    private void releaseVolley() {
        this.fireKiShot();
        if (this.data1 == 6) {
            this.barrageShotsLeft = this.barrageExtraShots();
            this.barrageCooldown = this.barrageInterval();
        } else {
            // 一轮齐射结束，从攻击谱系中换下一个攻击方式
            this.attackCounter = -40;
            this.pickNextAttack();
        }
        if (this.stance == CombatStance.CHARGING) {
            EntityLivingBase t = this.getAttackTarget();
            double d = t == null ? 99.0D : Math.sqrt(this.getDistanceSqToEntity(t));
            this.setStance(d <= this.meleeRange() ? CombatStance.MELEE : CombatStance.ORBIT);
        }
    }

    /** 进入蓄力预告：站定 + 聚气音效（粒子在客户端按 stance 画） */
    private void startCharge(int ticks) {
        this.chargeTicks = ticks;
        this.attackCounter = 0;
        this.setStance(CombatStance.CHARGING);
        // 蓄力音效：DBC4.cbeam1s ~ cbeam7s 随机（DBC 的 beam 蓄力音）
        this.worldObj.playSoundAtEntity(this,
            "jinryuudragonbc:DBC4.cbeam" + (1 + this.rand.nextInt(7)) + "s", 0.6F, 1.0F);
    }

    /** 蓄力被打断（目标丢失 / 超出距离 / 看不见） */
    private void abortCharge() {
        if (this.chargeTicks <= 0) {
            return;
        }
        this.chargeTicks = 0;
        if (this.stance == CombatStance.CHARGING) {
            this.setStance(CombatStance.APPROACH);
        }
    }

    /** 本轮齐射的蓄力预告时长（0 = 不预告） */
    private int telegraphTicks() {
        int base = ModConfig.combatChargeTicks;
        if (base <= 0) {
            return 0;
        }
        double mult = this.profileChargeMultiplier() * this.phaseChargeMultiplier()
            * this.mentalityChargeMultiplier();
        return Math.max(0, (int) Math.round(base * mult));
    }

    /** 战斗性格：AUTO 时按攻击谱系自动判定一次并缓存 */
    private CombatProfile profile() {
        if (this.cachedProfile != null) {
            return this.cachedProfile;
        }
        String forced = ModConfig.combatForcedProfile;
        if (forced != null && !forced.isEmpty() && !"AUTO".equals(forced)) {
            try {
                this.cachedProfile = CombatProfile.valueOf(forced);
                return this.cachedProfile;
            } catch (IllegalArgumentException ignored) {
                // 配置值写错就当 AUTO
            }
        }
        boolean hasBig = false, hasSmall = false, hasWave = false;
        if (this.attacksType != null) {
            for (byte t : this.attacksType) {
                if (t == 5) hasBig = true;
                else if (t == 6) hasSmall = true;
                else if (t == 3 || t == 4) hasWave = true;
            }
        }
        if (hasBig) {
            this.cachedProfile = CombatProfile.SNIPER;          // 有大波 → 远距离狙击
        } else if (hasSmall) {
            this.cachedProfile = CombatProfile.HARASSER;        // 有连发 → 中距离骚扰
        } else if (hasWave) {
            this.cachedProfile = CombatProfile.TANK;            // 范围波 → 站桩压制
        } else {
            this.cachedProfile = CombatProfile.BRAWLER;         // 只有直弹/圆盘 → 贴脸近战
        }
        return this.cachedProfile;
    }

    /** 残血越贴脸：0 / 1.5 / 3 / 4.5 格 */
    private double phaseTighten() {
        return ModConfig.combatPhasesEnabled ? this.combatPhase * 1.5D : 0.0D;
    }

    /** 当前性格的环绕最近距离（格） */
    private double orbitMin() {
        double base;
        switch (profile()) {
            case SNIPER: base = 15.0D; break;
            case HARASSER: base = 7.0D; break;
            case BRAWLER: base = 3.5D; break;
            default: base = 9.0D; break; // TANK
        }
        return Math.max(2.5D, base * mentalityRangeMultiplier() - phaseTighten());
    }

    /** 当前性格的环绕最远距离（格） */
    private double orbitMax() {
        double base;
        switch (profile()) {
            case SNIPER: base = 26.0D; break;
            case HARASSER: base = 15.0D; break;
            case BRAWLER: base = 9.0D; break;
            default: base = 18.0D; break; // TANK
        }
        return Math.max(orbitMin() + 2.0D, base * mentalityRangeMultiplier() - phaseTighten());
    }

    /** 近战判定距离（近战型更愿意贴上来） */
    private double meleeRange() {
        double base = ModConfig.combatMeleeRange;
        if (profile() == CombatProfile.BRAWLER) {
            base += 1.0D;
        }
        return Math.max(2.0D, base);
    }

    /** 性格对蓄力时长的影响 */
    private double profileChargeMultiplier() {
        switch (profile()) {
            case SNIPER: return 1.15D;   // 大波蓄得久一点，更好读
            case HARASSER: return 0.85D; // 骚扰型出手快
            default: return 1.0D;
        }
    }

    /** 残血阶段对蓄力时长的影响（越残血越短，越难躲） */
    private double phaseChargeMultiplier() {
        if (!ModConfig.combatPhasesEnabled) {
            return 1.0D;
        }
        switch (this.combatPhase) {
            case 1: return 0.9D;
            case 2: return 0.8D;
            case 3: return 0.65D;
            default: return 1.0D;
        }
    }

    /** 性格对一轮齐射间隔的影响 */
    private double profileVolleyMultiplier() {
        switch (profile()) {
            case SNIPER: return 1.25D;
            case HARASSER: return 0.7D;
            case TANK: return 0.95D;
            default: return 1.1D; // BRAWLER
        }
    }

    /** 残血阶段对一轮齐射间隔的影响 */
    private double phaseVolleyMultiplier() {
        if (!ModConfig.combatPhasesEnabled) {
            return 1.0D;
        }
        switch (this.combatPhase) {
            case 1: return 0.9D;
            case 2: return 0.75D;
            case 3: return 0.6D;
            default: return 1.0D;
        }
    }

    /** 性格对连发发数的影响 */
    private int profileBarrageBonus() {
        switch (profile()) {
            case HARASSER: return 2;
            case SNIPER: return -1;
            case BRAWLER: return -1;
            default: return 0; // TANK
        }
    }

    /** 残血阶段对连发发数的影响 */
    private int phaseBarrageBonus() {
        return ModConfig.combatPhasesEnabled ? Math.min(3, this.combatPhase) : 0;
    }

    /** 近战后撤离的概率倒数（越大越不爱撤：坦克几乎不撤） */
    private int disengageDivisor() {
        int base;
        switch (profile()) {
            case SNIPER: base = 12; break;
            case HARASSER: base = 20; break;
            case BRAWLER: base = 40; break;
            default: base = 80; break; // TANK
        }
        // 心态修正：小瞧 = 爱退开逗你；恐惧 = 一直想跑；苦战 = 死缠
        switch (this.mentality) {
            case CONTEMPT: base = Math.min(base, 14); break;
            case FEARFUL: base = 8; break;
            case DESPERATE: base = Math.max(base, 60); break;
            default: break;
        }
        return Math.max(4, base);
    }

    /** 客户端：蓄力聚气粒子（朝身体中心收束，越到后面越密） */
    private void spawnChargeParticles() {
        double cx = this.posX;
        double cy = this.posY + this.height * 0.55D;
        double cz = this.posZ;
        for (int i = 0; i < 3; i++) {
            double ang = this.rand.nextDouble() * Math.PI * 2.0D;
            double r = 1.0D + this.rand.nextDouble() * 0.6D;
            double px = cx + Math.cos(ang) * r;
            double pz = cz + Math.sin(ang) * r;
            double py = cy + (this.rand.nextDouble() - 0.5D) * this.height;
            this.worldObj.spawnParticle("crit", px, py, pz,
                -Math.cos(ang) * 0.35D, 0.05D, -Math.sin(ang) * 0.35D);
        }
        if (this.rand.nextInt(2) == 0) {
            this.worldObj.spawnParticle("flame",
                cx + (this.rand.nextDouble() - 0.5D) * 0.9D,
                cy + (this.rand.nextDouble() - 0.5D) * 0.5D,
                cz + (this.rand.nextDouble() - 0.5D) * 0.9D,
                0.0D, 0.02D, 0.0D);
        }
    }

    /**
     * 发射一发气功弹。类型/颜色/伤害沿用原来的算法；
     * 连发（barrageShotsLeft > 0）时左右手交替、起点横向错开，视觉上才是"连发"而不是一条直线。
     */
    private void fireKiShot() {
        this.fireKiShot(1.0D);
    }

    /** 发射一发气功弹，damageScale < 1 = 放水（戏耍时用） */
    private void fireKiShot(double damageScale) {
        // 发射音效：DBC4.fbeam1s ~ fbeam13s 随机（DBC 的 beam 发射音）
        this.worldObj.playSoundAtEntity(this,
            "jinryuudragonbc:DBC4.fbeam" + (1 + this.rand.nextInt(13)) + "s", 0.5F, 1.0F);
        byte type = this.data1;
        byte speed = 2;
        byte effect = 1;
        byte color = this.data2;
        byte density = 1;
        byte sincantation = 0;
        byte sfire = 0;
        byte smove = 0;
        byte[] sts = JRMCoreH.techDBCstatsDefault;
        // 连发单发伤害除数：原本写死 5.0，现在可配（0 = 配置未加载，回退到原值 5.0）
        double dmgDivisor = 1.0D;
        if (this.data1 == 6) {
            double cfgDivisor = ModConfig.combatSmallKiDamageDivisor;
            dmgDivisor = cfgDivisor >= 0.5D ? cfgDivisor : 5.0D;
        }
        double scale = Math.max(0.05D, damageScale);
        int dmg = Math.max(1, (int)(50.0F / dmgDivisor * scale));
        int f = (int)getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
        int dmg1 = Math.max(1, (int)(f * 1.2F / dmgDivisor * scale));
        int cst = dmg1 / 2;
        EntityEnergyAtt kiAttack;
        if (this.data3 == 0) {
            kiAttack = new EntityEnergyAtt(this, type, speed, dmg, effect, color, density, sincantation, sfire, smove, (byte)50, dmg1, cst, sts, (byte)0);
        } else {
            kiAttack = new EntityEnergyAtt(this, type, speed, dmg, effect, color, this.data4, density, sincantation, sfire, smove, (byte)50, dmg1, cst, sts, (byte)0);
        }
        double d8 = this.width + 0.5D;
        Vec3 vec3 = getLook(1.0F);
        // 连发时左右手交替：弹丸起点沿视线横向偏移
        double side = this.barrageShotsLeft > 0 ? 0.28D * this.barrageSide : 0.0D;
        kiAttack.posX = this.posX + vec3.xCoord * d8 - vec3.zCoord * side;
        kiAttack.posY = this.posY + (this.height / 2.0F) + 0.5D;
        kiAttack.posZ = this.posZ + vec3.zCoord * d8 + vec3.xCoord * side;
        this.worldObj.spawnEntityInWorld(kiAttack);
    }

    @Override
    public boolean attackEntityFrom(DamageSource source, float amount) {
        // 保存附近非AGGRESSIVE NPC的仇恨状态
        // 父类 EntityDBCNeut.attackEntityFrom 会无差别激怒所有附近的 EntityDBCNeut,
        // 必须在调用 super 前后保存/恢复 NEUTRAL 和 PACIFIC NPC 的状态
        java.util.Map<EntityDBCNinjin, SavedAngerState> savedStates = null;
        if (source.getEntity() instanceof EntityPlayer) {
            List<EntityDBCNinjin> nearby = this.worldObj.getEntitiesWithinAABB(
                EntityDBCNinjin.class, this.boundingBox.expand(32.0D, 32.0D, 32.0D));
            if (!nearby.isEmpty()) {
                savedStates = new java.util.HashMap<EntityDBCNinjin, SavedAngerState>();
                for (EntityDBCNinjin n : nearby) {
                    if (n != this && n.mindState != MindState.AGGRESSIVE) {
                        savedStates.put(n, new SavedAngerState(n.angerLevel, n.entityToAttack));
                    }
                }
            }
        }

        boolean result = super.attackEntityFrom(source, amount);

        // 恢复非AGGRESSIVE NPC的状态 — 父类已错误地激怒了它们
        if (savedStates != null) {
            for (java.util.Map.Entry<EntityDBCNinjin, SavedAngerState> entry : savedStates.entrySet()) {
                EntityDBCNinjin n = entry.getKey();
                SavedAngerState s = entry.getValue();
                n.angerLevel = s.angerLevel;
                n.entityToAttack = s.entityToAttack;
            }
        }

        if (source.getEntity() instanceof EntityPlayer attacker) {

            // 检查是否为创造模式玩家 - 不触发仇恨或远程攻击计数
            if (attacker.capabilities.isCreativeMode) {
                return result;
            }

            // 计算距离
            double distance = getDistanceToEntity(attacker);

            // 如果在近战范围外被攻击
            if (distance > MELEE_RANGE) {
                outOfRangeHits++;

                // 原来这里"远程挨打 4 次"就发一次提醒（瞬移没真发生也发），一场架能刷 8 次 —— 
                // 现在改成瞬移真正发生时由嘲讽系统说一句（见 teleportToTarget），受 15 秒冷却与正派过滤约束。
            } else {
                // 在近战范围内被攻击则重置计数器
                outOfRangeHits = 0;
            }
        }

        // === 仇恨系统 ===
        if (result && source.getEntity() instanceof EntityLivingBase entity) {
            // 跳过创造模式玩家
            if (entity instanceof EntityPlayer && ((EntityPlayer) entity).capabilities.isCreativeMode) {
                return result;
            }
            addHate(entity, (int) amount * 2);
        }

        return result;
    }

    @SuppressWarnings("rawtypes")
    @Override
    public void onLivingUpdate() {
        // 更新肢体动画 - 这是关键修复
        this.prevLimbSwingAmount = this.limbSwingAmount;
        double dx = this.posX - this.prevPosX;
        double dz = this.posZ - this.prevPosZ;
        float moveDistance = (float) Math.sqrt(dx * dx + dz * dz) * 4.0F;

        if (moveDistance > 1.0F) {
            moveDistance = 1.0F;
        }

        this.limbSwingAmount += (moveDistance - this.limbSwingAmount) * 0.4F;
        this.limbSwing += this.limbSwingAmount;

        // ======= 关键修复：同步动画数据到客户端 =======
        if (!this.worldObj.isRemote) {
            // 服务端：更新数据观察器，同步到所有客户端
            this.dataWatcher.updateObject(DATAWATCHER_LIMB_SWING_AMOUNT, this.limbSwingAmount);
            this.dataWatcher.updateObject(DATAWATCHER_LIMB_SWING, this.limbSwing);
        } else {
            // 客户端：从数据观察器读取服务端同步的值
            Float syncedAmount = this.dataWatcher.getWatchableObjectFloat(DATAWATCHER_LIMB_SWING_AMOUNT);
            Float syncedSwing = this.dataWatcher.getWatchableObjectFloat(DATAWATCHER_LIMB_SWING);

            if (syncedAmount != null) {
                this.limbSwingAmount = syncedAmount;
            }
            if (syncedSwing != null) {
                this.limbSwing = syncedSwing;
            }
        }

        // ====== AI 与瞬移逻辑 ======
        EntityLivingBase currentTarget = this.getAttackTarget();

        // 检查目标是否为创造模式玩家，若是则清空
        if (currentTarget instanceof EntityPlayer && ((EntityPlayer) currentTarget).capabilities.isCreativeMode) {
            this.setAttackTarget(null);
            currentTarget = null;
        }

        // ====== 玩家仇恨 & 瞬移逻辑 ======
        // AGGRESSIVE 类型始终追踪；NEUTRAL 仅在被激怒后追踪
        if (this.angerLevel > 0 || this.mindState == MindState.AGGRESSIVE) {
            List<EntityPlayer> players = this.worldObj.getEntitiesWithinAABB(EntityPlayer.class,
                this.boundingBox.expand(64.0D, 64.0D, 64.0D));

            if (!players.isEmpty()) {
                for (EntityPlayer player : players) {
                    // 跳过创造模式玩家
                    if (player.capabilities.isCreativeMode) continue;

                    double distSq = this.getDistanceSqToEntity(player);

                    int minInterval = 800;
                    int maxInterval = 2000;

                    // 距离越远瞬移越快，越近越慢
                    if (distSq > 256) { // 超过16格
                        minInterval = 40;
                        maxInterval = 80;
                    } else if (distSq < 64) { // 小于8格
                        minInterval = 120;
                        maxInterval = 240;
                    } else {
                        minInterval = 80;
                        maxInterval = 200;
                    }

                    if (this.wait >= this.nextTeleportTick) {
                        this.wait = 0;
                        this.nextTeleportTick = minInterval + this.rand.nextInt(maxInterval - minInterval);

                        if (!this.worldObj.isRemote && canTeleport && distSq > 1024) { // 超过32格才随机瞬移贴近，中距离交给战斗AI
                            this.setAttackTarget(player);
                            teleportToTarget();
                            outOfRangeHits = 0;
                        } else if (distSq <= 64) { // 距离较近时使用地面追踪
                            if (!this.worldObj.isRemote && !isFlying) {
                                this.setAttackTarget(player);
                                if (distSq > 2.5 * 2.5) {
                                    this.getNavigator().tryMoveToEntityLiving(player, 1.0D);
                                }
                            }
                        }
                    }
                }
            }
        }

        // ====== 战斗 AI：状态机 + 飞行/地面移动 ======
        // AGGRESSIVE 始终追踪；NEUTRAL 仅在被激怒后追踪
        if (this.angerLevel > 0 || this.mindState == MindState.AGGRESSIVE) {
            if (currentTarget == null) {
                currentTarget = this.getAttackTarget(); // 重新获取
            }

            // 服务端决定战斗状态，经数据观察器同步给客户端（移动逻辑两侧都在跑）
            if (ModConfig.useNewCombatAI) {
                if (!this.worldObj.isRemote && currentTarget != null) {
                    updateCombatStance(currentTarget);
                    // 心态系统：定期按双方实力 + 玩家血/气重估心态
                    if (ModConfig.combatMentalityEnabled && this.mentalityTimer-- <= 0) {
                        this.mentalityTimer = Math.max(10, ModConfig.combatMentalityRecheckTicks);
                        evaluateMentality(currentTarget);
                    }
                    // 换目标 = 初见：立刻重估心态，1 秒后如果判定为"属性碾压"就丢一句
                    if (currentTarget != null && currentTarget.getEntityId() != this.lastTargetId) {
                        this.lastTargetId = currentTarget.getEntityId();
                        this.encounterTicks = 20;
                        evaluateMentality(currentTarget);
                    }
                } else if (this.worldObj.isRemote) {
                    CombatStance[] stances = CombatStance.values();
                    int s = this.dataWatcher.getWatchableObjectByte(DATAWATCHER_STANCE);
                    this.stance = stances[MathHelper.clamp_int(s, 0, stances.length - 1)];
                }
            }

            boolean shouldFly = shouldEntityFly(currentTarget);
            // isFlying 与实际采用的移动模式保持一致，供瞬移/导航等逻辑判断
            isFlying = currentTarget != null && shouldFly;

            if (currentTarget != null) {
                if (ModConfig.useNewCombatAI) {
                    // 战斗状态机：接近 / 环绕游走 / 近战 / 撤离
                    handleCombatMovement(currentTarget, shouldFly);
                } else if (shouldFly) {
                    if (ModConfig.useNewFlightAI) {
                        // 新飞行逻辑
                        handleTargetTracking(4.0D, 1.6D);
                    } else {
                        // 旧飞行逻辑
                        handleOldFlight();
                    }
                } else {
                    // 地面行走追踪逻辑
                    handleGroundTracking();
                }
            }

            // 连发期间略微减速：齐射看得清，也不会糊到玩家脸上
            if (this.barrageShotsLeft > 0) {
                capMotion(0.5D);
            }
        }

        // ====== 其他常规更新 ======
        updateArmSwingProgress();
        getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(this.moveSpeed);
        super.onLivingUpdate();

        // 定时刷新仇恨目标（每秒一次）
        if (!this.worldObj.isRemote && this.ticksExisted % 20 == 0) {
            updateTargetFromHate();
        }
    }

    @Override
    public void onUpdate() {
        super.onUpdate();

        // 客户端：定时从数据观察器同步服务端选定的攻击目标
        if (this.worldObj.isRemote) {
            handleClientUpdates(20);
        }

        // 客户端：蓄力预告的聚气粒子（stance 由服务端经数据观察器同步，无需新增同步字段）
        if (this.worldObj.isRemote && this.stance == CombatStance.CHARGING) {
            spawnChargeParticles();
        }

        // 客户端：渲染光环粒子
        if (this.worldObj.isRemote && JGConfigClientSettings.CLIENT_DA8 && (angerLevel >= 400) && (hasAnAura || auraLightning || hasAGodAura)) {
            // 限制粒子数量
            int particleCount = Math.min(5, JGConfigClientSettings.get_da1());
            for (int k = 0; k < particleCount; k++) {
                double y20 = 0.30000001192092896D;
                double x21 = 0.019999999552965164D;
                double x22 = 0.009999999776482582D;
                double y21 = 0.8999999761581421D;
                double random0 =0.800000011920929D;
                double random01 =0.029999999329447746D;
                double random02 =0.05000000074505806D;
                Entity pl = this;
                float red = auraRed;float green = auraGreen;float blue = auraBlue;
                float red2 = auraRed2;float green2 = auraGreen2;float blue2 = auraBlue2;
                float life = 0.8F * pl.height;
                float extra_scale = 1.0F + (pl.height > 2.1F ? pl.height / 2.0F : 0.0F) / 5.0F;
                double x = (Math.random() - 0.5D) * (width * 1.2F);
                double y = Math.random() * (this.height * 1.4F) - this.height / 2.0F - y20;
                double z = (Math.random() - 0.5D) * (width * 1.2F);
                double motx = Math.random() * x21 - x22;
                double moty = (Math.random() * y21 + y21) * (life * extra_scale * 0.07D);
                double motz = Math.random() * x21 - x22;
                for (int i = 0; i < 5; i++) {
                    x = (Math.random() - 0.5D) * (width * 1.2F);
                    y = Math.random() * (this.height * 1.4F) - this.height / 2.0F - y20;
                    z = (Math.random() - 0.5D) * (width * 1.2F);
                    motx = Math.random() * x21 - x22;
                    moty = (Math.random() * y21 + y21) * (life * extra_scale * 0.07D);
                    motz = Math.random() * x21 - x22;
                    if (hasAnAura) {
                        Entity entity = new EntityCusPar("jinryuumodscore:bens_particles.png", pl.worldObj, 0.2F, 0.2F, pl.posX, pl.posY
                            + ((pl instanceof EntityPlayerSP) ? -1.6F : 0.0F), pl.posZ, x, y, z, motx, moty, motz, 0.0F, (int) (Math.random() * 3.0D) + 32, 8, 3,
                            32, false, 0.0F, false, 0.0F, 1, "", (int) (30.0F * life * 0.5F), 2,
                            ((float) (Math.random() * random01) + 0.03F) * life * extra_scale, ((float) (Math.random() * x22) + 0.02F) * life * extra_scale,
                            0.2F * life * extra_scale, 0, red, green, blue, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2, 0.0F,
                            0.0F, 0.4F, 0.45F, 0.08F, false, -1, true, pl);
                        pl.worldObj.spawnEntityInWorld(entity);
                        Entity entity2 = new EntityCusPar("jinryuudragonbc:bens_particles.png", pl.worldObj, 0.2F, 0.2F, pl.posX, pl.posY
                            + ((pl instanceof EntityPlayerSP) ? -1.6F : 0.0F), pl.posZ, x, y, z, motx, moty, motz, 0.0F, (int) (Math.random() * 8.0D) + 32, 32, 8,
                            32, false, 0.0F, false, 0.0F, 1, "", (int) (30.0F * life * 0.5F), 2,
                            ((float) (Math.random() * random01) + 0.03F) * life * extra_scale, ((float) (Math.random() * x22) + 0.02F) * life * extra_scale,
                            0.1F * life * extra_scale, 0, red, green, blue, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F,
                            2, 0.0F, 0.0F, 0.4F, 0.45F, 0.08F, false, -1, true, pl);
                        pl.worldObj.spawnEntityInWorld(entity2);
                    }
                }
                if(hasAGodAura) {
                    float out = 1.6F;float in = 1.0F;
                    extra_scale = 0.5F;
                    int dea = 50;
                    for (int gh = 0; gh < 2; gh++) {
                        x = Math.random() * out - out / 2.0F;
                        y = Math.random() * this.height - 0.5D;
                        z = Math.random() * out - out / 2.0F;

                        Entity entity = new EntityCusPar("jinryuumodscore:bens_particles.png", this.worldObj, 0.2F, 0.2F, pl.posX, pl.posY, pl.posZ,
                            x, y, z, 0.0D, Math.random() * random02, 0.0D, 0.0F, (int)(Math.random() * 3.0D) + 8, 8, 3, 32,
                            false, 0.0F, false, 0.0F, 1, "", 50, 2,
                            ((float)(Math.random() * random01) + 0.03F) * life * 0.5F, ((float)(Math.random() * x22) + 0.02F) * life * 0.5F, 0.2F * life * 0.5F, 0,
                            red2, green2, blue2, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 2, 0.0F, 0.0F, 0.4F, 0.45F,
                            0.015F, false, -1, false, pl);

                        x = Math.random() * out - out / 2.0F;
                        y = Math.random() * this.height - 0.5D;
                        z = Math.random() * out - out / 2.0F;
                        entity.worldObj.spawnEntityInWorld(entity);

                        Entity entity2 = new EntityCusPar("jinryuudragonbc:bens_particles.png", this.worldObj, 0.2F, 0.2F, pl.posX, pl.posY, pl.posZ,
                            x, y, z, 0.0D, Math.random() * random02, 0.0D, 0.0F, (int)(Math.random() * 8.0D) + 32, 32, 8, 32,
                            false, 0.0F, false, 0.0F, 1, "", 50, 2,
                            ((float)(Math.random() * random01) + 0.03F) * life * 0.5F, ((float)(Math.random() * x22) + 0.02F) * life * 0.5F, 0.2F * life * 0.5F, 0,
                            red2, green2, blue2, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 2, 0.0F, 0.0F, 0.4F, 0.45F,
                            0.015F, false, -1, false, pl);

                        entity.worldObj.spawnEntityInWorld(entity2);
                    }
                    out *= 1.4F;
                    x = Math.random() * out - out / 2.0F;
                    y = Math.random() * this.height - 0.5D;
                    z = Math.random() * out - out / 2.0F;

                    Entity entity = new EntityCusPar("jinryuumodscore:bens_particles.png", this.worldObj, 0.2F, 0.2F, pl.posX, pl.posY, pl.posZ,
                        x, y, z, 0.0D, Math.random() * random02, 0.0D, 0.0F, (int)(Math.random() * 3.0D) + 8, 8, 3, 32,
                        false, 0.0F, false, 0.0F, 1, "", 50, 2,
                        ((float)(Math.random() * random01) + 0.03F) * life * 0.5F, ((float)(Math.random() * x22) + 0.02F) * life * 0.5F, 0.2F * life * 0.5F, 0,
                        red, green, blue, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 2, 0.0F, 0.0F, 0.4F, 0.45F,
                        0.015F, false, -1, false, pl);

                    x = Math.random() * out - out / 2.0F;
                    y = Math.random() * this.height - 0.5D;
                    z = Math.random() * out - out / 2.0F;
                    entity.worldObj.spawnEntityInWorld(entity);

                    Entity entity2 = new EntityCusPar("jinryuudragonbc:bens_particles.png", this.worldObj, 0.2F, 0.2F, pl.posX, pl.posY, pl.posZ,
                        x, y, z, 0.0D, Math.random() * random02, 0.0D, 0.0F, (int)(Math.random() * 8.0D) + 32, 32, 8, 32,
                        false, 0.0F, false, 0.0F, 1, "", 50, 2,
                        ((float)(Math.random() * random01) + 0.03F) * life * 0.5F, ((float)(Math.random() * x22) + 0.02F) * life * 0.5F, 0.2F * life * 0.5F, 0,
                        red, green, blue, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 2, 0.0F, 0.0F, 0.4F, 0.45F,
                        0.015F, false, -1, false, pl);
                    entity2.worldObj.spawnEntityInWorld(entity2);
                }

                if(auraLightning && lightningCount == 1) {
                    Entity entity3 = new EntityCusPar(ModVars.MOD_ID + ":textures/effect/lightning.png", pl.worldObj, 0.2F, 0.2F, pl.posX,
                        pl.posY + ((pl instanceof EntityPlayerSP) ? -1.6F : 0.0F), pl.posZ, x, y, z, motx, moty, motz, 0.0F, (int) (Math.random() * 8.0D) + 32,
                        32, 8, 32, false, 0.0F, false, 0.0F, 1, "", (int) (30.0F * life * 0.5F), 2,
                        ((float) (Math.random() * random01) + 0.03F) * life * extra_scale, ((float) (Math.random() * x22) + 0.02F) * life * extra_scale, 0.1F
                        * life * extra_scale, 0, 255.0F, 255.0F, 255.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2, 0.0F, 0.0F, 0.4F, 0.45F, 0.08F, false, -1, true, pl);

                    pl.worldObj.spawnEntityInWorld(entity3);

                    if (pl.ticksExisted % 25 == this.rand.nextInt(25) || pl.ticksExisted % 70 == 1) {
                        Main.network.sendToServer(new MessageSendEntityToSpark(this.getEntityId()));
                    }

                    lightningCount = 0;
                }
                else
                {
                    lightningCount++;
                }
            }
        }

        // 服务端：瞬移音效检测 + 气功开路的延迟破坏
        if (!this.worldObj.isRemote) {
            // 位置突变 = 瞬移（DBC 的 addAAiTeleport、CNPC+ 传送、本模组 teleportToTarget 全都覆盖）
            if (!this.lastSeenInit) {
                this.lastSeenInit = true;
            } else {
                double jumpX = this.posX - this.lastSeenX;
                double jumpY = this.posY - this.lastSeenY;
                double jumpZ = this.posZ - this.lastSeenZ;
                if (jumpX * jumpX + jumpY * jumpY + jumpZ * jumpZ > 16.0D) { // > 4 格 = 瞬移
                    this.worldObj.playSoundAtEntity(this, "jinryuudragonbc:DBC3.teleport", 1.0F, 1.0F);
                }
            }
            this.lastSeenX = this.posX;
            this.lastSeenY = this.posY;
            this.lastSeenZ = this.posZ;

            // 气功已经打出去：延迟几 tick 再把挡路的方块打掉
            if (this.pendingBreakTicks > 0 && --this.pendingBreakTicks <= 0) {
                this.breakCeilingLayer(this.pendingBreakX, this.pendingBreakY, this.pendingBreakZ);
            }
        }

        // 服务端：处理瞬移冷却、仇恨清理
        if (!this.worldObj.isRemote) {
            // 1. 瞬移冷却倒计时
            if (teleportCooldown > 0) {
                teleportCooldown--;
            }

            // 2. 条件1：远程攻击触发瞬移（反风筝）
            if (outOfRangeHits >= TELEPORT_TRIGGER_HITS && this.getAttackTarget() != null) {
                EntityLivingBase target = this.getAttackTarget();
                if (!(target instanceof EntityPlayer && ((EntityPlayer) target).capabilities.isCreativeMode)) {
                    double distSq = this.getDistanceSqToEntity(target);
                    // 只有超远距离（>24格）或完全看不见目标时才瞬移，
                    // 中距离被打由战斗 AI 用气功反击，不再强行贴脸
                    if (canTeleport && (distSq > 576.0D || !this.canEntityBeSeen(target))) {
                        teleportToTarget();
                        outOfRangeHits = 0; // 重置远程攻击计数
                    }
                }
            }

            // 3. 条件2：每15秒强制瞬移
            if (teleportCooldown <= 0 && this.getAttackTarget() != null) {
                EntityLivingBase target = this.getAttackTarget();
                if (!(target instanceof EntityPlayer && ((EntityPlayer) target).capabilities.isCreativeMode)) {
                    double distSq = this.getDistanceSqToEntity(target);
                    // 只有距离超过32格才允许强制瞬移，避免打断中距离战斗节奏
                    if (canTeleport && distSq > 1024.0D) {
                        teleportToTarget();
                    }
                }
                teleportCooldown = 300; // 重置冷却
            }

            // 4. 清理仇恨表（防止内存泄漏）
            if (this.ticksExisted % 100 == 0) {
                hateMap.entrySet().removeIf(entry ->
                    entry.getKey() == null ||
                        entry.getKey().isDead ||
                        this.getDistanceSqToEntity(entry.getKey()) > 100.0D
                );
            }

            // 5. 生成者检测与验证
            final double SPAWNER_SEARCH_RADIUS = DBCConfig.mdal;
            handleSpawnerDetection(SPAWNER_SEARCH_RADIUS);
            validateSpawnerPresence(SPAWNER_SEARCH_RADIUS);

            // 6. 服务端标记（客户端的目标同步在 onUpdate 的客户端分支里做，
            // 这里处于 !isRemote 分支，原来的 isRemote 判断是永远不会执行的死代码）
            if (!this.updtd) {
                this.updtd = true;
            }
        }
    }

    private void handleGroundTracking() {
        EntityLivingBase target = this.getAttackTarget();
        if (target == null) return;

        if (target instanceof EntityPlayer && ((EntityPlayer) target).capabilities.isCreativeMode) {
            return;
        }

        double dx = target.posX - this.posX;
        double dy = target.posY - this.posY;
        double dz = target.posZ - this.posZ;
        double horizontalDist = Math.sqrt(dx * dx + dz * dz);
        double totalDist = Math.sqrt(dx * dx + dy * dy + dz * dz);

        if (totalDist < 2.5D) return;

        // ========== 深坑检测与飞行脱困 ==========
        boolean isInDeepPit = (dy > 2.0D); // 目标在上方超过2格
        boolean isStuckHorizontally = (Math.abs(this.motionX) < 0.05D && Math.abs(this.motionZ) < 0.05D);

        if (isInDeepPit && this.onGround && isStuckHorizontally) {
            this.flightEscapeTicks = 10; // 激活持续脱困
        }

        // ========== 持续飞行脱困逻辑 ==========
        if (this.flightEscapeTicks > 0) {
            this.flightEscapeTicks--;
            this.motionY = 0.4D; // 持续上升力
            this.onGround = false; // 强制脱离地面状态
            this.isAirBorne = true;

            // 同时给予水平推力，防止卡在角落
            if (horizontalDist > 0.1D) {
                this.motionX = (dx / horizontalDist) * 0.3D;
                this.motionZ = (dz / horizontalDist) * 0.3D;
            }
            return; // 跳过其他移动逻辑
        }

        // ========== 智能障碍检测与应对 ==========
        if (horizontalDist > 0.1D && this.onGround) {
            // 检测前方是否有障碍
            if (hasObstacleAhead(dx, dz, horizontalDist)) {
                // 尝试跳跃越过1格高障碍
                if (canJumpOverObstacle(dx, dz, horizontalDist)) {
                    this.motionY = 0.4D; // 跳跃
                    this.isAirBorne = true;
                } else {
                    // 如果无法跳跃，尝试侧移绕过
                    tryToMoveAround(dx, dz, horizontalDist);
                }
            } else {
                // 没有障碍，正常移动
                moveTowardTarget(dx, dz, horizontalDist);
            }
        } else if (horizontalDist > 0.1D) {
            // 空中或非地面状态，继续朝目标移动
            moveTowardTarget(dx, dz, horizontalDist);
        }

        this.fallDistance = 0.0F; // 防摔伤
    }

    // 检测前方是否有障碍
    private boolean hasObstacleAhead(double dx, double dz, double dist) {
        double lookX = dx / dist;
        double lookZ = dz / dist;

        // 检测前方1格范围内的障碍
        double probeX = this.posX + lookX * 0.8D;
        double probeZ = this.posZ + lookZ * 0.8D;

        int probeY = MathHelper.floor_double(this.posY);
        int headY = MathHelper.floor_double(this.posY + this.height);

        // 检查路径上是否有阻挡方块
        for (int y = probeY; y <= headY; y++) {
            if (!this.worldObj.getBlock(MathHelper.floor_double(probeX), y, MathHelper.floor_double(probeZ)).getMaterial().isReplaceable()) {
                return true; // 发现障碍
            }
        }
        return false;
    }

    // 检查是否可以跳跃越过障碍
    private boolean canJumpOverObstacle(double dx, double dz, double dist) {
        double lookX = dx / dist;
        double lookZ = dz / dist;

        double probeX = this.posX + lookX * 0.8D;
        double probeZ = this.posZ + lookZ * 0.8D;

        int currentY = MathHelper.floor_double(this.posY - 0.2D); // 当前脚下
        int frontY = MathHelper.floor_double(this.posY + 0.8D); // 前方头顶
        int frontHeadY = MathHelper.floor_double(this.posY + this.height + 0.2D); // 前方头顶

        // 检查前方是否是1格台阶（脚下固体，头顶空气）
        Block footBlock = this.worldObj.getBlock(MathHelper.floor_double(probeX), currentY, MathHelper.floor_double(probeZ));
        Block headBlock = this.worldObj.getBlock(MathHelper.floor_double(probeX), frontHeadY, MathHelper.floor_double(probeZ));

        return footBlock.getMaterial().isSolid() && headBlock.getMaterial().isReplaceable();
    }

    // 尝试绕过障碍
    private void tryToMoveAround(double dx, double dz, double dist) {
        // 尝试向左或向右移动绕过障碍
        double lookX = dx / dist;
        double lookZ = dz / dist;

        // 计算垂直于目标方向的向量（左转90度）
        double sideX = -lookZ;
        double sideZ = lookX;

        // 检查左侧是否有路径
        if (canMoveTo(this.posX + sideX * 1.0D, this.posZ + sideZ * 1.0D)) {
            this.motionX = sideX * 0.3D;
            this.motionZ = sideZ * 0.3D;
        }
        // 检查右侧是否有路径
        else if (canMoveTo(this.posX - sideX * 1.0D, this.posZ - sideZ * 1.0D)) {
            this.motionX = -sideX * 0.3D;
            this.motionZ = -sideZ * 0.3D;
        }
        // 如果左右都不可行，尝试跳跃
        else {
            this.motionY = 0.4D;
            this.isAirBorne = true;
        }
    }

    // 检查指定位置是否可以移动
    private boolean canMoveTo(double x, double z) {
        int checkY = MathHelper.floor_double(this.posY - 0.2D);
        int headY = MathHelper.floor_double(this.posY + this.height);

        // 检查路径上是否都是可通行方块
        for (int y = checkY; y <= headY; y++) {
            if (!this.worldObj.getBlock(MathHelper.floor_double(x), y, MathHelper.floor_double(z)).getMaterial().isReplaceable()) {
                return false;
            }
        }
        return true;
    }

    // 朝目标移动
    private void moveTowardTarget(double dx, double dz, double dist) {
        // ======= 动态速度计算：距离越远速度越快 =======
        double baseSpeed = 0.35D; // 基础速度
        double distanceFactor = Math.min(1.0D, dist * 0.02D); // 距离系数
        double totalSpeed = baseSpeed + distanceFactor; // 总速度

        // ======= 加速系数 =======
        double accel = 0.12D + Math.min(0.6D, dist * 0.015D);
        double maxSpeed = totalSpeed * 2.0D;

        // ======= 三维单位向量（只取XZ方向）=======
        Vec3 vecToTarget = Vec3.createVectorHelper(dx, 0, dz).normalize(); // 忽略Y轴

        // ======= 只对XZ轴施加运动 =======
        this.motionX += vecToTarget.xCoord * accel;
        this.motionZ += vecToTarget.zCoord * accel;

        // ======= 限制最大速度（只限制XZ平面）=======
        double totalSpeedSq = this.motionX * this.motionX + this.motionZ * this.motionZ;
        if (totalSpeedSq > maxSpeed * maxSpeed) {
            double scale = maxSpeed / Math.sqrt(totalSpeedSq);
            this.motionX *= scale;
            this.motionZ *= scale;
        }
    }




    public double getDistanceSqToEntity(Entity entity) {
        double dx = this.posX - entity.posX;
        double dy = this.posY - entity.posY;
        double dz = this.posZ - entity.posZ;
        return dx * dx + dy * dy + dz * dz;
    }


    private boolean shouldEntityFly(EntityLivingBase target) {
        if (target == null) {
            return false;
        }
        // 检查创造模式
        if (target instanceof EntityPlayer player) {
            if (player.capabilities.isCreativeMode) {
                return false;
            }
        }

        // 目标明显离地（飞行/悬浮中）：需要飞
        double targetGroundY = this.worldObj.getTopSolidOrLiquidBlock(
            MathHelper.floor_double(target.posX), MathHelper.floor_double(target.posZ));
        if (target.posY - targetGroundY > 3.0D) {
            return true;
        }

        // 目标明显高于自身（高台/深坑对面，走不上去）：需要飞
        double dy = target.posY - this.posY;
        if (dy > 3.0D) {
            return true;
        }

        // 滞空缓冲：已经在飞且目标没有明显低于自身时保持飞行，
        // 避免在走/飞两种模式间高频抖动；目标在下方时返回 false，
        // 让地面追踪接管，靠重力自然落地后恢复行走
        if (this.isFlying) {
            double selfGroundY = this.worldObj.getTopSolidOrLiquidBlock(
                MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posZ));
            double selfOffGround = this.posY - selfGroundY;
            return selfOffGround > Math.ceil(this.height) && dy > -1.0D;
        }
        return false;
    }

    // 瞬移到目标位置
    private void teleportToTarget() {
        EntityLivingBase target = this.getAttackTarget();
        if (target == null || worldObj.isRemote) return;
        if (target instanceof EntityPlayer && ((EntityPlayer) target).capabilities.isCreativeMode) {
            return;
        }
        // 音效统一由 onLivingUpdate 里的"位置突变检测"播放（这条路径只是其中一种，
        // 走 DBC 父类 addAAiTeleport() 的瞬移原先完全没有声音）。
        // 瞬移追上来时说一句（走嘲讽系统：15 秒冷却 + 正派过滤 + 不连着重样）
        if (target instanceof EntityPlayer) {
            this.maybeTaunt((EntityPlayer) target, TauntKind.TELEPORT);
        }

        Vec3 lookVec = target.getLookVec();
        double teleportDistance = 2.0;

        double newX = target.posX - lookVec.xCoord * teleportDistance;
        double newZ = target.posZ - lookVec.zCoord * teleportDistance;

        double targetTopY = target.boundingBox.maxY;

        setPositionAndUpdate(newX, targetTopY, newZ);

        attackCounter = 0;
        teleportCooldown = 300; // 统一重置冷却
    }

    // 辅助方法分解
    private void handleSpawnerDetection(double radius) {
        if (this.spwner == null && radius > 0) {
            AxisAlignedBB searchArea = createBoundingBox(radius);
            List<EntityPlayer> nearbyPlayers = this.worldObj.getEntitiesWithinAABB(EntityPlayer.class, searchArea);

            if (!nearbyPlayers.isEmpty()) {
                // 允许创造模式玩家作为生成者（仅用于存在验证，AI仍忽略其战斗）
                this.spwner = nearbyPlayers.get(0); // 直接取第一个，不管模式
            }
        }
    }

    private void validateSpawnerPresence(double radius) {
        if (this.spwner != null && radius > 0) {
            AxisAlignedBB checkArea = createBoundingBox(radius);
            List<EntityPlayer> nearbyPlayers = this.worldObj.getEntitiesWithinAABB(EntityPlayer.class, checkArea);

            int validSpawnerCount = countValidSpawners(nearbyPlayers);

            if (validSpawnerCount == 0) {
                if (--this.noSpwnr <= 0) {
                    setDead();
                }
            } else if (this.noSpwnr != DBCConfig.mdat) {
                this.noSpwnr = DBCConfig.mdat;
            }
        } else if (!this.worldObj.isRemote && this.spwner == null) {
            setDead();
        }
    }

    private int countValidSpawners(List<EntityPlayer> players) {
        // 不再检查 isCreativeMode，所有玩家都算作有效的生成者
        // 这样即使在创造模式下，实体也能保持存在
        return players.size();
    }

    private void handleClientUpdates(int updateInterval) {
        if (++this.rang > updateInterval) {
            this.rang = 0;
            int entityId = updateDataInt(23);
            // 数据观察器里的目标 ID 可能指向非生物实体，必须先做类型检查再转型
            net.minecraft.entity.Entity dataTarget =
                (entityId > 0) ? this.worldObj.getEntityByID(entityId) : null;
            EntityLivingBase target = (dataTarget instanceof EntityLivingBase) ? (EntityLivingBase) dataTarget : null;
            // 检查目标是否为创造模式玩家
            if (target instanceof EntityPlayer && ((EntityPlayer) target).capabilities.isCreativeMode) {
                target = null;
            }
            this.setAttackTarget(target);
        }
    }

    private void handleTargetTracking(double chaseThreshold, double snapThreshold) {
        EntityLivingBase target = this.getAttackTarget();
        // 如果目标是玩家且处于创造模式，则直接返回，不启用飞行 AI
        if (target instanceof EntityPlayer player) {
            if (player.capabilities.isCreativeMode) {
                return;
            }
        }

        if (target != null) {
            double dx = target.posX - this.posX;
            double dy = target.posY - this.posY;
            double dz = target.posZ - this.posZ;
            double distanceSq = dx * dx + dy * dy + dz * dz;
            double distance = Math.sqrt(distanceSq);

            // 已在吸附距离内：渐进刹车，防止 overshoot 振荡
            if (distance < snapThreshold) {
                this.motionX *= 0.7D;
                this.motionY *= 0.7D;
                this.motionZ *= 0.7D;
                this.fallDistance = 0.0F;
                return;
            }

            // 接近目标时加速度递减，远距离时全速
            double approachFactor = Math.min(1.0D, (distance - snapThreshold) / (chaseThreshold - snapThreshold));
            double baseSpeed = 0.45D;
            double distanceFactor = Math.min(1.0D, distance * 0.02D);
            double totalSpeed = (baseSpeed + distanceFactor) * approachFactor;

            double accel = (0.12D + Math.min(0.6D, distance * 0.015D)) * approachFactor;
            double maxSpeed = totalSpeed * 2.0D;

            // ======= 三维单位向量 =======
            Vec3 vecToTarget = Vec3.createVectorHelper(dx, dy, dz).normalize();

            // ======= 直接施加运动 =======
            this.motionX += vecToTarget.xCoord * accel;
            this.motionY += vecToTarget.yCoord * accel;
            this.motionZ += vecToTarget.zCoord * accel;

            // ======= 限制最大速度 =======
            double totalSpeedSq = this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ;
            if (totalSpeedSq > maxSpeed * maxSpeed) {
                double scale = maxSpeed / Math.sqrt(totalSpeedSq);
                this.motionX *= scale;
                this.motionY *= scale;
                this.motionZ *= scale;
            }

            this.fallDistance = 0.0F; // 防止摔落伤害
        }
    }

    private void handleOldFlight() {
        EntityLivingBase target = this.getAttackTarget();
        if (target != null) {
            if (target.posY - 4.0D > this.posY) {
                this.motionY += 0.1D;
            } else {
                // 平滑逼近目标高度，避免瞬移吸附导致振荡
                double desiredY = target.posY - 1.6D;
                double dy = desiredY - this.posY;
                this.motionY += dy * 0.1D;
                // 已非常接近：阻尼减速
                if (Math.abs(dy) < 0.1D) {
                    this.motionY *= 0.8D;
                }
                this.fallDistance = 0.0F;
            }
        }
    }

    // ==================== 战斗状态机 ====================

    /** 服务端：根据与目标的距离和缠斗时间切换战斗状态 */
    private void updateCombatStance(EntityLivingBase target) {
        double dist = Math.sqrt(this.getDistanceSqToEntity(target));
        this.stanceTicks++;

        switch (this.stance) {
            case CHARGING:
                // 蓄力中不参与常规状态切换；蓄力结束由开火逻辑切回环绕/近战
                if (this.chargeTicks <= 0) {
                    setStance(dist <= meleeRange() ? CombatStance.MELEE : CombatStance.ORBIT);
                }
                break;
            case DISENGAGE:
                if (--this.disengageTicks <= 0) {
                    setStance(CombatStance.ORBIT);
                }
                break;
            case MELEE:
                if (dist > meleeRange() + 2.0D) {
                    setStance(CombatStance.ORBIT); // 目标拉开了距离
                } else if (this.stanceTicks > 60 && this.rand.nextInt(disengageDivisor()) == 0) {
                    startDisengage(target); // 近战缠斗几秒后概率撤离（性格决定频率，坦克几乎不撤）
                }
                break;
            case ORBIT:
                if (dist <= meleeRange()) {
                    setStance(CombatStance.MELEE); // 目标贴上来，转入近战
                } else if (dist > orbitMax()) {
                    setStance(CombatStance.APPROACH);
                } else if (this.stanceTicks > 40 && this.rand.nextInt(80) == 0) {
                    setStance(CombatStance.APPROACH); // 环绕一段时间后主动突进
                }
                break;
            case APPROACH:
            default:
                if (dist <= meleeRange()) {
                    setStance(CombatStance.MELEE);
                } else if (dist <= orbitMax()) {
                    setStance(CombatStance.ORBIT);
                }
                break;
        }
    }

    private void setStance(CombatStance newStance) {
        if (this.stance != newStance) {
            this.stance = newStance;
            this.stanceTicks = 0;
            if (newStance == CombatStance.ORBIT && this.rand.nextInt(10) == 0) {
                this.orbitDir = -this.orbitDir;
            }
            this.dataWatcher.updateObject(DATAWATCHER_STANCE, (byte) newStance.ordinal());
        }
    }

    /** 撤离：向后上方快速冲刺，脱离近战 */
    private void startDisengage(EntityLivingBase target) {
        this.stance = CombatStance.DISENGAGE;
        this.stanceTicks = 0;
        this.disengageTicks = 12;
        this.dataWatcher.updateObject(DATAWATCHER_STANCE, (byte) CombatStance.DISENGAGE.ordinal());

        double dx = this.posX - target.posX;
        double dz = this.posZ - target.posZ;
        double h = Math.hypot(dx, dz);
        if (h > 0.01D) {
            this.motionX = dx / h * 1.1D;
            this.motionZ = dz / h * 1.1D;
        }
        this.motionY = 0.5D;
        this.isAirBorne = true;
    }

    /** 按当前战斗状态执行移动 */
    private void handleCombatMovement(EntityLivingBase target, boolean shouldFly) {
        this.fallDistance = 0.0F;

        // 嘲讽计时（只有自大/烦躁/初见时才会说话）
        if (this.tauntCooldown > 0) {
            this.tauntCooldown--;
        }

        // 初见台词：属性碾压时看到玩家，1 秒后丢一句"你是哪来的蝼蚁？"
        if (this.encounterTicks > 0 && --this.encounterTicks == 0
            && this.mentality == Mentality.CONTEMPT && target instanceof EntityPlayer) {
            this.maybeTaunt((EntityPlayer) target, TauntKind.ENCOUNTER);
        }

        // 玩家逃跑：也要嘲讽（"想跑？"）—— 检测玩家速度在远离方向上的分量
        if (target instanceof EntityPlayer && !this.worldObj.isRemote) {
            EntityPlayer runner = (EntityPlayer) target;
            double rdx = runner.posX - this.posX;
            double rdz = runner.posZ - this.posZ;
            double rdist = Math.hypot(rdx, rdz);
            if (rdist > 0.01D) {
                // >0 = 正在跑开（飞行、瞬移拉开同理）
                double away = (runner.motionX * rdx + runner.motionZ * rdz) / rdist;
                if (rdist > 6.0D && away > 0.12D) {
                    this.fleeTicks = 40; // 记住"他正在逃"2 秒
                    // 距离分档：16 格 / 32 格各一套台词
                    this.fleeTier = rdist >= 32.0D ? 2 : (rdist >= 16.0D ? 1 : 0);
                } else if (this.fleeTicks > 0) {
                    this.fleeTicks--;
                }
            }
            if (this.fleeTicks > 0
                && (this.mentality == Mentality.CONTEMPT || this.mentality == Mentality.CONFIDENT)) {
                // 只有占优/碾压的一方才会笑话逃跑的人；处于劣势时不嘴硬
                TauntKind fleeKind = this.fleeTier == 2 ? TauntKind.FLEE32
                    : (this.fleeTier == 1 ? TauntKind.FLEE16 : TauntKind.FLEE);
                this.maybeTaunt(runner, fleeKind);
            }
        }

        // 「自大」：绝不主动靠近 —— 玩家一靠近就后退，保持距离悬停 + 嘲讽 + 低频骚扰
        if (this.arrogance == ArroganceStage.DISMISSIVE) {
            this.arrogantMovement(target, shouldFly);
            if (target instanceof EntityPlayer) {
                this.maybeTaunt((EntityPlayer) target, TauntKind.ARROGANT);
            }
            return;
        }

        // 「烦躁」：开始主动攻击，边打边骂
        if (this.arrogance == ArroganceStage.ANNOYED && target instanceof EntityPlayer) {
            this.maybeTaunt((EntityPlayer) target, TauntKind.IMPATIENT);
        }

        // 头顶被方块挡住且玩家在上方 → 用气功开路（否则只能靠瞬移绕上去）
        if (this.tryBreakCeiling(target)) {
            return;
        }

        switch (this.stance) {
            case CHARGING:
                // 蓄力：站定悬停 —— 既是动画，也是"要开火了"的提示
                this.motionX *= 0.7D;
                this.motionZ *= 0.7D;
                if (shouldFly) {
                    double desiredY = target.posY + target.getEyeHeight() + 0.5D;
                    double dy = desiredY - this.posY;
                    this.motionY = this.motionY * 0.6D + Math.max(-0.08D, Math.min(0.08D, dy * 0.1D));
                    this.fallDistance = 0.0F;
                } else {
                    this.motionY *= 0.6D;
                }
                break;
            case ORBIT:
                orbitMovement(target, shouldFly);
                break;
            case DISENGAGE:
                disengageMovement(target);
                break;
            case MELEE:
                if (shouldFly) {
                    flyToward(target.posX, target.posY, target.posZ, 1.0D);
                } else {
                    handleGroundTracking();
                }
                break;
            case APPROACH:
            default:
                if (shouldFly) {
                    flyToward(target.posX, target.posY + 1.0D, target.posZ, 0.85D);
                } else {
                    handleGroundTracking();
                }
                break;
        }
    }

    /** 环绕游走：绕目标切向移动并保持距离带，给气功齐射留出窗口 */
    private void orbitMovement(EntityLivingBase target, boolean flying) {
        double dx = target.posX - this.posX;
        double dz = target.posZ - this.posZ;
        double dist = Math.hypot(dx, dz);
        if (dist < 0.1D) {
            return;
        }
        double nx = dx / dist;
        double nz = dz / dist;

        // 切向方向（绕目标环绕）
        double tangentX = -nz * this.orbitDir;
        double tangentZ = nx * this.orbitDir;

        // 径向修正：保持在距离带中点附近
        double mid = (orbitMin() + orbitMax()) * 0.5D;
        double radial = Math.max(-0.5D, Math.min(0.5D, (dist - mid) * 0.1D));

        double moveX = tangentX * 0.55D + nx * radial;
        double moveZ = tangentZ * 0.55D + nz * radial;

        if (flying) {
            // 高度保持在目标头顶附近
            double desiredY = target.posY + target.getEyeHeight() + 1.0D;
            double moveY = Math.max(-0.35D, Math.min(0.35D, (desiredY - this.posY) * 0.1D));

            Vec3 desired = Vec3.createVectorHelper(moveX, moveY, moveZ).normalize();
            Vec3 steered = steerAroundObstacles(desired);
            if (steered == null) {
                // 四周全堵：刹车悬停
                this.motionX *= 0.7D;
                this.motionY *= 0.7D;
                this.motionZ *= 0.7D;
            } else {
                this.motionX += steered.xCoord * 0.09D;
                this.motionY += steered.yCoord * 0.09D;
                this.motionZ += steered.zCoord * 0.09D;
                capMotion(0.55D);
            }
        } else {
            this.motionX += moveX * 0.07D;
            this.motionZ += moveZ * 0.07D;
            capMotionHorizontal(0.4D);

            // 地面环绕被挡：能跳则跳，不能跳就反向环绕
            double motionDist = Math.hypot(this.motionX, this.motionZ);
            if (this.onGround && motionDist > 0.05D && hasObstacleAhead(this.motionX, this.motionZ, motionDist)) {
                if (canJumpOverObstacle(this.motionX, this.motionZ, motionDist)) {
                    this.motionY = 0.4D;
                    this.isAirBorne = true;
                } else {
                    this.orbitDir = -this.orbitDir;
                }
            }
        }

        // 每隔一段时间随机反转环绕方向
        if (++this.orbitFlipTimer > 140 + this.rand.nextInt(80)) {
            this.orbitFlipTimer = 0;
            this.orbitDir = -this.orbitDir;
        }
    }

    /** 撤离冲刺：远离目标并略微上升 */
    private void disengageMovement(EntityLivingBase target) {
        double dx = this.posX - target.posX;
        double dz = this.posZ - target.posZ;
        double h = Math.hypot(dx, dz);
        if (h < 0.01D) {
            dx = this.rand.nextDouble() - 0.5D;
            dz = this.rand.nextDouble() - 0.5D;
            h = Math.hypot(dx, dz);
        }
        Vec3 away = Vec3.createVectorHelper(dx / h, 0.25D, dz / h).normalize();
        Vec3 steered = steerAroundObstacles(away);
        if (steered != null) {
            this.motionX += steered.xCoord * 0.14D;
            this.motionY += steered.yCoord * 0.10D + 0.02D;
            this.motionZ += steered.zCoord * 0.14D;
        }
        capMotion(1.1D);
    }

    /** 带避障的三维飞行：朝指定坐标巡航，速度恒定，遇障碍自动换向（上/下/左/右） */
    private void flyToward(double tx, double ty, double tz, double speedFactor) {
        double dx = tx - this.posX;
        double dy = ty - (this.posY + this.height * 0.5D);
        double dz = tz - this.posZ;
        double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (dist < 0.5D) {
            this.motionX *= 0.7D;
            this.motionY *= 0.7D;
            this.motionZ *= 0.7D;
            return;
        }

        Vec3 desired = Vec3.createVectorHelper(dx / dist, dy / dist, dz / dist);
        Vec3 steered = steerAroundObstacles(desired);

        if (steered == null) {
            // 所有方向都被堵：减速并尝试向上挤出
            this.motionX *= 0.75D;
            this.motionY = Math.min(this.motionY + 0.06D, 0.3D);
            this.motionZ *= 0.75D;
        } else {
            this.motionX += steered.xCoord * 0.12D;
            this.motionY += steered.yCoord * 0.12D;
            this.motionZ += steered.zCoord * 0.12D;
            capMotion(0.85D * speedFactor);
        }

        // 卡住自救：长时间位置无进展则短暂上推越障
        updateFlightStuckFailsafe(dist);
    }

    /** 飞行卡住检测：每 20 tick 对比一次位置，几乎没动就短暂上推 */
    private void updateFlightStuckFailsafe(double distToGoal) {
        if (this.stuckFlightTicks > 0) {
            this.stuckFlightTicks--;
            this.motionY = Math.min(this.motionY + 0.12D, 0.5D);
            return;
        }
        if (++this.stuckCheckTimer >= 20) {
            this.stuckCheckTimer = 0;
            double movedSq = (this.posX - this.stuckCheckX) * (this.posX - this.stuckCheckX)
                + (this.posY - this.stuckCheckY) * (this.posY - this.stuckCheckY)
                + (this.posZ - this.stuckCheckZ) * (this.posZ - this.stuckCheckZ);
            if (movedSq < 1.0D && distToGoal > 4.0D) {
                this.stuckFlightTicks = 15;
            }
            this.stuckCheckX = this.posX;
            this.stuckCheckY = this.posY;
            this.stuckCheckZ = this.posZ;
        }
    }

    /**
     * 避障转向：先探测期望方向，被挡时从上/下/左/右/对角候选方向中
     * 按「与期望方向一致度 + 略偏好向上」打分，返回最优可行方向；全堵返回 null
     */
    private Vec3 steerAroundObstacles(Vec3 desired) {
        double speed = Math.sqrt(this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ);
        double probe = 1.6D + speed * 2.0D;
        Vec3 origin = Vec3.createVectorHelper(this.posX, this.posY + this.height * 0.5D, this.posZ);

        if (isDirectionClear(origin, desired, probe)) {
            return desired;
        }

        Vec3 side = Vec3.createVectorHelper(-desired.zCoord, 0.0D, desired.xCoord);
        if (side.lengthVector() < 0.01D) {
            side = Vec3.createVectorHelper(1.0D, 0.0D, 0.0D);
        }
        side = side.normalize();

        Vec3[] candidates = new Vec3[] {
            offsetNormalized(desired, 0.0D, 0.9D, 0.0D),
            offsetNormalized(desired, 0.0D, -0.9D, 0.0D),
            offsetNormalized(desired, side.xCoord, 0.0D, side.zCoord),
            offsetNormalized(desired, -side.xCoord, 0.0D, -side.zCoord),
            offsetNormalized(desired, side.xCoord * 0.8D, 0.6D, side.zCoord * 0.8D),
            offsetNormalized(desired, -side.xCoord * 0.8D, 0.6D, -side.zCoord * 0.8D),
            offsetNormalized(desired, side.xCoord * 0.8D, -0.6D, side.zCoord * 0.8D),
            offsetNormalized(desired, -side.xCoord * 0.8D, -0.6D, -side.zCoord * 0.8D),
            Vec3.createVectorHelper(0.0D, 1.0D, 0.0D)
        };

        Vec3 best = null;
        double bestScore = -2.0D;
        for (Vec3 candidate : candidates) {
            if (!isDirectionClear(origin, candidate, probe)) {
                continue;
            }
            double align = candidate.xCoord * desired.xCoord + candidate.yCoord * desired.yCoord + candidate.zCoord * desired.zCoord;
            double score = align + (candidate.yCoord > 0.0D ? 0.1D : 0.0D);
            if (score > bestScore) {
                bestScore = score;
                best = candidate;
            }
        }
        return best;
    }

    /** 基准方向加偏移后的归一化向量 */
    private static Vec3 offsetNormalized(Vec3 base, double offX, double offY, double offZ) {
        Vec3 v = Vec3.createVectorHelper(base.xCoord + offX, base.yCoord + offY, base.zCoord + offZ);
        if (v.lengthVector() < 0.01D) {
            return base;
        }
        return v.normalize();
    }

    /** 检查从身体中心与脚部沿 dir 方向 probe 格内是否没有实心方块 */
    private boolean isDirectionClear(Vec3 origin, Vec3 dir, double probe) {
        Vec3 end = origin.addVector(dir.xCoord * probe, dir.yCoord * probe, dir.zCoord * probe);
        if (this.worldObj.rayTraceBlocks(origin, end) != null) {
            return false;
        }
        Vec3 feetOrigin = Vec3.createVectorHelper(this.posX, this.posY + 0.2D, this.posZ);
        Vec3 feetEnd = feetOrigin.addVector(dir.xCoord * probe, dir.yCoord * probe, dir.zCoord * probe);
        return this.worldObj.rayTraceBlocks(feetOrigin, feetEnd) == null;
    }

    /** 限制三维总速度 */
    private void capMotion(double maxSpeed) {
        double speedSq = this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ;
        if (speedSq > maxSpeed * maxSpeed) {
            double scale = maxSpeed / Math.sqrt(speedSq);
            this.motionX *= scale;
            this.motionY *= scale;
            this.motionZ *= scale;
        }
    }

    /** 只限制水平速度 */
    private void capMotionHorizontal(double maxSpeed) {
        double speedSq = this.motionX * this.motionX + this.motionZ * this.motionZ;
        if (speedSq > maxSpeed * maxSpeed) {
            double scale = maxSpeed / Math.sqrt(speedSq);
            this.motionX *= scale;
            this.motionZ *= scale;
        }
    }

    private AxisAlignedBB createBoundingBox(double radius) {
        return AxisAlignedBB.getBoundingBox(
            this.posX - radius, this.posY - radius, this.posZ - radius,
            this.posX + radius, this.posY + radius, this.posZ + radius
        );
    }

    public void becomeAngryAtAllPlayer() {
        List<EntityPlayer> players = this.worldObj.getEntitiesWithinAABB(EntityPlayer.class,
            this.boundingBox.expand(100, 100, 100));
        for (EntityPlayer p : players) {
            // 跳过创造模式玩家
            if (p.capabilities.isCreativeMode) continue;
            becomeAngryAt(p);
        }
    }

    private void becomeAngryAt(Entity par1Entity) {
        if (par1Entity instanceof EntityLivingBase target) {
            // 跳过创造模式玩家
            if (target instanceof EntityPlayer && ((EntityPlayer) target).capabilities.isCreativeMode) {
                return;
            }
            this.setAttackTarget(target);
            this.angerLevel = (400 + this.rand.nextInt(400));
        }
    }

    // 增加仇恨
    public void addHate(EntityLivingBase entity, int amount) {
        if (entity == null || entity.isDead) return;
        // 跳过创造模式玩家
        if (entity instanceof EntityPlayer && ((EntityPlayer) entity).capabilities.isCreativeMode) {
            return;
        }
        hateMap.put(entity, hateMap.getOrDefault(entity, 0) + amount);
    }

    // 选择仇恨最高的目标
    private void updateTargetFromHate() {
        EntityLivingBase highest = null;
        int maxHate = -1;

        for (Map.Entry<EntityLivingBase, Integer> entry : hateMap.entrySet()) {
            EntityLivingBase e = entry.getKey();
            if (e == null || e.isDead || this.getDistanceToEntity(e) > 40) {
                continue; // 距离太远/死亡的不算
            }
            // 跳过创造模式玩家
            if (e instanceof EntityPlayer && ((EntityPlayer) e).capabilities.isCreativeMode) {
                continue;
            }
            if (entry.getValue() > maxHate) {
                maxHate = entry.getValue();
                highest = e;
            }
        }

        if (highest != null && this.getAttackTarget() != highest) {
            this.setAttackTarget(highest);
        }
    }

    // 当攻击别人时增加仇恨，保证不容易切目标
    @Override
    public boolean attackEntityAsMob(Entity entityIn) {
        boolean result = super.attackEntityAsMob(entityIn);
        if (result && entityIn instanceof EntityLivingBase target) {
            // 跳过创造模式玩家
            if (target instanceof EntityPlayer && ((EntityPlayer) target).capabilities.isCreativeMode) {
                return result;
            }
            addHate(target, 5); // 每次攻击锁定更牢固
        }
        return result;
    }

    // 用于 attackEntityFrom 中保存/恢复非 AGGRESSIVE NPC 的仇恨状态
    private static class SavedAngerState {
        final int angerLevel;
        final Entity entityToAttack;
        SavedAngerState(int angerLevel, Entity entityToAttack) {
            this.angerLevel = angerLevel;
            this.entityToAttack = entityToAttack;
        }
    }
}

