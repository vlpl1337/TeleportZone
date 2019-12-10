package me.darkphantom1337.teleportzone;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class Utils {

	private static MainClass plugin;

	@SuppressWarnings("static-access")
	public Utils(MainClass plugin) {
		this.plugin = plugin;
	}

	public static void addMovingToList(UUID id) {
		plugin.moving_players.add(id);
	}

	public static List<UUID> getMovingPlayers() {
		return plugin.moving_players;
	}

	public static void clearData(UUID id) {
		if (plugin.zoneleft.containsKey(id)) {
			plugin.zoneleft.put(id, "NoZone");
		}
		if (plugin.timeleft.containsKey(id)) {
			plugin.timeleft.remove(id);
		}
	}

	public static ItemStack wand() {
		ItemStack stick = new ItemStack(Material.STICK, 1);
		ItemMeta stick_meta = stick.getItemMeta();
		stick_meta.setDisplayName("§dПалка выделения точек");
		stick_meta.setLore(new ArrayList<String>(Arrays
				.asList(new String[] { "§7ЛКМ - выделить первую точку зоны", "§7ПКМ - выделить вторую точку зоны" })));
		stick.setItemMeta(stick_meta);
		return stick;
	}

	@SuppressWarnings("deprecation")
	public static void ActionFromDeathZone(Player p, UUID id) {
		if (plugin.tp.containsKey(id)) {
			if (plugin.tp.get(id) == true) {
				if (plugin.pause.containsKey(id)) {
					if (plugin.pause.get(id) == true) {
						return;
					}
				}
				if (plugin.timetodeath.containsKey(id)) {
					if (plugin.timetodeath.get(id) == 0) {
						p.damage(100);
						return;
					} else {
						plugin.timetodeath.put(id, plugin.timetodeath.get(id) - 1);
						p.setLevel((int) plugin.timetodeath.get(id) / 60);
						return;
					}
				} else {
					plugin.timetodeath.put(id, 1800);
					return;
				}
			}
		}
	}

	public static void ActionFromDefaultZone(UUID id, String name, Integer cooldown, Player p, String[] tpto) {
		if (!plugin.zoneleft.get(id).equals(name)) {
			plugin.zoneleft.put(id, name);
			plugin.timeleft.remove(id);
		}
		if (plugin.timeleft.containsKey(id)) {
			if (tfget(id) == cooldown / 2) {
				p.sendMessage("§l§eДо выхода §c" + cooldown / 2 + " §eсекунд");
			}
			if (tfget(id) == 0) {
				plugin.timeleft.remove(id);
				Location ltpto = new Location(p.getWorld(), pi(tpto[0]), pi(tpto[1]), pi(tpto[2]));
				p.teleport(ltpto);
				if (plugin.tp.containsKey(id)) {
					plugin.tp.remove(id);
				}
				if (plugin.timetodeath.containsKey(id)) {
					plugin.timetodeath.remove(id);
				}
				plugin.leavedeathzone.put(id, true);
				Bukkit.getPlayer(id).setLevel(0);
				return;
			} else {
				tfset(id, -1);
				plugin.zoneleft.put(id, name);
				return;
			}
		} else {
			tfset(id, cooldown);
			p.sendMessage("§l§eДо выхода §c" + cooldown + " §eсекунд");
			return;
		}
	}

	public static void ActionFromStartZone(UUID id, Player p, Integer delay, String world, String[] tp) {
		if (!plugin.indelayed.containsKey(id) || plugin.indelayed.get(id) == false) {
			if (plugin.delaytotpzone.containsKey(id)) {
				if (plugin.delaytotpzone.get(id) == 0) {
					p.teleport(new Location(Bukkit.getWorld(world), pi(tp[0]), pi(tp[1]), pi(tp[2])));
					plugin.timetodeath.put(id, 1800);
					plugin.delaytotpzone.remove(id);
					plugin.instartzone.put(id, false);
					plugin.tp.put(id, true);
					return;
				} else {
					p.sendMessage("§l§eДо телепортирования §c" + plugin.delaytotpzone.get(id) + " §eсекунд");
					plugin.delaytotpzone.put(id, plugin.delaytotpzone.get(id) - 1);
					plugin.instartzone.put(id, true);
					return;
				}
			} else {
				plugin.delaytotpzone.put(id, delay);
				return;
			}
		} else {
			if (plugin.indelayed.get(id) == true) {
			}
		}
	}

	public static void ActionFromNoZone(UUID id, String name) {
		if (plugin.zoneleft.get(id).equals(name)) {
			if (plugin.timeleft.containsKey(id)) {
				plugin.timeleft.remove(id);

			}
			if (plugin.delaytotpzone.containsKey(id)) {
				plugin.delaytotpzone.remove(id);
			}

			plugin.zoneleft.put(id, "NoZone");

		}
	}

	public static void ActionFromPlayerNoOnline(Player p, UUID id) {
		if (!p.isOnline()) {
			plugin.moving_players.remove(id);
			return;
		}
	}

	public static FileConfiguration TeleportZoneFile() {
		return plugin.cfg.getzones();
	}

	public static FileConfiguration StartZoneFile() {
		return plugin.cfg.getStartZoneFile();
	}

	public static void tfset(UUID id, Integer value) {
		if (value == -1)
			plugin.timeleft.put(id, (tfget(id) - 1));
		else
			plugin.timeleft.put(id, value);
	}

	public static Integer tfget(UUID id) {
		return plugin.timeleft.get(id);
	}

	public static Integer pi(String s) {
		return Integer.parseInt(s);
	}

	public static void TwoMinuteTimer(UUID id) {
		if (plugin.leavedeathzone.containsKey(id)) {
			plugin.getLogger().info("Leave DeathZone  conatains ID TRUE TRUE");
			if (plugin.leavedeathzone.get(id) == true) {
				plugin.getLogger().info("Leave DeathZone == TRUE");
				if (plugin.twominute.containsKey(id)) {
					if (plugin.twominute.get(id) == 0) {
						plugin.leavedeathzone.remove(id);
						plugin.indelayed.put(id, false);
						plugin.getLogger().info("REMOVE MAP TWO MINUTE");
						return;
					} else {
						plugin.twominute.put(id, plugin.twominute.get(id) - 1);
						plugin.getLogger().info("Ustanovil igroku " + plugin.twominute.get(id));
						return;
					}
				} else {
					plugin.twominute.put(id, 120);
					plugin.indelayed.put(id, true);
					plugin.getLogger().info("Ustanovil 120 sec");
					return;
				}
			}
		}
	}

	@SuppressWarnings("deprecation")
	public static void startGeneralTask() {
		Bukkit.getScheduler().scheduleAsyncRepeatingTask(plugin, new Runnable() {

			@Override
			public void run() {

				if (!getMovingPlayers().isEmpty()) {
					if (plugin.cfg.getzones().contains("Zone")) {
						ConfigurationSection sec = TeleportZoneFile().getConfigurationSection("Zone");
						List<String> zname = new ArrayList<String>();
						for (String value : sec.getKeys(false)) {
							zname.add(value);
						}
						if (zname.isEmpty() == false) {
							List<String> TeleportZones = new ArrayList<String>();
							String[] p1 = {}, p2 = {}, tpto = {}, sz_p1 = {}, sz_p2 = {}, tp = {};
							String world = "", sz_world = "";
							Cuboid cub = new Cuboid(new Location(null, 1, 1, 11), new Location(null, 1, 1, 1));
							Integer p1x = 0, p1y = 0, p1z = 0, p2x = 0, p2y = 0, p2z = 0, cooldown = 0, sz_p1x = 0,
									sz_p1y = 0, sz_p1z = 0, sz_p2x = 0, sz_p2y = 0, sz_p2z = 0, delay = 0;
							if (StartZoneFile().getBoolean("StartZone.Enabled")) {
								zname.add("StartZone");
								sz_p1 = StartZoneFile().getString("StartZone.First-Point").split(";");
								sz_p2 = StartZoneFile().getString("StartZone.Second-Point").split(";");
								sz_world = StartZoneFile().getString("StartZone.WorldName");
								sz_p1x = pi(sz_p1[0]);
								sz_p1y = pi(sz_p1[1]);
								sz_p1z = pi(sz_p1[2]);
								sz_p2x = pi(sz_p2[0]);
								sz_p2y = pi(sz_p2[1]);
								sz_p2z = pi(sz_p2[2]);
								delay = StartZoneFile().getInt("StartZone.Delay");
								TeleportZones = StartZoneFile().getStringList("StartZone.Teleportation-Points");
								tp = TeleportZones.get((int) (Math.random() * TeleportZones.size())).split(";");
							}
							for (String name : zname) {
								if (!name.equals("StartZone")) {
									p1 = TeleportZoneFile().getString("Zone." + name + ".Point-One").split(";");
									p2 = TeleportZoneFile().getString("Zone." + name + ".Point-Two").split(";");
									tpto = TeleportZoneFile().getString("Zone." + name + ".TpTo").split(";");
									world = TeleportZoneFile().getString("Zone." + name + ".World");
									cooldown = TeleportZoneFile().getInt("Zone." + name + ".Cooldown");
									p1x = pi(p1[0]);
									p1y = pi(p1[1]);
									p1z = pi(p1[2]);
									p2x = pi(p2[0]);
									p2y = pi(p2[1]);
									p2z = pi(p2[2]);
									cub = new Cuboid(new Location(Bukkit.getWorld(world), p1x, p1y, p1z),
											new Location(Bukkit.getWorld(world), p2x, p2y, p2z));
								} else {
									cub = new Cuboid(new Location(Bukkit.getWorld(sz_world), sz_p1x, sz_p1y, sz_p1z),
											new Location(Bukkit.getWorld(sz_world), sz_p2x, sz_p2y, sz_p2z));
								}
								for (UUID id : getMovingPlayers()) {
									Player p = Bukkit.getPlayer(id); /** Просто переменная для игрока **/
									TwoMinuteTimer(id);
									ActionFromPlayerNoOnline(p, id); /** Если игрок не онлайн отменять и удалять **/
									ActionFromDeathZone(p, id); /** Действие с игроком в смертельной зоне **/
									if (cub.contains(p.getLocation())) { /** Проверка в зоне ли игрок **/
										if (!name.equals("StartZone")) { /** Если зона не стартовая **/
											plugin.current_zone.put(id, "Zone");
											ActionFromDefaultZone(id, name, cooldown, p,
													tpto); /** Действие с игроком в обычной зоне **/
										} else { /** Значит зона стартовая **/
											plugin.current_zone.put(id, "StartZone");
											ActionFromStartZone(id, p, delay, sz_world, tp);
											/** Действие с игроком в стартовой зоне **/
										}
									} else { /** Игрок точно не в зоне **/
										plugin.current_zone.put(id, "GlobalZone");
										ActionFromNoZone(id, name); /** Действие с игроком когда он не в зоне **/
									}
								}
							}
						}
					}
				}
			}
		}, 20L, 20L);

	}

}
