package com.example.manhunt.config;

/**
 * 게임 설정을 저장하는 클래스
 */
public class GameConfig {
    
    private int gameDuration; // 분
    private int hunterDefaultLives;
    private int runnerDefaultLives;
    private boolean worldBorderEnabled;
    private int worldBorderSize;
    private boolean deceasedChatEnabled;
    private boolean teamChatEnabled;
    private boolean showGameTimer;
    private boolean showPlayerList;
    private boolean showStatistics;
    private boolean showWarnings;
    
    public GameConfig() {
        // 기본값
        this.gameDuration = 30;
        this.hunterDefaultLives = 3;
        this.runnerDefaultLives = 1;
        this.worldBorderEnabled = true;
        this.worldBorderSize = 1000;
        this.deceasedChatEnabled = true;
        this.teamChatEnabled = true;
        this.showGameTimer = true;
        this.showPlayerList = true;
        this.showStatistics = true;
        this.showWarnings = true;
    }
    
    // Getter & Setter
    public int getGameDuration() {
        return gameDuration;
    }
    
    public void setGameDuration(int duration) {
        this.gameDuration = Math.max(1, duration);
    }
    
    public int getHunterDefaultLives() {
        return hunterDefaultLives;
    }
    
    public void setHunterDefaultLives(int lives) {
        this.hunterDefaultLives = Math.max(1, lives);
    }
    
    public int getRunnerDefaultLives() {
        return runnerDefaultLives;
    }
    
    public void setRunnerDefaultLives(int lives) {
        this.runnerDefaultLives = Math.max(1, lives);
    }
    
    public boolean isWorldBorderEnabled() {
        return worldBorderEnabled;
    }
    
    public void setWorldBorderEnabled(boolean enabled) {
        this.worldBorderEnabled = enabled;
    }
    
    public int getWorldBorderSize() {
        return worldBorderSize;
    }
    
    public void setWorldBorderSize(int size) {
        this.worldBorderSize = Math.max(100, size);
    }
    
    public boolean isDeceasedChatEnabled() {
        return deceasedChatEnabled;
    }
    
    public void setDeceasedChatEnabled(boolean enabled) {
        this.deceasedChatEnabled = enabled;
    }
    
    public boolean isTeamChatEnabled() {
        return teamChatEnabled;
    }
    
    public void setTeamChatEnabled(boolean enabled) {
        this.teamChatEnabled = enabled;
    }
    
    public boolean isShowGameTimer() {
        return showGameTimer;
    }
    
    public void setShowGameTimer(boolean show) {
        this.showGameTimer = show;
    }
    
    public boolean isShowPlayerList() {
        return showPlayerList;
    }
    
    public void setShowPlayerList(boolean show) {
        this.showPlayerList = show;
    }
    
    public boolean isShowStatistics() {
        return showStatistics;
    }
    
    public void setShowStatistics(boolean show) {
        this.showStatistics = show;
    }
    
    public boolean isShowWarnings() {
        return showWarnings;
    }
    
    public void setShowWarnings(boolean show) {
        this.showWarnings = show;
    }
    
    /**
     * 설정 정보 출력
     */
    public String getConfigInfo() {
        return String.format(
            "게임 시간: %d분 | Hunter 생명: %d | Runner 생명: %d | 월드보더: %s (%d)",
            gameDuration,
            hunterDefaultLives,
            runnerDefaultLives,
            worldBorderEnabled ? "활성화" : "비활성화",
            worldBorderSize
        );
    }
}
