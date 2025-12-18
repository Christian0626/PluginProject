package org.example.christian.pluginPractice;

import org.bukkit.*;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.entity.ProjectileHitEvent;

public class BabySpawner implements Listener {

    @EventHandler
    public void onBaby(EntitySpawnEvent event) {

        Entity entity = event.getEntity();
        if (entity instanceof Zombie) {
            Ageable ageable = (Ageable) entity;
            ageable.setBaby();

        }
    }

    @EventHandler
    public void onProjectileHit(ProjectileHitEvent event) {
        Projectile entity = event.getEntity();
        Player player = Bukkit.getServer().getPlayer("Christian0662");
        if(entity instanceof Arrow) {
            Arrow arrowEntity = (Arrow) entity;
            Location arrowLocation = arrowEntity.getLocation();
            if(event.getHitBlock() != null) {
                if (arrowLocation.getBlock().getType() == Material.GRASS_BLOCK || arrowLocation.getBlock().getType() == Material.DIRT) {
                    player.sendMessage(ChatColor.RED + "This explosion event was triggered.");
                    Bukkit.getServer().getWorld("world").createExplosion(arrowLocation, 50.0F);
                }
            }
        }
    }

}
