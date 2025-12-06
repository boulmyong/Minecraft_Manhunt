package com.example.manhunt.game;

import com.example.manhunt.player.PlayerManager;

/**
 * 현재 진행 중인 게임 세션 정보
 */
public class GameSession {
    private GameState state;
    private long startTime;
    private long endTime;
    private long duration; // 게임 지속시간 (밀리초)
    private PlayerManager playerManager;
    
    public GameSession(PlayerManager playerManager, long duration) {
        this.state = GameState.WAITING;
        this.playerManager = playerManager;
        this.duration = duration;
        this.startTime = 0;
        this.endTime = 0;
    }
    
    public GameState getState() {
        return state;
    }
    
    public void setState(GameState state) {
        this.state = state;
    }
    
    public long getStartTime() {
        return startTime;
    }
    
    public void setStartTime(long time) {
        this.startTime = time;
    }
    
    public long getEndTime() {
        return endTime;
    }
    
    public void setEndTime(long time) {
        this.endTime = time;
    }
    
    public long getDuration() {
        return duration;
    }
    
    public void setDuration(long duration) {
        this.duration = duration;
    }
    
    public PlayerManager getPlayerManager() {
        return playerManager;
    }
    
    /**
     * 게임이 실행 중인지 확인
     */
    public boolean isRunning() {
        return state == GameState.RUNNING;
    }
    
    /**
     * 게임 시간 경과 (밀리초)
     */
    public long getElapsedTime() {
        if (startTime == 0) return 0;
        return System.currentTimeMillis() - startTime;
    }
    
    /**
     * 남은 게임 시간 (밀리초)
     */
    public long getRemainingTime() {
        long remaining = duration - getElapsedTime();
        return Math.max(0, remaining);
    }
    
    /**
     * 게임 시간이 끝났는지 확인
     */
    public boolean isTimeExpired() {
        return isRunning() && getRemainingTime() <= 0;
    }
    
    /**
     * 게임 정보 문자열
     */
    public String getSessionInfo() {
        long elapsedSeconds = getElapsedTime() / 1000;
        long totalSeconds = duration / 1000;
        long remainingSeconds = getRemainingTime() / 1000;
        
        return String.format(
            "상태: %s | 진행 시간: %d초 / %d초 | 남은 시간: %d초",
            state.getFormattedName(),
            elapsedSeconds,
            totalSeconds,
            remainingSeconds
        );
    }
}
