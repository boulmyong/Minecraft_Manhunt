package com.example.manhunt.gui;

import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.ArrayList;
import java.util.List;

/**
 * 관리자 메인 메뉴 UI (54-슬롯 인벤토리)
 * 
 * 기능:
 * - 플레이어 관리 (슬롯 1)
 * - 게임 설정 (슬롯 2)
 * - 게임 현황 (슬롯 3)
 * - 게임 제어 (슬롯 4)
 * - 통계/로그 (슬롯 5)
 * - 도움말 (슬롯 9)
 * 
 * @author ManhuntPlugin
 * @version 1.1.0
 */
public class AdminMenu {
    
    private final Inventory inventory;
    private static final int INVENTORY_SIZE = 54;
    
    public AdminMenu() {
        this.inventory = Bukkit.createInventory(null, INVENTORY_SIZE, "§6관리자 메뉴");
        fillMenu();
    }
    
    /**
     * 메뉴를 구성합니다.
     */
    private void fillMenu() {
        // 배경을 검정색 유리로 채웁니다
        ItemStack glass = createItem(Material.BLACK_STAINED_GLASS_PANE, "§r");
        for (int i = 0; i < INVENTORY_SIZE; i++) {
            inventory.setItem(i, glass);
        }
        
        // 슬롯 1: 플레이어 관리
        inventory.setItem(0, createMenuItem(
            Material.PLAYER_HEAD,
            "§b플레이어 관리",
            "현재 게임에 참여한 플레이어들의",
            "역할을 관리합니다."
        ));
        
        // 슬롯 2: 게임 설정
        inventory.setItem(1, createMenuItem(
            Material.REDSTONE,
            "§e게임 설정",
            "게임 시간, 목숨, 월드보더 등",
            "게임 설정을 수정합니다."
        ));
        
        // 슬롯 3: 게임 현황
        inventory.setItem(2, createMenuItem(
            Material.COMPASS,
            "§a게임 현황",
            "현재 게임의 진행 상황을",
            "확인합니다."
        ));
        
        // 슬롯 4: 게임 제어
        inventory.setItem(3, createMenuItem(
            Material.REDSTONE_BLOCK,
            "§c게임 제어",
            "게임을 시작, 중지, 일시정지하거나",
            "재개할 수 있습니다."
        ));
        
        // 슬롯 5: 통계/로그
        inventory.setItem(4, createMenuItem(
            Material.BOOK,
            "§d통계/로그",
            "게임 통계와 활동 로그를",
            "확인합니다."
        ));
        
        // 슬롯 9: 도움말
        inventory.setItem(8, createMenuItem(
            Material.WRITTEN_BOOK,
            "§9도움말",
            "관리자 메뉴 사용법을",
            "확인합니다."
        ));
    }
    
    /**
     * 메뉴 아이템을 생성합니다.
     */
    private ItemStack createMenuItem(Material material, String displayName, String... lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        
        if (meta != null) {
            meta.setDisplayName(displayName);
            
            List<String> loreList = new ArrayList<>();
            for (String line : lore) {
                loreList.add("§7" + line);
            }
            meta.setLore(loreList);
            item.setItemMeta(meta);
        }
        
        return item;
    }
    
    /**
     * 기본 아이템을 생성합니다.
     */
    private ItemStack createItem(Material material, String displayName) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        
        if (meta != null) {
            meta.setDisplayName(displayName);
            item.setItemMeta(meta);
        }
        
        return item;
    }
    
    /**
     * 플레이어에게 메뉴를 엽니다.
     */
    public void open(Player player) {
        player.openInventory(inventory);
    }
    
    /**
     * 인벤토리를 반환합니다.
     */
    public Inventory getInventory() {
        return inventory;
    }
}
