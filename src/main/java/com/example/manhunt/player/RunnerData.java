package com.example.manhunt.player;

/**
 * Runner 특화 데이터 관리 클래스
 */
public class RunnerData {
    private int lives;
    private long deathTime;
    private boolean invulnerable;
    private long invulnerabilityEndTime;
    
    public RunnerData() {
        this.lives = 1;
        this.deathTime = 0;
        this.invulnerable = true;
        this.invulnerabilityEndTime = System.currentTimeMillis() + 300000; // 5분
    }
    
    public int getLives() {
        return lives;
    }
    
    public void setLives(int lives) {
        this.lives = Math.max(0, lives);
    }
    
    public void decrementLives() {
        this.lives--;
    }
    
    public long getDeathTime() {
        return deathTime;
    }
    
    public void setDeathTime(long time) {
        this.deathTime = time;
    }
    
    public boolean isInvulnerable() {
        return invulnerable && System.currentTimeMillis() < invulnerabilityEndTime;
    }
    
    public void setInvulnerable(boolean invulnerable) {
        this.invulnerable = invulnerable;
    }
    
    public void setInvulnerabilityEndTime(long time) {
        this.invulnerabilityEndTime = time;
    }
    
    public long getInvulnerabilityEndTime() {
        return invulnerabilityEndTime;
    }
}
