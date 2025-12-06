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
 * 게임 현황 메뉴 UI (27-슬롯 인벤토리)
 * 
 * 기능:
 * - 게임 상태 표시
 * - 경과 시간 / 남은 시간 표시
 * - 러너 팀 플레이어 목록
 * - 헌터 팀 플레이어 목록
 * - 관전자 목록
 * 
 * @author ManhuntPlugin
 * @version 1.1.0
 */
public class GameStatusMenu {
    
    private final Inventory inventory;
    private static final int INVENTORY_SIZE = 27;
    
    public GameStatusMenu() {
        this.inventory = Bukkit.createInventory(null, INVENTORY_SIZE, "§a게임 현황");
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
        
        // 게임 상태
        inventory.setItem(0, createMenuItem(
            Material.COMPASS,
            "§6게임 상태",
            "상태: RUNNING",
            "경과 시간: 10분 30초",
            "남은 시간: 19분 30초"
        ));
        
        // 러너 팀
        inventory.setItem(1, createMenuItem(
            Material.GOLDEN_APPLE,
            "§c러너 팀 (1명)",
            "Player1 ❤❤❤"
        ));
        
        // 헌터 팀
        inventory.setItem(2, createMenuItem(
            Material.DIAMOND_SWORD,
            "§b헌터 팀 (2명)",
            "Player2 ❤❤❤",
            "Player3 ❤❤❤"
        ));
        
        // 관전자
        inventory.setItem(3, createMenuItem(
            Material.GRAY_CONCRETE,
            "§7관전자 (1명)",
            "Player4"
        ));
        
        // 돌아가기 버튼
        inventory.setItem(26, createMenuItem(
            Material.BARRIER,
            "§c돌아가기",
            "메인 메뉴로 돌아가기"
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
