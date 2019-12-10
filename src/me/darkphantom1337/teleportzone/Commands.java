package me.darkphantom1337.teleportzone;

import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Commands implements CommandExecutor {

	private static MainClass plugin;

	@SuppressWarnings("static-access")
	public Commands(MainClass plugin) {
		this.plugin = plugin;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (args.length == 0) {
			sender.sendMessage("§d[TeleportZone] §cКоманда введена неправильно! Используйте /tz help для помощи!");
			return false;
		}
		if (!(sender instanceof Player)) {
			sender.sendMessage("§d[TeleportZone] §cКоманду может использовать только игрок!");
			return false;
		}
		Player p = (Player) sender;
		switch (args[0]) {
		case "help":
			p.sendMessage("§7-------------------§d[TeleportZone HELP]§7-------------------\n"
					+ "§7/tz wand §f- выдаст палку для выделения точек зоны\n"
					+ "§7/tz create <ZoneName> <Cooldown> <TpX> <TpY> <TpZ> §f- создаст зону\n"
					+ "§7/tz help §f- помощь\n" + "§7-------------------§d[TeleportZone HELP]§7-------------------");
			return true;
		case "wand":
			if (p.hasPermission("teleportzone.wand")) {
				p.sendMessage("§d[TeleportZone] §aВам была выдана палка для выделения точек зоны");
				p.getInventory().addItem(Utils.wand());
				return true;
			} else {
				p.sendMessage("§d[TeleportZone] §cУ вас нет прав на использование данной команды!");
				return false;
			}
		case "create":
			if (args.length < 6) {
				sender.sendMessage("§d[TeleportZone] §cКоманда введена неправильно! Используйте /tz help для помощи!");
				return false;
			}
			if (p.hasPermission("teleportzone.create")) {
				if (!plugin.point1.containsKey(p.getUniqueId())) {
					p.sendMessage("§d[TeleportZone] §cВы не установили точку зоны №1");
					return false;
				}
				if (!plugin.point2.containsKey(p.getUniqueId())) {
					p.sendMessage("§d[TeleportZone] §cВы не установили точку зоны №2");
					return false;
				}
				String zname = args[1];
				Integer cooldown = Integer.parseInt(args[2]);
				Double tpx = Double.parseDouble(args[3]);
				Double tpy = Double.parseDouble(args[4]);
				Double tpz = Double.parseDouble(args[5]);
				Location p1 = plugin.point1.get(p.getUniqueId());
				Location p2 = plugin.point2.get(p.getUniqueId());
				plugin.cfg.addZone(zname, p.getWorld().getName(), cooldown, plugin.point1.get(p.getUniqueId()),
						plugin.point2.get(p.getUniqueId()), new Location(p.getWorld(), tpx, tpy, tpz));
				p.sendMessage("§d[TeleportZone] §aВы установили зону в мире §6[" + p.getWorld().getName()
						+ "] §aна координатах §7[" + p1.getBlockX() + " | " + p1.getBlockY() + " | " + p1.getBlockZ()
						+ "]§a -->> §7[" + p2.getBlockX() + " | " + p2.getBlockY() + " | " + p2.getBlockZ() + "]");
				return true;
			} else {
				p.sendMessage("§d[TeleportZone] §cУ вас нет прав на использование данной команды!");
				return false;
			}
		}
		return false;
	}

}
