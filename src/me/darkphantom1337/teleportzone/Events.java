package me.darkphantom1337.teleportzone;

import java.util.UUID;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class Events implements Listener {

	private MainClass plugin;
	private Utils u;

	public Events(MainClass plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings("static-access")
	@EventHandler
	public void onMovePlayer(PlayerMoveEvent e) {
		UUID id = e.getPlayer().getUniqueId();
		if (!plugin.moving_players.contains(id)) {
			u.addMovingToList(id);
			return;
		}
	}

	@EventHandler
	public void onJoinPlayer(PlayerJoinEvent e) {
		UUID id = e.getPlayer().getUniqueId();
		plugin.zoneleft.put(id, "NoZone");
		if (plugin.pause.containsKey(id)) {
			if (plugin.pause.get(id)== true) {
				plugin.pause.put(id, false);
			}
		}
	}

	@SuppressWarnings("static-access")
	@EventHandler
	public void onQuitPlayer(PlayerQuitEvent e) {
		UUID id = e.getPlayer().getUniqueId();
		plugin.moving_players.remove(id);
		if (plugin.tp.containsKey(id)) {
			if (plugin.tp.get(id) == true) {
				plugin.pause.put(id, true);
			}
		}
		u.clearData(id);
	}

	@SuppressWarnings("static-access")
	@EventHandler
	public void onDeathPlayer(PlayerDeathEvent e) {
		UUID id = e.getEntity().getUniqueId();
		plugin.moving_players.remove(id);
		plugin.timetodeath.remove(id);
		plugin.tp.remove(id);
		if (plugin.leavedeathzone.containsKey(id)) {
			plugin.leavedeathzone.remove(id);
		}
		u.clearData(id);
	}

	@EventHandler
	public void onClickBlock(PlayerInteractEvent e) {
		if (e.getAction() == Action.LEFT_CLICK_BLOCK && e.getPlayer().getItemInHand().getType() != Material.AIR) {
			if (e.getPlayer().getItemInHand().getType() == Material.STICK) {
				if (e.getPlayer().getItemInHand().getItemMeta().getDisplayName().equals("§dПалка выделения точек")) {
					Location loc = e.getClickedBlock().getLocation();
					Player p = e.getPlayer();
					plugin.point1.put(p.getUniqueId(), loc);
					p.sendMessage("§d[TeleportZone] §aВы установили точку зоны §6№1 §7[" + loc.getX() + " " + loc.getY()
							+ " " + loc.getZ() + "]");
				}
			}
		}
		if (e.getAction() == Action.RIGHT_CLICK_BLOCK && e.getPlayer().getItemInHand().getType() != Material.AIR) {
			if (e.getPlayer().getItemInHand().getType() == Material.STICK) {
				if (e.getPlayer().getItemInHand().getItemMeta().getDisplayName().equals("§dПалка выделения точек")) {
					Location loc = e.getClickedBlock().getLocation();
					Player p = e.getPlayer();
					plugin.point2.put(e.getPlayer().getUniqueId(), e.getClickedBlock().getLocation());
					p.sendMessage("§d[TeleportZone] §aВы установили точку зоны §6№2 §7[" + loc.getX() + " " + loc.getY()
							+ " " + loc.getZ() + "]");
				}
			}
		}
	}
}
