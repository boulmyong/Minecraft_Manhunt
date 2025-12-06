package com.example.manhunt.player;

import org.bukkit.Location;

/**
 * Hunter 특화 데이터 관리 클래스
 */
public class HunterData {
    private int lives;
    private Location spawnPoint;
    private long lastRespawnTime;
    
    public HunterData() {
        this.lives = 3;
        this.spawnPoint = null;
        this.lastRespawnTime = 0;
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
    
    public Location getSpawnPoint() {
        return spawnPoint;
    }
    
    public void setSpawnPoint(Location location) {
        this.spawnPoint = location;
    }
    
    public long getLastRespawnTime() {
        return lastRespawnTime;
    }
    
    public void setLastRespawnTime(long time) {
        this.lastRespawnTime = time;
    }
    
    /**
     * 무한 생명인지 확인 (음수값 = 무한)
     */
    public boolean hasInfiniteLives() {
        return lives < 0;
    }
}
