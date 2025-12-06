package com.example.manhunt.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import com.example.manhunt.ManhuntPlugin;
import com.example.manhunt.player.PlayerManager;
import com.example.manhunt.player.ManhuntPlayer;
import com.example.manhunt.game.GameState;

/**
 * 플레이어 이벤트를 처리하는 리스너
 */
public class PlayerEventListener implements Listener {
    
    private final ManhuntPlugin plugin;
    
    public PlayerEventListener(ManhuntPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        plugin.getLogger().info("플레이어 입장: " + player.getName());
    }
    
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        PlayerManager playerManager = plugin.getPlayerManager();
        
        if (playerManager.hasPlayer(player)) {
            playerManager.removePlayer(player);
            plugin.getLogger().info("플레이어 퇴장: " + player.getName());
            
            // 게임 상태 확인
            if (plugin.getGameState() == GameState.RUNNING) {
                plugin.getServer().broadcastMessage(
                    "§6" + player.getName() + "§f가 게임 중 퇴장했습니다!"
                );
            }
        }
    }
    
    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        PlayerManager playerManager = plugin.getPlayerManager();
        
        // 게임에 참여하지 않은 플레이어는 무시
        if (!playerManager.hasPlayer(player)) {
            return;
        }
        
        // 게임이 진행 중이 아니면 무시
        if (plugin.getGameState() != GameState.RUNNING) {
            return;
        }
        
        ManhuntPlayer manhuntPlayer = playerManager.getPlayer(player);
        
        // 사망 위치 저장
        manhuntPlayer.setDeathLocation(player.getLocation());
        
        // 생명 감소
        manhuntPlayer.decrementLives();
        
        // 사망 메시지 브로드캐스트
        plugin.getServer().broadcastMessage(
            "§c" + player.getName() + "§f가 사망했습니다! (남은 생명: " + 
            manhuntPlayer.getLives() + ")"
        );
        
        // 생명 소진 시 Deceased로 전환
        if (manhuntPlayer.getLives() <= 0) {
            manhuntPlayer.setRole(com.example.manhunt.player.PlayerRole.DECEASED);
            manhuntPlayer.setAlive(false);
            
            // 플레이어를 관전 모드로 변환
            Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> {
                player.setSpectatorTarget(null);
                plugin.getServer().broadcastMessage(
                    "§8" + player.getName() + "§f는 관전 모드로 전환되었습니다."
                );
            }, 1L);
        }
    }
}
