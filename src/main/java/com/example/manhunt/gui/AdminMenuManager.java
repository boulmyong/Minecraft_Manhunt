package com.example.manhunt.gui;

import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.Map;

/**
 * 관리자 메뉴의 생명주기를 관리합니다.
 * 
 * 기능:
 * - 관리자 메뉴 열기/닫기
 * - 현재 열려있는 관리자 메뉴 추적
 * - 메뉴 상태 저장
 * 
 * @author ManhuntPlugin
 * @version 1.1.0
 */
public class AdminMenuManager {
    
    private static AdminMenuManager instance;
    
    /**
     * 현재 열려있는 관리자 메뉴 상태를 추적합니다.
     * 키: 플레이어 이름, 값: 메뉴 타입
     */
    private final Map<String, AdminMenuType> openMenus = new HashMap<>();
    
    /**
     * 관리 메뉴 타입 열거형
     */
    public enum AdminMenuType {
        MAIN("메인 메뉴"),
        PLAYER_MANAGEMENT("플레이어 관리"),
        GAME_SETTINGS("게임 설정"),
        GAME_STATUS("게임 현황"),
        GAME_CONTROL("게임 제어");
        
        private final String displayName;
        
        AdminMenuType(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    private AdminMenuManager() {
    }
    
    /**
     * AdminMenuManager의 싱글톤 인스턴스를 반환합니다.
     */
    public static AdminMenuManager getInstance() {
        if (instance == null) {
            instance = new AdminMenuManager();
        }
        return instance;
    }
    
    /**
     * 관리자 메인 메뉴를 엽니다.
     * 
     * @param player 메뉴를 열 플레이어
     */
    public void openAdminMenu(Player player) {
        if (!player.isOp() && !player.hasPermission("manhunt.admin.menu")) {
            player.sendMessage("§c권한이 없습니다!");
            return;
        }
        
        AdminMenu menu = new AdminMenu();
        menu.open(player);
        
        openMenus.put(player.getName(), AdminMenuType.MAIN);
    }
    
    /**
     * 플레이어 관리 메뉴를 엽니다.
     * 
     * @param player 메뉴를 열 플레이어
     */
    public void openPlayerManagementMenu(Player player) {
        if (!player.isOp() && !player.hasPermission("manhunt.admin.menu")) {
            player.sendMessage("§c권한이 없습니다!");
            return;
        }
        
        PlayerManagementMenu menu = new PlayerManagementMenu();
        menu.open(player);
        
        openMenus.put(player.getName(), AdminMenuType.PLAYER_MANAGEMENT);
    }
    
    /**
     * 게임 설정 메뉴를 엽니다.
     * 
     * @param player 메뉴를 열 플레이어
     */
    public void openGameSettingsMenu(Player player) {
        if (!player.isOp() && !player.hasPermission("manhunt.admin.menu")) {
            player.sendMessage("§c권한이 없습니다!");
            return;
        }
        
        GameSettingsMenu menu = new GameSettingsMenu();
        menu.open(player);
        
        openMenus.put(player.getName(), AdminMenuType.GAME_SETTINGS);
    }
    
    /**
     * 게임 현황 메뉴를 엽니다.
     * 
     * @param player 메뉴를 열 플레이어
     */
    public void openGameStatusMenu(Player player) {
        if (!player.isOp() && !player.hasPermission("manhunt.admin.menu")) {
            player.sendMessage("§c권한이 없습니다!");
            return;
        }
        
        GameStatusMenu menu = new GameStatusMenu();
        menu.open(player);
        
        openMenus.put(player.getName(), AdminMenuType.GAME_STATUS);
    }
    
    /**
     * 게임 제어 메뉴를 엽니다.
     * 
     * @param player 메뉴를 열 플레이어
     */
    public void openGameControlMenu(Player player) {
        if (!player.isOp() && !player.hasPermission("manhunt.admin.menu")) {
            player.sendMessage("§c권한이 없습니다!");
            return;
        }
        
        GameControlMenu menu = new GameControlMenu();
        menu.open(player);
        
        openMenus.put(player.getName(), AdminMenuType.GAME_CONTROL);
    }
    
    /**
     * 메뉴를 닫습니다.
     * 
     * @param player 메뉴를 닫을 플레이어
     */
    public void closeMenu(Player player) {
        openMenus.remove(player.getName());
    }
    
    /**
     * 플레이어가 현재 열어둔 메뉴의 타입을 반환합니다.
     * 
     * @param player 플레이어
     * @return 메뉴 타입 (없으면 null)
     */
    public AdminMenuType getOpenMenuType(Player player) {
        return openMenus.get(player.getName());
    }
    
    /**
     * 플레이어가 관리자 메뉴를 열어두고 있는지 확인합니다.
     * 
     * @param player 플레이어
     * @return 메뉴 열림 여부
     */
    public boolean hasOpenMenu(Player player) {
        return openMenus.containsKey(player.getName());
    }
}
