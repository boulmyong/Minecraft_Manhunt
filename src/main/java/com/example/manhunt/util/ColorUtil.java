package com.example.manhunt.util;

/**
 * 색상 코드 관리
 */
public class ColorUtil {
    
    public static final String RED = "§c";
    public static final String GREEN = "§a";
    public static final String YELLOW = "§e";
    public static final String BLUE = "§9";
    public static final String DARK_BLUE = "§1";
    public static final String PURPLE = "§5";
    public static final String CYAN = "§b";
    public static final String WHITE = "§f";
    public static final String GRAY = "§7";
    public static final String DARK_GRAY = "§8";
    public static final String GOLD = "§6";
    
    // 효과
    public static final String BOLD = "§l";
    public static final String ITALIC = "§o";
    public static final String UNDERLINE = "§n";
    public static final String STRIKETHROUGH = "§m";
    public static final String OBFUSCATE = "§k";
    public static final String RESET = "§r";
    
    /**
     * 역할별 색상
     */
    public static String getRoleColor(com.example.manhunt.player.PlayerRole role) {
        return role.getColorCode();
    }
    
    /**
     * 상태별 색상
     */
    public static String getStateColor(com.example.manhunt.game.GameState state) {
        return state.getColorCode();
    }
}
