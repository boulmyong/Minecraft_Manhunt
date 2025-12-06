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
 * 플레이어 관리 메뉴 UI (27-슬롯 인벤토리)
 * 
 * 기능:
 * - 게임에 참여한 플레이어 목록 표시
 * - 각 플레이어의 역할 표시
 * - 플레이어 역할 변경 (클릭 시)
 * - 페이지 네비게이션
 * 
 * @author ManhuntPlugin
 * @version 1.1.0
 */
public class PlayerManagementMenu {
    
    private final Inventory inventory;
    private final int pageNumber;
    private static final int INVENTORY_SIZE = 27;
    private static final int PLAYERS_PER_PAGE = 8;
    
    public PlayerManagementMenu() {
        this.pageNumber = 1;
        this.inventory = Bukkit.createInventory(null, INVENTORY_SIZE, "§b플레이어 관리 (페이지 1)");
        fillMenu();
    }
    
    public PlayerManagementMenu(int pageNumber) {
        this.pageNumber = pageNumber;
        this.inventory = Bukkit.createInventory(null, INVENTORY_SIZE, "§b플레이어 관리 (페이지 " + pageNumber + ")");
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
        
        // 플레이어 목록은 동적으로 로드 (v1.1에서는 기본 구조만)
        inventory.setItem(0, createMenuItem(
            Material.PLAYER_HEAD,
            "§b플레이어 1",
            "현재 역할: RUNNER",
            "클릭: 역할 변경"
        ));
        
        // 네비게이션
        if (pageNumber > 1) {
            inventory.setItem(24, createMenuItem(
                Material.ARROW,
                "§a이전 페이지",
                "이전 페이지로 이동"
            ));
        }
        
        inventory.setItem(25, createMenuItem(
            Material.BARRIER,
            "§c돌아가기",
            "메인 메뉴로 돌아가기"
        ));
        
        // 다음 페이지 (예시: 플레이어 수에 따라)
        inventory.setItem(26, createMenuItem(
            Material.ARROW,
            "§a다음 페이지",
            "다음 페이지로 이동"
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
    
    /**
     * 현재 페이지 번호를 반환합니다.
     */
    public int getPageNumber() {
        return pageNumber;
    }
}
