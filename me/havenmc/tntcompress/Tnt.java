package me.havenmc.tntcompress;

import java.util.ArrayList;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

import me.havenmc.tntcompress.utils.Colour;

public class Tnt implements Listener {
	@EventHandler
	public void Place(BlockPlaceEvent e) {
		FileConfiguration config = Core.getPlugin().getConfig();
		ItemStack tnt2304 = new ItemStack(Material.TNT, config.getInt("amount-of-tnt-compressed"));

		ItemStack compressedtnt = new ItemStack(Material.TNT);
		ItemMeta compressedtntmeta = compressedtnt.getItemMeta();
		compressedtntmeta.setDisplayName(Colour.format(config.getString("CompressedTnt.displayname")));
		ArrayList<String> compressedtntlore = new ArrayList();
		for (String s : config.getStringList("CompressedTnt.lore")) {
			compressedtntlore.add(Colour.format(s));
		}
		compressedtntmeta.setLore(compressedtntlore);
		compressedtnt.setItemMeta(compressedtntmeta);
		if (e.getItemInHand().getItemMeta().equals(compressedtntmeta)) {
			e.setCancelled(true);
			e.getPlayer().getInventory().remove(compressedtnt);
			e.getPlayer().getInventory().addItem(new ItemStack[] { tnt2304 });
			e.getPlayer().sendMessage(Colour.format(config.getString("received")));
			e.getPlayer().updateInventory();
			return;
		}
	}
}
