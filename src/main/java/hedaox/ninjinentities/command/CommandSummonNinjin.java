package hedaox.ninjinentities.command;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.world.World;

public class CommandSummonNinjin implements ICommand {
  /** 命令所需权限等级（3 = op 等级 3，与原来的行为一致） */
  private static final int REQUIRED_PERMISSION_LEVEL = 3;
  /** 实体名最大长度，避免超长字符串带来的开销 */
  private static final int MAX_ENTITY_NAME_LENGTH = 64;
  /** 同一玩家的命令冷却（tick），防止刷命令刷怪 */
  private static final int COMMAND_COOLDOWN_TICKS = 10;

  private final List<String> aliases;

  private final List<String> listOfAllEntitiesNames = new ArrayList<>();
  /** 本模组已注册实体名白名单，命令只允许生成这些实体 */
  private final Set<String> validEntityNames = new HashSet<>();
  /** 每个玩家的冷却起点（tick），使用玩家自身 ticksExisted 计时，WeakHashMap 避免玩家对象无法回收 */
  private final Map<EntityPlayer, Integer> lastUseTick = new WeakHashMap<>();

  protected String fullEntityName;
  protected Entity summonedEntity;

  public CommandSummonNinjin() {
        aliases = new ArrayList<>();
        aliases.add("summonninjin");
        aliases.add("sumnj");
    for (String entityName : EntityList.stringToClassMapping.keySet()) {
      if (entityName instanceof String && entityName.contains("ninjinentities")) {
                listOfAllEntitiesNames.add(entityName);
                validEntityNames.add(entityName);
            }
        }
    }

  @Override
  public String getCommandName() {
        return "summonninjin";
    }

  @Override
  public String getCommandUsage(ICommandSender p_71518_1_) {
        return "summonninjin <entity name>";
    }

  @Override
  public List getCommandAliases() {
        return this.aliases;
    }

  @Override
  public void processCommand(ICommandSender sender, String[] argString) {
        if (sender == null || argString == null || argString.length == 0 || argString[0] == null) {
            if (sender != null) {
                sender.addChatMessage(new ChatComponentText("Usage: " + getCommandUsage(sender)));
            }
            return;
        }

        World world = sender.getEntityWorld();
        if (world == null) {
            sender.addChatMessage(new ChatComponentText("No world available for the command sender"));
            return;
        }

        // 玩家冷却：避免通过刷命令大量生成实体拖垮服务器
        if (!checkAndUpdateCooldown(sender)) {
            sender.addChatMessage(new ChatComponentText("Please wait before summoning again"));
            return;
        }

        String entityName = argString[0].trim();
        if (entityName.length() == 0 || entityName.length() > MAX_ENTITY_NAME_LENGTH) {
            sender.addChatMessage(new ChatComponentText("Invalid entity name"));
            return;
        }

        // 只允许生成本模组注册的实体，不信任命令参数
        if (!validEntityNames.contains(entityName)) {
            sender.addChatMessage(new ChatComponentText("Entity not found"));
            return;
        }

        summonedEntity = EntityList.createEntityByName(entityName, world);
        if (summonedEntity == null) {
            sender.addChatMessage(new ChatComponentText("Entity not found"));
            return;
        }

        fullEntityName = entityName;
        summonedEntity.setPosition(sender.getPlayerCoordinates().posX, sender.getPlayerCoordinates().posY,
            sender.getPlayerCoordinates().posZ);
        world.spawnEntityInWorld(summonedEntity);
        sender.addChatMessage(new ChatComponentText("Summoning: " + fullEntityName));
    }

  /**
   * 检查并更新发送者冷却。
   *
   * @return true 表示允许执行本次命令
   */
  private boolean checkAndUpdateCooldown(ICommandSender sender) {
        if (!(sender instanceof EntityPlayer)) {
            return true; // 控制台/命令方块不受冷却限制
        }
        EntityPlayer player = (EntityPlayer) sender;
        int now = player.ticksExisted;
        Integer last = lastUseTick.get(player);
        if (last != null && now >= last && now - last < COMMAND_COOLDOWN_TICKS) {
            return false;
        }
        lastUseTick.put(player, now);
        // 命令执行本身不会离开主线程，简单清理已离线玩家即可
        if (lastUseTick.size() > 64) {
            lastUseTick.entrySet().removeIf(entry -> entry.getKey() == null || entry.getKey().isDead);
        }
        return true;
    }

  @Override
  public boolean canCommandSenderUseCommand(ICommandSender sender) {
        if (sender == null) {
            return false;
        }
        // 统一走 ICommandSender 的权限判定，这样控制台/命令方块/RCON 也能正确处理
        return sender.canCommandSenderUseCommand(REQUIRED_PERMISSION_LEVEL, getCommandName());
    }

  @Override
  public List<String> addTabCompletionOptions(ICommandSender sender, String[] strArray) {
        List<String> strListComp = new ArrayList<>();

        if (strArray != null && strArray.length == 1 && strArray[0] != null) {
            String prefix = strArray[0];
            for (String strCom : listOfAllEntitiesNames) {
                if (strCom != null && strCom.startsWith(prefix)) {
                    strListComp.add(strCom);
                }
            }
        }

        return strListComp;
    }

  @Override
  public boolean isUsernameIndex(String[] p_82358_1_, int p_82358_2_) {
        return false;
    }

  @Override
  public int compareTo(Object o) {
        if (!(o instanceof ICommand)) {
            return 1;
        }
        return getCommandName().compareTo(((ICommand) o).getCommandName());
    }
}
