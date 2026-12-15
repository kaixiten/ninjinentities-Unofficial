package hedaox.ninjinentities.entities;

import JinRyuu.JRMCore.client.config.jrmc.JGConfigClientSettings;
import JinRyuu.JRMCore.entity.EntityCusPar;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityAura extends Entity {
    public final int number_of_lightVerts = 10;

    public long[] lightVert = new long[10];

    private int lightLivingTime;

    public long lightVert2;

    private int Lightcolor;

    private int Lightcolor2;

    private boolean bolLighting;

    private boolean bolLighting2;

    public int rm;

    private Entity mot;

    public int getLightLivingTime() {
        return lightLivingTime;
    }

    private boolean rot = false;

    private int Age;

    private int color;

    private int colorl2;

    private int colorl3;

    private float state;

    private float state2;

    private int crel;

    private float yaw;

    private float pitch;

    private float alpha;

    private String tex;

    private String texl2;

    private String texl3;

    private int speed;

    private boolean inner;

    private int rendpass;

    private boolean bol;

    private boolean bol2;

    private boolean bol3;

    private boolean bol4;

    private boolean bol4a;

    private byte bol6;

    private boolean bol7;

    private boolean bolGODX;

    private boolean bolGODPARTC;

    private boolean bolROTATION;

    public EntityAura(World par1World) {
        super(par1World);
        color = 16777215;
        colorl2 = 16777215;
        colorl3 = -1;
        Lightcolor = 16777215;
        Lightcolor2 = 16777215;
        state = 0.0F;
        state2 = 0.0F;
        crel = 0;
        yaw = 0.0F;
        pitch = 0.0F;
        alpha = 0.1F;
        tex = "aura";
        texl2 = "";
        texl3 = "";
        speed = 20;
        inner = true;
        rendpass = 1;
        bol = false;
        bol2 = false;
        bol3 = false;
        bol4 = false;
        bol4a = false;
        bol6 = -1;
        bol7 = false;
        bolGODX = false;
        bolGODPARTC = false;
        bolROTATION = false;
        bolLighting = false;
        bolLighting2 = false;
        initLightVerts();
    }

    private void initLightVerts() {
        rm = rand.nextInt(10);
        for (int i = 0; i < 10; i++) {
            lightVert[i] = rand.nextLong();
        }
        lightVert2 = rand.nextLong();
        lightLivingTime = rand.nextInt(4);
    }

    public EntityAura(World par1World, Entity dbcCharger, int c, float s, float s2, int cr, boolean b, float a) {
        this(par1World, dbcCharger, c, s, s2, cr, b);
        alpha = a;
    }

    public EntityAura(World par1World, Entity dbcCharger, int c, float s, float s2, int cr, boolean b) {
        this(par1World, dbcCharger, c, s, s2, cr);
        rot = b;
    }

    public EntityAura(World par1World, Entity dbcCharger, int c, float s, float s2, int cr) {
        this(par1World);
        mot = dbcCharger;
        color = c;
        state = s;
        state2 = s2;
        crel = cr;
        Entity entityPlayer = mot;
        if (entityPlayer != null) {
            if (rot) {
                yaw = entityPlayer.rotationYaw;
                pitch = entityPlayer.rotationPitch;
            }
            setPositionAndRotation(entityPlayer.posX, entityPlayer.posY + (((worldObj.isRemote && entityPlayer instanceof EntityPlayer)) ? -1.6F : 0.0F), entityPlayer.posZ, entityPlayer.rotationYaw, entityPlayer.rotationPitch);
        }
    }

    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldRenderInPass(int pass) {
        return (pass == rendpass);
    }

    @SideOnly(Side.CLIENT)
    public float getShadowSize() {
        return 0.0F;
    }

    public boolean getRot() {
        return rot;
    }

    public float getYaw() {
        return yaw;
    }

    public float getPitch() {
        return pitch;
    }

    public int getAge() {
        return Age;
    }

    public float getState() {
        return state;
    }

    public float getState2() {
        return state2;
    }

    public int getCRel() {
        return crel;
    }

    public int getCol() {
        return color;
    }

    public void setCol(int c) {
        color = c;
    }

    public int getColL2() {
        return colorl2;
    }

    public void setColL2(int c) {
        colorl2 = c;
    }

    public int getColL3() {
        return colorl3;
    }

    public void setColL3(int c) {
        colorl3 = c;
    }

    public int getLightCol() {
        return Lightcolor;
    }

    public void setLightCol(int c) {
        Lightcolor = c;
    }

    public int getLightCol2() {
        return Lightcolor2;
    }

    public void setLightCol2(int c) {
        Lightcolor2 = c;
    }

    public float getAlp() {
        return alpha;
    }

    public void setAlp(float f) {
        alpha = f;
    }

    public String getTex() {
        return tex;
    }

    public void setTex(String s) {
        tex = sanitizeTextureName(s, "aura");
    }

    public String getTexL2() {
        return texl2;
    }

    public void setTexL2(String s) {
        texl2 = s;
    }

    public String getTexL3() {
        return texl3;
    }

    public void setTexL3(String s) {
        texl3 = s;
    }

    public int getSpd() {
        return speed;
    }

    public void setSpd(int s) {
        speed = s;
    }

    public boolean getInner() {
        return inner;
    }

    public void setInner(boolean s) {
        inner = s;
    }

    public void setRendPass(int s) {
        rendpass = s;
    }

    public Entity getmot() {
        return mot;
    }

    public void setBol(boolean b) {
        bol = b;
    }

    public void setBol2(boolean b) {
        bol2 = b;
    }

    public void setBol3(boolean b) {
        bol3 = b;
    }

    public void setBol4(boolean b) {
        bol4 = b;
    }

    public void setBol4a(boolean b) {
        bol4a = b;
    }

    public void setBol6(int b) {
        bol6 = (byte)b;
    }

    public void setBol7(boolean b) {
        bol7 = b;
    }

    public void setBolGODX(boolean b) {
        bolGODX = b;
    }

    public void setBolGODPARTC(boolean b) {
        bolGODPARTC = b;
    }

    public void setBolROTATION(boolean b) {
        bolROTATION = b;
    }

    public void setBolLighting(boolean b) {
        bolLighting = b;
    }

    public void setBolLighting2(boolean b) {
        bolLighting2 = b;
    }

    public boolean getBol() {
        return bol;
    }

    public boolean getBol2() {
        return bol2;
    }

    public boolean getBol3() {
        return bol3;
    }

    public boolean getBol4() {
        return bol4;
    }

    public boolean getBol4a() {
        return bol4a;
    }

    public byte getBol6() {
        return bol6;
    }

    public boolean getBol7() {
        return bol7;
    }

    public boolean getBolGODX() {
        return bolGODX;
    }

    public boolean getBolGODPARTC() {
        return bolGODPARTC;
    }

    public boolean getBolROTATION() {
        return bolROTATION;
    }

    public boolean getBolLighting() {
        return bolLighting;
    }

    public boolean getBolLighting2() {
        return bolLighting2;
    }

    public void onUpdate() {
        Entity entityPlayer = mot;
        if (entityPlayer != null) {
            int sneak = entityPlayer.isSneaking() ? 0 : 1;
            if (worldObj.isRemote && JGConfigClientSettings.CLIENT_GR0)
                for (int k = 0; k < JGConfigClientSettings.get_da1(); k++) {
                    if (bolGODPARTC)
                        if (!bol4) {
                            if (ticksExisted % 17 == 0) {
                                float a = alpha, h1 = 1.0F;
                                float spe2 = 1.3F;
                                float h2 = (color >> 16 & 0xFF) / 255.0F;
                                float h3 = (color >> 8 & 0xFF) / 255.0F;
                                float h4 = (color & 0xFF) / 255.0F;
                                float red = h1 * h2 + 0.6F, green = h1 * h3 + 0.6F, blue = h1 * h4 + 0.6F;
                                if (red > 1.0F)
                                    red = 1.0F;
                                if (green > 1.0F)
                                    green = 1.0F;
                                if (blue > 1.0F)
                                    blue = 1.0F;
                                Entity pl = this;
                                double x = Math.random() * spe2 - (spe2 / 2.0F);
                                double y = -0.30000001192092896D;
                                double z = Math.random() * spe2 - (spe2 / 2.0F);
                                EntityCusPar entityCusPar = new EntityCusPar("jinryuudragonbc:bens_particles.png", worldObj, 0.2F, 0.2F, pl.posX, pl.posY, pl.posZ, x, y, z, 0.0D, 0.05D + Math.random() * 0.05000000074505806D, 0.0D, 0.0F, (int)(Math.random() * 8.0D) + 48, 48, 8, 32, false, 0.0F, false, 0.0F, 1, "", 35, 0, 0.003F + (float)(Math.random() * 0.006000000052154064D), 0.0F, 0.0F, 0, red, green, blue, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2, 0.8F, 0.0F, 0.9F, 0.95F, 0.018F, false, -1, true, entityPlayer);
                                entityCusPar.worldObj.spawnEntityInWorld(entityCusPar);
                            }
                        } else if (ticksExisted % 17 == 0) {
                            float a = alpha, h1 = 1.0F;
                            float spe2 = 1.3F;
                            float h2 = (color >> 16 & 0xFF) / 255.0F;
                            float h3 = (color >> 8 & 0xFF) / 255.0F;
                            float h4 = (color & 0xFF) / 255.0F;
                            float red = h1 * h2 + 0.6F, green = h1 * h3 + 0.6F, blue = h1 * h4 + 0.6F;
                            Entity pl = this;
                            double x = Math.random() * spe2 - (spe2 / 2.0F);
                            double y = -0.30000001192092896D;
                            double z = Math.random() * spe2 - (spe2 / 2.0F);
                            EntityCusPar entityCusPar = new EntityCusPar("jinryuudragonbc:bens_particles.png", worldObj, 0.2F, 0.2F, pl.posX, pl.posY, pl.posZ, x, y, z, 0.0D, 0.05D + Math.random() * 0.10000000149011612D, 0.0D, 0.0F, (int)(Math.random() * 8.0D) + 48, 48, 8, 32, false, 0.0F, false, 0.0F, 1, "", 20, 0, 0.003F + (float)(Math.random() * 0.006000000052154064D), 0.0F, 0.0F, 0, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2, 0.8F, 0.0F, 0.9F, 0.95F, 0.05F, false, -1, true, entityPlayer);
                            entityCusPar.worldObj.spawnEntityInWorld(entityCusPar);
                        }
                }
            if (rot) {
                yaw = entityPlayer.rotationYaw;
                pitch = entityPlayer.rotationPitch;
            }
            setPositionAndRotation(entityPlayer.posX, entityPlayer.posY + (((worldObj.isRemote && entityPlayer instanceof EntityPlayer)) ? -1.6F : 0.0F), entityPlayer.posZ, entityPlayer.rotationYaw, entityPlayer.rotationPitch);
            if (getAge() < getLightLivingTime() && ((getState() > 4.0F && getState() < 7.0F) || getBolLighting() || getBolLighting2()) &&
                getAge() == 2)
                entityPlayer.playSound("jinryuudragonbc:1610.spark", 0.0375F, 0.85F + lightLivingTime * 0.05F);
        } else {
            setDead();
        }
        if (Age++ >= speed)
            setDead();
    }

    public boolean getCanSpawnHere() {
        return worldObj.checkNoEntityCollision(boundingBox);
    }

    public void onLivingUpdate() {}

    protected void readEntityFromNBT(NBTTagCompound nbt) {
        if (nbt == null) {
            return;
        }
        color = nbt.getInteger("color");
        colorl2 = nbt.getInteger("colorl2");
        colorl3 = nbt.getInteger("colorl3");
        Lightcolor = nbt.getInteger("Lightcolor");
        Lightcolor2 = nbt.getInteger("Lightcolor2");
        state = nbt.getFloat("state");
        state2 = nbt.getFloat("state2");
        crel = nbt.getInteger("crel");
        alpha = nbt.getFloat("alpha");
        // 存活时间必须是正数，否则光环会立刻消失（或被用来长期占用实体）
        speed = Math.max(1, Math.min(72000, nbt.getInteger("speed")));
        inner = nbt.getBoolean("inner");
        rendpass = nbt.getInteger("rendpass");
        rot = nbt.getBoolean("rot");
        bol = nbt.getBoolean("bol");
        bol2 = nbt.getBoolean("bol2");
        bol3 = nbt.getBoolean("bol3");
        bol4 = nbt.getBoolean("bol4");
        bol4a = nbt.getBoolean("bol4a");
        bol6 = nbt.getByte("bol6");
        bol7 = nbt.getBoolean("bol7");
        bolGODX = nbt.getBoolean("bolGODX");
        bolGODPARTC = nbt.getBoolean("bolGODPARTC");
        bolROTATION = nbt.getBoolean("bolROTATION");
        bolLighting = nbt.getBoolean("bolLighting");
        bolLighting2 = nbt.getBoolean("bolLighting2");
        // 纹理名来自 NBT，必须过滤掉路径穿越/非法字符
        tex = sanitizeTextureName(nbt.getString("tex"), "aura");
        texl2 = sanitizeTextureName(nbt.getString("texl2"), "");
        texl3 = sanitizeTextureName(nbt.getString("texl3"), "");
        if (nbt.hasKey("motId")) {
            mot = worldObj.getEntityByID(nbt.getInteger("motId"));
        }
    }

    protected void writeEntityToNBT(NBTTagCompound nbt) {
        nbt.setInteger("color", color);
        nbt.setInteger("colorl2", colorl2);
        nbt.setInteger("colorl3", colorl3);
        nbt.setInteger("Lightcolor", Lightcolor);
        nbt.setInteger("Lightcolor2", Lightcolor2);
        nbt.setFloat("state", state);
        nbt.setFloat("state2", state2);
        nbt.setInteger("crel", crel);
        nbt.setFloat("alpha", alpha);
        nbt.setInteger("speed", speed);
        nbt.setBoolean("inner", inner);
        nbt.setInteger("rendpass", rendpass);
        nbt.setBoolean("rot", rot);
        nbt.setBoolean("bol", bol);
        nbt.setBoolean("bol2", bol2);
        nbt.setBoolean("bol3", bol3);
        nbt.setBoolean("bol4", bol4);
        nbt.setBoolean("bol4a", bol4a);
        nbt.setByte("bol6", bol6);
        nbt.setBoolean("bol7", bol7);
        nbt.setBoolean("bolGODX", bolGODX);
        nbt.setBoolean("bolGODPARTC", bolGODPARTC);
        nbt.setBoolean("bolROTATION", bolROTATION);
        nbt.setBoolean("bolLighting", bolLighting);
        nbt.setBoolean("bolLighting2", bolLighting2);
        nbt.setString("tex", tex);
        nbt.setString("texl2", texl2);
        nbt.setString("texl3", texl3);
        if (mot != null) {
            nbt.setInteger("motId", mot.getEntityId());
        }
    }

    protected void entityInit() {}

    /** 纹理名最大长度 */
    private static final int MAX_TEXTURE_NAME_LENGTH = 128;
    /** 纹理名白名单：只允许资源路径常用字符 */
    private static final java.util.regex.Pattern SAFE_TEXTURE_NAME =
        java.util.regex.Pattern.compile("[A-Za-z0-9_./\\-:]+");

    /**
     * 过滤来自 NBT 的纹理名，防止 ".." 路径穿越或非法字符被拼进资源路径。
     *
     * @param name     原始纹理名
     * @param fallback 非法时使用的安全默认值
     */
    private static String sanitizeTextureName(String name, String fallback) {
        if (name == null) {
            return fallback;
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty() || trimmed.length() > MAX_TEXTURE_NAME_LENGTH) {
            return fallback;
        }
        if (trimmed.contains("..") || !SAFE_TEXTURE_NAME.matcher(trimmed).matches()) {
            return fallback;
        }
        return trimmed;
    }
}
