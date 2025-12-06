package com.example.manhunt.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.entity.Player;
import com.example.manhunt.ManhuntPlugin;
import com.example.manhunt.player.PlayerManager;
import com.example.manhunt.player.ManhuntPlayer;
import com.example.manhunt.game.GameState;

/**
 * 플레이어 데미지 이벤트 처리
 */
public class PlayerDamageListener implements Listener {
    
    private final ManhuntPlugin plugin;
    
    public PlayerDamageListener(ManhuntPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerDamageByPlayer(EntityDamageByEntityEvent event) {
        // 피해자와 가해자가 모두 플레이어여야 함
        if (!(event.getEntity() instanceof Player) || !(event.getDamager() instanceof Player)) {
            return;
        }
        
        Player victim = (Player) event.getEntity();
        Player damager = (Player) event.getDamager();
        PlayerManager playerManager = plugin.getPlayerManager();
        
        // 게임에 참여하지 않으면 무시
        if (!playerManager.hasPlayer(victim) || !playerManager.hasPlayer(damager)) {
            return;
        }
        
        // 게임이 진행 중이 아니면 무시
        if (plugin.getGameState() != GameState.RUNNING) {
            event.setCancelled(true);
            return;
        }
        
        ManhuntPlayer victimData = playerManager.getPlayer(victim);
        ManhuntPlayer damagerData = playerManager.getPlayer(damager);
        
        // Runner의 무적 시간 확인
        if (victimData.isRunner()) {
            if (victimData.getDeathLocation() != null) {
                long timeSinceDeath = System.currentTimeMillis() - 
                    (victimData.getDeathLocation().getBlockX() + // 임시 저장
                     victimData.getDeathLocation().getBlockY() +
                     victimData.getDeathLocation().getBlockZ());
                
                // 무적 시간이 아직 남아있으면 데미지 무시
                if (timeSinceDeath < 300000) { // 5분
                    event.setCancelled(true);
                    damager.sendMessage("§c러너는 아직 무적 상태입니다!");
                    return;
                }
            }
        }
        
        // Deceased는 데미지를 받을 수 없음
        if (victimData.isDeceased() || damagerData.isDeceased()) {
            event.setCancelled(true);
            return;
        }
        
        // 같은 팀끼리는 공격할 수 없음
        if ((victimData.isRunner() && damagerData.isRunner()) ||
            (victimData.isHunter() && damagerData.isHunter())) {
            event.setCancelled(true);
            return;
        }
    }
}
