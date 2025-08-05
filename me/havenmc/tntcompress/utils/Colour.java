package me.havenmc.tntcompress.utils;

import org.bukkit.Bukkit;

import net.md_5.bungee.api.ChatColor;

public class Colour {

	public static String format(String format) {
		return ChatColor.translateAlternateColorCodes('&', format);
	}

}
