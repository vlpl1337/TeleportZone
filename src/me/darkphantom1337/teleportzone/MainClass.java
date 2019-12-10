package me.darkphantom1337.teleportzone; 

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;

public class MainClass extends JavaPlugin{
	
	public FileManager cfg;
	public List<UUID> moving_players = new ArrayList<UUID>();
	public Map<UUID,Integer> timeleft = new HashMap<UUID,Integer>();
	public Map<UUID,Boolean> instartzone = new HashMap<UUID,Boolean>();
	public Map<UUID,Boolean> pause = new HashMap<UUID,Boolean>();
	public Map<UUID,String> current_zone = new HashMap<UUID,String>();
	public Map<UUID,Boolean> indelayed = new HashMap<UUID,Boolean>();
	public Map<UUID,Integer> delaytotpzone = new HashMap<UUID,Integer>();
	public Map<UUID,Integer> twominute = new HashMap<UUID,Integer>();
	public Map<UUID,Boolean> leavedeathzone = new HashMap<UUID,Boolean>();
	public Map<UUID,Integer> timetodeath = new HashMap<UUID,Integer>();
	public Map<UUID,Boolean> tp = new HashMap<UUID,Boolean>();
	public Map<UUID,String> zoneleft = new HashMap<UUID,String>();
	public Map<UUID,Location> point1 = new HashMap<UUID,Location>();
	public Map<UUID,Location> point2 = new HashMap<UUID,Location>();

	public void onEnable() {
		loadFiles();
		new Utils(this);
		new Events(this);
		new Commands(this);
		Utils.startGeneralTask();
		Bukkit.getPluginManager().registerEvents(new Events(this), this);
		getCommand("tz").setExecutor(new Commands(this));
	}
	
	public void loadFiles() {
		cfg = new FileManager(this);
		cfg.setup();
		cfg.setupStartZoneFile();
		cfg.setupMsgFile();
		if (cfg.getStartZoneFile().isSet("StartZone.Enabled")) {
			cfg.saveStartZoneFile();
		} else {
			cfg.fillStartZoneFile();
		}
	}
}
