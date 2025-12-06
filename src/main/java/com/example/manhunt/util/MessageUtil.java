package com.example.manhunt.util;

import org.bukkit.entity.Player;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;

/**
 * 메시지 관련 유틸리티
 */
public class MessageUtil {
    
    private static final String PREFIX = "§6[Manhunt]§r ";
    
    /**
     * 플레이어에게 메시지 전송
     */
    public static void sendMessage(Player player, String message) {
        player.sendMessage(PREFIX + message);
    }
    
    /**
     * 전체 서버에 브로드캐스트
     */
    public static void broadcastMessage(org.bukkit.Server server, String message) {
        server.broadcastMessage(PREFIX + message);
    }
    
    /**
     * 액션바 메시지 (화면 중앙 상단)
     */
    @SuppressWarnings("deprecation")
    public static void sendActionBar(Player player, String message) {
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(message));
    }
    
    /**
     * 색상 코드 적용
     */
    public static String colorize(String text) {
        return text.replaceAll("&([0-9a-fk-or])", "§$1");
    }
}
