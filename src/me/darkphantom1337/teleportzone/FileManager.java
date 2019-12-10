package me.darkphantom1337.teleportzone;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class FileManager {

	private static MainClass plugin;

	@SuppressWarnings("static-access")
	public FileManager(MainClass plugin) {
		this.plugin = plugin;
	}

	public FileConfiguration filecfg, cfgstartzone, cfgmsg;
	public File file, filestartzone, filemsg;

	public void setup() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "TeleportZones.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public FileConfiguration getzones() {
		return filecfg;
	}

	public void savezones() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadzones() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public void addZone(String name, String world, Integer cooldown, Location p1, Location p2, Location tpto) {
		getzones().set("Zone." + name + ".Point-One", p1.getBlockX() + ";" + p1.getBlockY() + ";" + p1.getBlockZ());
		getzones().set("Zone." + name + ".Point-Two", p2.getBlockX() + ";" + p2.getBlockY() + ";" + p2.getBlockZ());
		getzones().set("Zone." + name + ".TpTo", tpto.getBlockX() + ";" + tpto.getBlockY() + ";" + tpto.getBlockZ());
		getzones().set("Zone." + name + ".World", world);
		getzones().set("Zone." + name + ".Cooldown", cooldown);
		savezones();
	}

	public void setupStartZoneFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		filestartzone = new File(plugin.getDataFolder(), "StartZone.yml");
		if (!filestartzone.exists()) {
			try {
				filestartzone.createNewFile();
			} catch (IOException localIOException) {
				plugin.getLogger().info("Не удалось создать файл StartZone.yml");
			}
		}
		new YamlConfiguration();
		cfgstartzone = YamlConfiguration.loadConfiguration(filestartzone);
	}

	public FileConfiguration getStartZoneFile() {
		return cfgstartzone;
	}

	public void saveStartZoneFile() {
		try {
			cfgstartzone.save(filestartzone);
		} catch (IOException localIOException) {
			plugin.getLogger().info("Не удалось сохранить файл StartZone.yml");
		}
	}

	public void reloadStartZoneFile() {
		new YamlConfiguration();
		cfgstartzone = YamlConfiguration.loadConfiguration(filestartzone);
	}
	
	public void fillStartZoneFile() {
		getStartZoneFile().set("StartZone.Enabled", false);
		getStartZoneFile().set("StartZone.Delay", 5);
		getStartZoneFile().set("StartZone.TimeToDeath", 30);
		getStartZoneFile().set("StartZone.WorldName", "world");
		getStartZoneFile().set("StartZone.First-Point", "x;y;z");
		getStartZoneFile().set("StartZone.Second-Point", "x;y;z");
		getStartZoneFile().set("StartZone.Teleportation-Points", Arrays.asList(new String[] {"x;y;z","x;y;z","x;y;z","x;y;z","x;y;z",}));
		saveStartZoneFile();
	}
	
	public void setupMsgFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		filemsg = new File(plugin.getDataFolder(), "Messages.yml");
		if (!filemsg.exists()) {
			try {
				filemsg.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		cfgmsg = YamlConfiguration.loadConfiguration(filemsg);
	}

	public FileConfiguration getMsgFile() {
		return cfgmsg;
	}

	public void saveMsgFile() {
		try {
			cfgmsg.save(filemsg);
		} catch (IOException localIOException) {
		}
	}

	public void reloadMsgFile() {
		new YamlConfiguration();
		cfgmsg = YamlConfiguration.loadConfiguration(filemsg);
	}
}
