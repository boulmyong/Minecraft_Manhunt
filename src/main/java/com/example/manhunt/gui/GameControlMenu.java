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
 * 게임 제어 메뉴 UI (27-슬롯 인벤토리)
 * 
 * 기능:
 * - 게임 시작 버튼
 * - 게임 중지 버튼
 * - 게임 일시중지 버튼
 * - 게임 재개 버튼
 * - 게임 리셋 버튼
 * 
 * 상태에 따른 버튼 활성화/비활성화:
 * - IDLE: 시작만 활성화
 * - RUNNING: 중지, 일시중지, 리셋 활성화
 * - PAUSED: 재개, 중지, 리셋 활성화
 * 
 * @author ManhuntPlugin
 * @version 1.1.0
 */
public class GameControlMenu {
    
    private final Inventory inventory;
    private static final int INVENTORY_SIZE = 27;
    
    public GameControlMenu() {
        this.inventory = Bukkit.createInventory(null, INVENTORY_SIZE, "§c게임 제어");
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
        
        // 게임 시작 버튼
        inventory.setItem(0, createMenuItem(
            Material.GREEN_CONCRETE,
            "§a게임 시작",
            "§7현재 게임을 시작합니다"
        ));
        
        // 게임 중지 버튼
        inventory.setItem(1, createMenuItem(
            Material.RED_CONCRETE,
            "§c게임 중지",
            "§7현재 게임을 중지합니다"
        ));
        
        // 게임 일시중지 버튼
        inventory.setItem(2, createMenuItem(
            Material.YELLOW_CONCRETE,
            "§e게임 일시중지",
            "§7현재 게임을 일시중지합니다"
        ));
        
        // 게임 재개 버튼
        inventory.setItem(3, createMenuItem(
            Material.LIME_CONCRETE,
            "§a게임 재개",
            "§7일시중지된 게임을 재개합니다"
        ));
        
        // 게임 리셋 버튼
        inventory.setItem(4, createMenuItem(
            Material.ORANGE_CONCRETE,
            "§6게임 리셋",
            "§7현재 게임을 리셋합니다",
            "§c모든 진행 상황이 초기화됩니다"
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
                loreList.add(line);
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
