package com.example.manhunt.chat;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.entity.Player;
import com.example.manhunt.ManhuntPlugin;
import com.example.manhunt.player.PlayerManager;
import com.example.manhunt.player.ManhuntPlayer;
import com.example.manhunt.player.PlayerRole;

/**
 * 채팅 필터링 및 팀 채팅 처리
 */
public class ChatListener implements Listener {
    
    private final ManhuntPlugin plugin;
    private boolean deceasedChatEnabled;
    
    public ChatListener(ManhuntPlugin plugin) {
        this.plugin = plugin;
        this.deceasedChatEnabled = true;
    }
    
    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        PlayerManager playerManager = plugin.getPlayerManager();
        
        // 게임에 참여하지 않은 플레이어는 일반 채팅
        if (!playerManager.hasPlayer(player)) {
            return;
        }
        
        ManhuntPlayer manhuntPlayer = playerManager.getPlayer(player);
        
        // Deceased 채팅 처리
        if (manhuntPlayer.isDeceased() && deceasedChatEnabled) {
            event.setCancelled(true);
            broadcastToDeceased(player, event.getMessage());
            return;
        }
    }
    
    /**
     * Deceased 플레이어들에게만 메시지 전송
     */
    private void broadcastToDeceased(Player sender, String message) {
        PlayerManager playerManager = plugin.getPlayerManager();
        String formattedMessage = "§8[사망] " + sender.getName() + ": " + message + "§r";
        
        // 모든 Deceased 플레이어에게 메시지 전송
        for (ManhuntPlayer player : playerManager.getPlayersByRole(PlayerRole.DECEASED)) {
            player.getPlayer().sendMessage(formattedMessage);
        }
        
        // 관리자에게도 전송
        sender.sendMessage(formattedMessage);
    }
    
    public void setDeceasedChatEnabled(boolean enabled) {
        this.deceasedChatEnabled = enabled;
    }
    
    public boolean isDeceasedChatEnabled() {
        return deceasedChatEnabled;
    }
}
