package com.example.manhunt.game;

import org.bukkit.Bukkit;
import com.example.manhunt.ManhuntPlugin;

/**
 * 게임 시간을 관리하는 클래스 (비동기 타이머)
 */
public class GameTimer {
    
    private final ManhuntPlugin plugin;
    private final GameSession session;
    private int taskId = -1;
    private int warningTaskId = -1;
    
    public GameTimer(ManhuntPlugin plugin, GameSession session) {
        this.plugin = plugin;
        this.session = session;
    }
    
    /**
     * 게임 타이머 시작
     */
    public void start() {
        if (taskId != -1) {
            stop();
        }
        
        session.setStartTime(System.currentTimeMillis());
        
        // 메인 타이머 태스크 (매 초마다 확인)
        taskId = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, () -> {
            if (!session.isRunning()) {
                stop();
                return;
            }
            
            // 게임 시간 만료 확인
            if (session.isTimeExpired()) {
                endGame();
            }
        }, 20L, 20L); // 1초마다 실행
    }
    
    /**
     * 게임 타이머 중지
     */
    public void stop() {
        if (taskId != -1) {
            Bukkit.getScheduler().cancelTask(taskId);
            taskId = -1;
        }
        
        if (warningTaskId != -1) {
            Bukkit.getScheduler().cancelTask(warningTaskId);
            warningTaskId = -1;
        }
    }
    
    /**
     * 경고 타이머 시작 (5분, 1분 남았을 때)
     */
    public void startWarningTimer() {
        long fiveMinutesMs = 300000;
        long oneMinuteMs = 60000;
        long timeUntilWarning1 = session.getDuration() - fiveMinutesMs;
        long timeUntilWarning2 = session.getDuration() - oneMinuteMs;
        
        // 5분 경고
        if (timeUntilWarning1 > 0) {
            Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> {
                if (session.isRunning()) {
                    plugin.getServer().broadcastMessage(
                        "§e⚠ 게임 시간 5분 남음! ⚠§r"
                    );
                }
            }, timeUntilWarning1 / 50); // 틱 단위로 변환
        }
        
        // 1분 경고
        if (timeUntilWarning2 > 0) {
            Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> {
                if (session.isRunning()) {
                    plugin.getServer().broadcastMessage(
                        "§c⚠ 게임 시간 1분 남음! ⚠§r"
                    );
                }
            }, timeUntilWarning2 / 50); // 틱 단위로 변환
        }
    }
    
    /**
     * 게임 종료 처리
     */
    private void endGame() {
        session.setState(GameState.ENDED);
        stop();
        
        plugin.getServer().broadcastMessage(
            "§a§l게임 시간이 종료되었습니다! 러너 팀이 승리했습니다!§r"
        );
    }
    
    /**
     * 남은 시간 (초 단위)
     */
    public long getRemainingSeconds() {
        return session.getRemainingTime() / 1000;
    }
    
    /**
     * 타이머가 실행 중인지 확인
     */
    public boolean isRunning() {
        return taskId != -1;
    }
}
