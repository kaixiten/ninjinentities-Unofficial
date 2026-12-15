package hedaox.ninjinentities.command;

import hedaox.ninjinentities.entities.EntityDBCNinjin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.world.World;

/** Live combat diagnostics: /ninjin debug [radius] (default 16, max 64). */
public class CommandNinjin implements ICommand {

    private static final int MAX_RADIUS = 64;
    private static final int MAX_ROWS = 30;
    private final List<String> aliases = new ArrayList<>();

    public CommandNinjin() {
        aliases.add("ninjin");
        aliases.add("nj");
    }

    @Override
    public String getCommandName() {
        return "ninjin";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/ninjin debug [radius]  - show mentality/profile/stance/charge of nearby ninjins";
    }

    @Override
    public List getCommandAliases() {
        return this.aliases;
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (sender == null) return;
        if (args == null || args.length == 0 || !"debug".equalsIgnoreCase(args[0])) {
            sender.addChatMessage(new ChatComponentText("Usage: " + getCommandUsage(sender)));
            return;
        }
        double radius = 16.0D;
        if (args.length >= 2) {
            try {
                radius = Double.parseDouble(args[1]);
            } catch (NumberFormatException e) {
                sender.addChatMessage(new ChatComponentText("Invalid radius: " + args[1]));
                return;
            }
            if (radius <= 0.0D) {
                sender.addChatMessage(new ChatComponentText("Radius must be > 0"));
                return;
            }
            radius = Math.min(MAX_RADIUS, radius);
        }
        World world = sender.getEntityWorld();
        if (world == null) return;
        double cx = sender.getPlayerCoordinates().posX;
        double cy = sender.getPlayerCoordinates().posY;
        double cz = sender.getPlayerCoordinates().posZ;
        AxisAlignedBB box = AxisAlignedBB.getBoundingBox(cx - radius, cy - radius, cz - radius,
            cx + radius, cy + radius, cz + radius);
        List<EntityDBCNinjin> list = world.getEntitiesWithinAABB(EntityDBCNinjin.class, box);
        if (list.isEmpty()) {
            sender.addChatMessage(new ChatComponentText("[ninjin] no ninjin within " + (int) radius + " blocks"));
            return;
        }
        final double[] origin = {cx, cy, cz};
        Collections.sort(list, new Comparator<EntityDBCNinjin>() {
            @Override
            public int compare(EntityDBCNinjin a, EntityDBCNinjin b) {
                return Double.compare(a.getDistanceSq(origin[0], origin[1], origin[2]),
                    b.getDistanceSq(origin[0], origin[1], origin[2]));
            }
        });
        sender.addChatMessage(new ChatComponentText("[ninjin] " + list.size()
            + " entities within " + (int) radius + " blocks (showing up to " + MAX_ROWS + ")"));
        int rows = Math.min(MAX_ROWS, list.size());
        for (int i = 0; i < rows; i++) {
            sender.addChatMessage(new ChatComponentText("  " + list.get(i).getCombatDebugString()));
        }
        if (list.size() > rows) {
            sender.addChatMessage(new ChatComponentText("  ... " + (list.size() - rows) + " more (narrow radius)"));
        }
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return sender != null;
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args) {
        List<String> out = new ArrayList<>();
        if (args != null && args.length == 1 && "debug".startsWith(args[0].toLowerCase())) {
            out.add("debug");
        }
        return out;
    }

    @Override
    public boolean isUsernameIndex(String[] args, int index) {
        return false;
    }

    @Override
    public int compareTo(Object other) {
        if (!(other instanceof ICommand)) return 1;
        return getCommandName().compareTo(((ICommand) other).getCommandName());
    }
}
