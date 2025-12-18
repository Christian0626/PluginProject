package org.example.christian.pluginPractice;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GiveCommand implements CommandExecutor, TabCompleter {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if(sender instanceof Player) {
            Material material = Material.getMaterial(args[0].toUpperCase());
            ItemStack item;
            Player player = (Player) sender;
            if(args.length == 0) {

                player.sendMessage(ChatColor.RED + "You did not enter a command");
            }
            else if(args.length == 1)
            {

                if(material != null) {
                    item = new ItemStack(material, 1);
                    player.getInventory().addItem(item);
                }
                else
                {
                    player.sendMessage(ChatColor.RED + "This material does not exist.");
                }
            }
            else if(args.length == 2)
            {
                try {
                    if(material != null) {
                        int materialCount = Integer.parseInt(args[1]);
                        if(materialCount <= 0)
                        {
                            player.sendMessage(ChatColor.RED + "You did not specify a number greater than 0!");
                        }
                        else if(materialCount >= 32)
                        {
                            item = new ItemStack(material, 32);
                            player.sendMessage(ChatColor.AQUA + "The max amount you can get is 32!\nYou were given " + item.toString().toUpperCase());
                            player.getInventory().addItem(item);
                        }
                        else
                        {
                            item = new ItemStack(material, materialCount);
                            player.sendMessage(ChatColor.AQUA + "You were given " + item.getAmount() + " " + material.name());
                            player.getInventory().addItem(item);
                        }


                    }
                    else
                    {
                        player.sendMessage(ChatColor.RED + "The material is null");
                    }


                }
                catch (NumberFormatException e) {
                    String message = "Caught a number format exception: Invalid input string";
                    System.out.println(message);
                    player.sendMessage(ChatColor.RED + message);
                }
            }
        }
        else {
            System.out.println("You are not a player.");
        }

        return true;
    }

    @Nullable
    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        Material[] materialArgs = Material.values();
        for(int i = 0; i < materialArgs.length; i++) {

            List<String> materialList = new ArrayList<>();

        }




        // Has to return a list of strings convert the Material list into strings/
        return List.of();
    }
}


