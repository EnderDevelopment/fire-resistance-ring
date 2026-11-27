package com.enderdevelopment.plugin;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public final class Main extends JavaPlugin implements Listener {

    private final NamespacedKey fireRingKey = new NamespacedKey(this, "fire_ring");

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getCommand("firering").setExecutor((sender, command, label, args) -> {
            if (sender instanceof Player) {
                Player player = (Player) sender;
                ItemStack itemInOffHand = player.getInventory().getItemInOffHand();

                if (itemInOffHand.getType() == Material.AIR) {
                    ItemStack fireRing = createFireRing();
                    player.getInventory().setItemInOffHand(fireRing);
                    player.sendMessage("Fire ring equipped!");
                } else {
                    player.getInventory().setItemInOffHand(null);
                    player.sendMessage("Fire ring unequipped!");
                }
            }
            return true;
        });
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    private ItemStack createFireRing() {
        ItemStack fireRing = new ItemStack(Material.GOLDEN_HOE);
        ItemMeta meta = fireRing.getItemMeta();
        meta.setDisplayName("Fire Ring");
        meta.addEnchant(Enchantment.FIRE_ASPECT, 1, true);
        PersistentDataContainer dataContainer = meta.getPersistentDataContainer();
        dataContainer.set(fireRingKey, PersistentDataType.BYTE, (byte) 1);
        fireRing.setItemMeta(meta);
        return fireRing;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack itemInOffHand = player.getInventory().getItemInOffHand();

        if (itemInOffHand != null && itemInOffHand.hasItemMeta()) {
            ItemMeta meta = itemInOffHand.getItemMeta();
            PersistentDataContainer dataContainer = meta.getPersistentDataContainer();

            if (dataContainer.has(fireRingKey, PersistentDataType.BYTE)) {
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        player.getWorld().createExplosion(player.getLocation(), 0.0f, false, false);
                    }
                }.runTaskLater(this, 20); // 1 second delay
            }
        }
    }
}