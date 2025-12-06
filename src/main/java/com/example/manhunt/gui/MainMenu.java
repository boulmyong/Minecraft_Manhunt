package com.example.manhunt.gui;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Arrays;

/**
 * 메인 메뉴 (역할 선택)
 */
public class MainMenu {
    
    public static void open(Player player) {
        Inventory menu = Bukkit.createInventory(null, 27, "§a§lManhunt 메뉴");
        
        // 러너 선택
        ItemStack runner = new ItemStack(Material.RED_WOOL);
        ItemMeta runnerMeta = runner.getItemMeta();
        if (runnerMeta != null) {
            runnerMeta.setDisplayName("§c§l러너(Runner)");
            runnerMeta.setLore(Arrays.asList(
                "§7도망치는 역할",
                "§71개의 생명을 가짐",
                "§7클릭하면 러너로 역할 변경"
            ));
            runner.setItemMeta(runnerMeta);
        }
        menu.setItem(10, runner);
        
        // 헌터 선택
        ItemStack hunter = new ItemStack(Material.BLUE_WOOL);
        ItemMeta hunterMeta = hunter.getItemMeta();
        if (hunterMeta != null) {
            hunterMeta.setDisplayName("§b§l헌터(Hunter)");
            hunterMeta.setLore(Arrays.asList(
                "§7추격하는 역할",
                "§73개의 생명을 가짐",
                "§7클릭하면 헌터로 역할 변경"
            ));
            hunter.setItemMeta(hunterMeta);
        }
        menu.setItem(12, hunter);
        
        // 관전자 선택
        ItemStack spectator = new ItemStack(Material.GRAY_WOOL);
        ItemMeta spectatorMeta = spectator.getItemMeta();
        if (spectatorMeta != null) {
            spectatorMeta.setDisplayName("§7§l관전자(Spectator)");
            spectatorMeta.setLore(Arrays.asList(
                "§7순수 관전 역할",
                "§7게임에 참여하지 않음",
                "§7클릭하면 관전자로 역할 변경"
            ));
            spectator.setItemMeta(spectatorMeta);
        }
        menu.setItem(14, spectator);
        
        // 게임 상태
        ItemStack status = new ItemStack(Material.COMPASS);
        ItemMeta statusMeta = status.getItemMeta();
        if (statusMeta != null) {
            statusMeta.setDisplayName("§e§l게임 상태");
            statusMeta.setLore(Arrays.asList(
                "§7게임의 현재 상태를 확인합니다",
                "§7클릭해서 자세히 보기"
            ));
            status.setItemMeta(statusMeta);
        }
        menu.setItem(16, status);
        
        player.openInventory(menu);
    }
}
