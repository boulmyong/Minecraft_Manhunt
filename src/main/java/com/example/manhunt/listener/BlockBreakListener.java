package com.example.manhunt.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.entity.Player;
import com.example.manhunt.ManhuntPlugin;
import com.example.manhunt.player.PlayerManager;
import com.example.manhunt.player.ManhuntPlayer;

/**
 * 블록 파괴 이벤트 처리
 */
public class BlockBreakListener implements Listener {
    
    private final ManhuntPlugin plugin;
    
    public BlockBreakListener(ManhuntPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        PlayerManager playerManager = plugin.getPlayerManager();
        
        // 게임에 참여하지 않으면 무시
        if (!playerManager.hasPlayer(player)) {
            return;
        }
        
        ManhuntPlayer manhuntPlayer = playerManager.getPlayer(player);
        
        // Spectator나 Deceased는 블록을 깰 수 없음
        if (manhuntPlayer.isSpectator() || manhuntPlayer.isDeceased()) {
            event.setCancelled(true);
        }
    }
}
