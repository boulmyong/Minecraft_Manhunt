package com.example.manhunt.player;

import org.bukkit.entity.Player;
import org.bukkit.Location;

/**
 * 플레이어의 게임 데이터를 관리하는 클래스
 */
public class ManhuntPlayer {
    
    private final Player player;
    private PlayerRole role;
    private int lives;
    private Location deathLocation;
    private boolean isAlive;
    
    public ManhuntPlayer(Player player, PlayerRole role) {
        this.player = player;
        this.role = role;
        this.isAlive = true;
        this.deathLocation = null;
        
        // 역할에 따른 기본 생명 설정
        if (role == PlayerRole.RUNNER) {
            this.lives = 1;
        } else if (role == PlayerRole.HUNTER) {
            this.lives = 3;
        } else {
            this.lives = 0; // Spectator, Deceased
        }
    }
    
    // Getter & Setter
    public Player getPlayer() {
        return player;
    }
    
    public PlayerRole getRole() {
        return role;
    }
    
    public void setRole(PlayerRole role) {
        this.role = role;
    }
    
    public int getLives() {
        return lives;
    }
    
    public void setLives(int lives) {
        this.lives = Math.max(0, lives);
    }
    
    public void decrementLives() {
        this.lives--;
        if (this.lives <= 0) {
            this.isAlive = false;
        }
    }
    
    public boolean isAlive() {
        return isAlive;
    }
    
    public void setAlive(boolean alive) {
        this.isAlive = alive;
    }
    
    public Location getDeathLocation() {
        return deathLocation;
    }
    
    public void setDeathLocation(Location location) {
        this.deathLocation = location;
    }
    
    /**
     * 플레이어 정보 문자열 반환
     */
    public String getInfoString() {
        return String.format("%s - %s (생명: %d)", 
            player.getName(), 
            role.getFormattedName(), 
            lives);
    }
    
    /**
     * Runner인지 확인
     */
    public boolean isRunner() {
        return role == PlayerRole.RUNNER;
    }
    
    /**
     * Hunter인지 확인
     */
    public boolean isHunter() {
        return role == PlayerRole.HUNTER;
    }
    
    /**
     * Spectator인지 확인
     */
    public boolean isSpectator() {
        return role == PlayerRole.SPECTATOR;
    }
    
    /**
     * Deceased인지 확인
     */
    public boolean isDeceased() {
        return role == PlayerRole.DECEASED;
    }
}
