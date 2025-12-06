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
 * 게임 설정 메뉴 UI (27-슬롯 인벤토리)
 * 
 * 기능:
 * - 게임 시간 수정 (+ / - 버튼)
 * - 헌터 기본 목숨 수정
 * - 러너 기본 목숨 수정
 * - 월드보더 토글
 * - 사망자 팀 채팅 토글
 * - 저장/취소
 * 
 * @author ManhuntPlugin
 * @version 1.1.0
 */
public class GameSettingsMenu {
    
    private final Inventory inventory;
    private static final int INVENTORY_SIZE = 27;
    
    public GameSettingsMenu() {
        this.inventory = Bukkit.createInventory(null, INVENTORY_SIZE, "§e게임 설정");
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
        
        // 게임 시간 설정
        inventory.setItem(0, createMenuItem(
            Material.CLOCK,
            "§6게임 시간: 30분",
            "[+5분] [-5분] [수정]"
        ));
        
        // 헌터 기본 목숨
        inventory.setItem(1, createMenuItem(
            Material.DIAMOND_SWORD,
            "§b헌터 기본 목숨: 3",
            "[+1] [-1] [수정]"
        ));
        
        // 러너 기본 목숨
        inventory.setItem(2, createMenuItem(
            Material.GOLDEN_APPLE,
            "§c러너 기본 목숨: 1",
            "[+1] [-1] [수정]"
        ));
        
        // 월드보더
        inventory.setItem(3, createMenuItem(
            Material.BEDROCK,
            "§a월드보더: ON",
            "[토글]"
        ));
        
        // 사망자 팀 채팅
        inventory.setItem(4, createMenuItem(
            Material.DARK_OAK_SIGN,
            "§d사망자 팀 채팅: ON",
            "[토글]"
        ));
        
        // 저장 버튼
        inventory.setItem(24, createMenuItem(
            Material.GREEN_CONCRETE,
            "§a저장",
            "변경사항을 저장합니다"
        ));
        
        // 취소 버튼
        inventory.setItem(25, createMenuItem(
            Material.RED_CONCRETE,
            "§c취소",
            "변경사항을 무시합니다"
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
