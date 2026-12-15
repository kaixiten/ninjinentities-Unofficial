package hedaox.ninjinentities.event;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;

import java.util.List;
import java.util.Random;

public class DodgeSystem {
    public static final Random RANDOM = new Random();
    private final EntityLivingBase entity;

    public int dodge = 0;      // 闪避概率(0-100)
    public int strikeBack = 0; // 反击概率(0-100)

    // 预计算的角度和距离数组
    private static final double[][] DODGE_DIRECTIONS = new double[25][3]; // [direction][x,y,z]

    static {
        int index = 0;

        // 闪避到玩家身后的方向（特殊标记）
        DODGE_DIRECTIONS[index] = new double[]{0.0, 0.0, 1.5}; // 特殊标记

        // 左右闪避方向（相对实体的本地坐标系）
        // 格式: {cosθ, sinθ, distance}

        // 左方向
        DODGE_DIRECTIONS[++index] = new double[]{0.0, -1.0, 1.8};    // 纯左
        DODGE_DIRECTIONS[++index] = new double[]{0.1, -0.95, 1.8};   // 左前
        DODGE_DIRECTIONS[++index] = new double[]{-0.1, -0.95, 1.8};  // 左后

        // 右方向
        DODGE_DIRECTIONS[++index] = new double[]{0.0, 1.0, 1.8};     // 纯右
        DODGE_DIRECTIONS[++index] = new double[]{0.1, 0.95, 1.8};    // 右前
        DODGE_DIRECTIONS[++index] = new double[]{-0.1, 0.95, 1.8};   // 右后

        // 前后方向
        DODGE_DIRECTIONS[++index] = new double[]{-1.0, 0.0, 1.5};    // 纯后
        DODGE_DIRECTIONS[++index] = new double[]{1.0, 0.0, 1.2};     // 纯前

        // 其他随机方向
        for (int i = index + 1; i < 25; i++) {
            double angle = RANDOM.nextDouble() * Math.PI * 2;
            DODGE_DIRECTIONS[i] = new double[]{
                Math.cos(angle),
                Math.sin(angle),
                1.3 + RANDOM.nextDouble() * 0.7
            };
        }
    }

    public DodgeSystem(EntityLivingBase entity) {
        this.entity = entity;
    }

    // 主要闪避方法 - 彻底修复闪避失败时的位移问题
    public boolean tryDodge(Entity attacker) {
        // 前置校验：实体/世界/攻击者都必须有效，死亡或已移除的实体不再闪避
        if (entity == null || entity.worldObj == null || entity.isDead || !entity.isEntityAlive()) {
            return false;
        }
        if (attacker == null || attacker == entity) {
            return false;
        }

        // 配置值可能被改坏，强制限制到 0-100，避免“100% 闪避/反击”
        int dodgeChance = Math.max(0, Math.min(100, dodge));
        if (dodgeChance <= 0) {
            return false;
        }

        // 1. 先检查闪避概率
        if (RANDOM.nextInt(100) >= dodgeChance) {
            return false; // 闪避失败，完全不移动
        }

        // 2. 计算所有可能的位置，但不移动实体
        List<DodgePosition> possiblePositions = calculateAllDodgePositions(attacker);

        // 3. 如果没有安全位置，闪避失败
        if (possiblePositions.isEmpty()) {
            return false; // 没有安全位置，闪避失败
        }

        // 4. 随机选择一个安全位置
        DodgePosition chosenPosition = possiblePositions.get(RANDOM.nextInt(possiblePositions.size()));

        // 5. 直接移动到选定的位置
        entity.setPosition(chosenPosition.x, chosenPosition.y, chosenPosition.z);

        // 6. 播放音效并尝试反击
        playDodgeSound();
        int strikeBackChance = Math.max(0, Math.min(100, strikeBack));
        if (RANDOM.nextInt(100) < strikeBackChance) {
            performCounterAttack(attacker, entity.getMaxHealth() * 0.1);
        }

        return true;
    }

    // 计算所有可能的闪避位置
    private List<DodgePosition> calculateAllDodgePositions(Entity attacker) {
        java.util.ArrayList<DodgePosition> positions = new java.util.ArrayList<>();

        // 尝试计算背后闪避位置
        calculateBehindPosition(attacker, positions);

        // 尝试所有预定义的方向
        for (int i = 1; i < DODGE_DIRECTIONS.length; i++) { // 从1开始，跳过索引0
            calculateDirectionPosition(i, positions);
        }

        // 只保留不会卡进方块/其他实体的位置，避免闪避穿墙
        java.util.ArrayList<DodgePosition> safePositions = new java.util.ArrayList<>();
        for (DodgePosition position : positions) {
            if (isPositionSafe(position)) {
                safePositions.add(position);
            }
        }

        return safePositions;
    }

    /**
     * 检查目标位置是否可以安全站立（不在方块或其他实体内部）。
     */
    private boolean isPositionSafe(DodgePosition position) {
        if (entity == null || entity.worldObj == null || entity.boundingBox == null) {
            return false;
        }
        if (Double.isNaN(position.x) || Double.isNaN(position.y) || Double.isNaN(position.z)) {
            return false;
        }
        if (Math.abs(position.x) > 3.0E7D || Math.abs(position.z) > 3.0E7D) {
            return false; // 拒绝世界边界外的坐标
        }
        AxisAlignedBB target = entity.boundingBox.getOffsetBoundingBox(
            position.x - entity.posX, position.y - entity.posY, position.z - entity.posZ);
        // getCollidingBoundingBoxes 会排除实体自身，返回非空说明目标位置被占用
        return entity.worldObj.getCollidingBoundingBoxes(entity, target).isEmpty();
    }

    // 计算背后闪避位置
    private void calculateBehindPosition(Entity attacker, List<DodgePosition> positions) {
        if (!(attacker instanceof EntityLivingBase)) {
            return;
        }

        EntityLivingBase livingAttacker = (EntityLivingBase) attacker;
        float attackerYaw = livingAttacker.rotationYaw;
        float attackerYawRad = attackerYaw * (float) Math.PI / 180.0F;

        // 玩家背后的方向
        double behindDirX = -MathHelper.cos(attackerYawRad);
        double behindDirZ = -MathHelper.sin(attackerYawRad);

        // 尝试多个距离：1.5格, 1.8格, 2.0格
        for (double distance : new double[]{1.5, 1.8, 2.0}) {
            double targetX = attacker.posX + behindDirX * distance;
            double targetZ = attacker.posZ + behindDirZ * distance;
            double targetY = entity.posY; // 保持当前高度

            positions.add(new DodgePosition(targetX, targetY, targetZ));
        }
    }

    // 计算方向闪避位置
    private void calculateDirectionPosition(int directionIndex, List<DodgePosition> positions) {
        if (directionIndex < 0 || directionIndex >= DODGE_DIRECTIONS.length) {
            return;
        }

        double[] direction = DODGE_DIRECTIONS[directionIndex];
        double localDirX = direction[0];
        double localDirZ = direction[1];
        double distance = direction[2];

        // 使用实体自己的朝向
        float yawRad = entity.rotationYaw * (float) Math.PI / 180.0F;
        float cosYaw = MathHelper.cos(yawRad);
        float sinYaw = MathHelper.sin(yawRad);

        // 转换到世界坐标系
        double worldDirX = localDirX * cosYaw - localDirZ * sinYaw;
        double worldDirZ = localDirX * sinYaw + localDirZ * cosYaw;

        double targetX = entity.posX + worldDirX * distance;
        double targetZ = entity.posZ + worldDirZ * distance;
        double targetY = entity.posY;

        positions.add(new DodgePosition(targetX, targetY, targetZ));
    }

    // 辅助类：存储位置信息
    private static class DodgePosition {
        public final double x, y, z;

        public DodgePosition(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }

    // 执行反击攻击
    public void performCounterAttack(Entity target, double damage) {
        if (target == null || target.isDead || !target.isEntityAlive()) {
            return;
        }
        if (entity == null || entity.worldObj == null) {
            return;
        }
        // 反击伤害必须由服务端裁定，客户端不接受该逻辑，避免假伤害/不同步
        if (entity.worldObj.isRemote) {
            return;
        }
        // 拒绝 NaN/无穷/负数/超大伤害值（防止异常 NBT 数据污染玩家血量）
        if (Double.isNaN(damage) || Double.isInfinite(damage) || damage <= 0.0D || damage > 1.0E7D) {
            return;
        }

        if (target instanceof EntityLivingBase) {
            target.attackEntityFrom(DamageSource.causeMobDamage(entity), (float) damage);
        }

        playCounterSound();
    }

    // 播放闪避音效
    private void playDodgeSound() {
        if (entity == null || entity.worldObj == null) {
            return;
        }
        int soundNum = RANDOM.nextInt(3) + 1;
        entity.worldObj.playSoundAtEntity(entity,
            "jinryuudragoncb:DBC4.dodge" + soundNum,
            1.0F, 1.0F);
    }

    // 播放反击音效
    private void playCounterSound() {
        if (entity == null || entity.worldObj == null) {
            return;
        }
        float pitch = entity.worldObj.rand.nextFloat() * 0.1F + 0.9F;
        entity.worldObj.playSoundAtEntity(entity,
            "jinryuudragonbc:DBC3.force",
            0.5F, pitch);
    }
}
