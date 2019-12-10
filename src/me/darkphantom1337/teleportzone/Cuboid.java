package me.darkphantom1337.teleportzone;

import org.bukkit.*;

public class Cuboid  {
	
	protected final int x1, y1, z1;
	protected final int x2, y2, z2;

	public Cuboid(Location l1, Location l2) {
		x1 = Math.min(l1.getBlockX(), l2.getBlockX());
		y1 = Math.min(l1.getBlockY(), l2.getBlockY());
		z1 = Math.min(l1.getBlockZ(), l2.getBlockZ());
		x2 = Math.max(l1.getBlockX(), l2.getBlockX());
		y2 = Math.max(l1.getBlockY(), l2.getBlockY());
		z2 = Math.max(l1.getBlockZ(), l2.getBlockZ());
	}

	public boolean contains(int x, int y, int z) {
		return x >= x1 && x <= x2 && y >= y1 && y <= y2 && z >= z1 && z <= z2;
	}
	
	public boolean contains(Location l) {
		return contains(l.getBlockX(), l.getBlockY(), l.getBlockZ());
	}

}