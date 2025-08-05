package me.havenmc.tntcompress;

import java.util.ArrayList;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

import me.havenmc.tntcompress.utils.Colour;

public class Commands implements org.bukkit.command.CommandExecutor {
	public static int getAmountOfTnt(Inventory inv) {
		int result = 0;
		for (ItemStack is : inv.getContents()) {
			if ((is != null) && (is.getType() == Material.TNT)) {
				result += is.getAmount();

			}
		}
		return result;
	}

	FileConfiguration config = Core.getPlugin().getConfig();

	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if ((cmd.getName().equalsIgnoreCase("tntcompress")) && (sender.hasPermission("tntcompress.use"))) {
			Player p = (Player) sender;

			ItemStack compressedtnt = new ItemStack(Material.TNT);
			ItemMeta compressedtntmeta = compressedtnt.getItemMeta();
			compressedtntmeta.setDisplayName(
					Colour.format((Core.getPlugin().getConfig().getString("CompressedTnt.displayname"))));
			ArrayList<String> compressedtntlore = new ArrayList();
			for (String s : Core.getPlugin().getConfig().getStringList("CompressedTnt.lore")) {
				compressedtntlore.add(Colour.format((s)));
			}
			compressedtntmeta.setLore(compressedtntlore);
			compressedtnt.setItemMeta(compressedtntmeta);

			int amountininv = getAmountOfTnt(p.getInventory());
			if (amountininv == config.getInt("amount-of-tnt-compressed")) {
				p.sendMessage(Colour.format((config.getString("compressed"))));
				p.getInventory().clear();
				p.getInventory().addItem(new ItemStack[] { compressedtnt });
			} else {
				p.sendMessage(Colour.format((config.getString("not-enough-tnt"))));
			}
			return true;
		}
		sender.sendMessage(Colour.format((config.getString("no-permission"))));

		return false;
	}
}