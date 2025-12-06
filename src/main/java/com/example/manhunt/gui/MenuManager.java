package com.example.manhunt.gui;

import org.bukkit.entity.Player;

/**
 * 메뉴 관리 클래스
 */
public class MenuManager {
    
    /**
     * 메인 메뉴 열기
     */
    public static void openMainMenu(Player player) {
        MainMenu.open(player);
    }
    
    /**
     * 메뉴 명령어 처리
     */
    public static void handleMenuCommand(Player player) {
        openMainMenu(player);
    }
}
