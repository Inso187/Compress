package me.havenmc.tntcompress;

import java.util.logging.Logger;

import org.bukkit.Bukkit;
import org.bukkit.Server;
import org.bukkit.command.PluginCommand;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import net.md_5.bungee.api.ChatColor;

public class Core extends JavaPlugin implements Listener {
	public static Plugin plugin;

	public void onEnable() {
		plugin = this;
		registerEvents(this, new Listener[] { new Tnt() });
		getCommand("tntcompress").setExecutor(new Commands());
		saveDefaultConfig();
		Bukkit.getConsoleSender().sendMessage(ChatColor.GREEN + "[Compress] Enabled");
		Bukkit.getConsoleSender().sendMessage(ChatColor.GREEN + "[TntCompress] Made by: JustForTheFun");
	}

	public void onDisable() {
		plugin = null;
		Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[Compress] Disabled");
		Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[Compress] Made by: JustForTheFun");
	}

	public static void registerEvents(Plugin plugin, Listener... listeners) {
		Listener[] arrayOfListener;
		int j = (arrayOfListener = listeners).length;
		for (int i = 0; i < j; i++) {
			Listener listener = arrayOfListener[i];
			Bukkit.getServer().getPluginManager().registerEvents(listener, plugin);
		}
	}

	public static Plugin getPlugin() {
		return plugin;
	}
}