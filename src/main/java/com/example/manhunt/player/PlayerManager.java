package com.example.manhunt.player;

import org.bukkit.entity.Player;
import java.util.*;

/**
 * 게임에 참여하는 모든 플레이어를 관리하는 클래스
 */
public class PlayerManager {
    
    private final Map<String, ManhuntPlayer> players = new HashMap<>();
    
    /**
     * 새로운 플레이어 추가
     */
    public void addPlayer(Player player, PlayerRole role) {
        if (!players.containsKey(player.getName())) {
            players.put(player.getName(), new ManhuntPlayer(player, role));
        }
    }
    
    /**
     * 플레이어 제거
     */
    public void removePlayer(Player player) {
        players.remove(player.getName());
    }
    
    /**
     * 플레이어 정보 조회
     */
    public ManhuntPlayer getPlayer(Player player) {
        return players.get(player.getName());
    }
    
    /**
     * 플레이어가 등록되어 있는지 확인
     */
    public boolean hasPlayer(Player player) {
        return players.containsKey(player.getName());
    }
    
    /**
     * 모든 플레이어 반환
     */
    public Collection<ManhuntPlayer> getAllPlayers() {
        return players.values();
    }
    
    /**
     * 특정 역할의 모든 플레이어 반환
     */
    public List<ManhuntPlayer> getPlayersByRole(PlayerRole role) {
        List<ManhuntPlayer> result = new ArrayList<>();
        for (ManhuntPlayer player : players.values()) {
            if (player.getRole() == role) {
                result.add(player);
            }
        }
        return result;
    }
    
    /**
     * 모든 Runner 반환
     */
    public List<ManhuntPlayer> getAllRunners() {
        return getPlayersByRole(PlayerRole.RUNNER);
    }
    
    /**
     * 모든 Hunter 반환
     */
    public List<ManhuntPlayer> getAllHunters() {
        return getPlayersByRole(PlayerRole.HUNTER);
    }
    
    /**
     * 살아있는 모든 Runner 반환
     */
    public List<ManhuntPlayer> getAliveRunners() {
        List<ManhuntPlayer> alive = new ArrayList<>();
        for (ManhuntPlayer player : getAllRunners()) {
            if (player.isAlive()) {
                alive.add(player);
            }
        }
        return alive;
    }
    
    /**
     * 살아있는 모든 Hunter 반환
     */
    public List<ManhuntPlayer> getAliveHunters() {
        List<ManhuntPlayer> alive = new ArrayList<>();
        for (ManhuntPlayer player : getAllHunters()) {
            if (player.isAlive()) {
                alive.add(player);
            }
        }
        return alive;
    }
    
    /**
     * 플레이어 역할 변경
     */
    public void changePlayerRole(Player player, PlayerRole newRole) {
        ManhuntPlayer manhuntPlayer = getPlayer(player);
        if (manhuntPlayer != null) {
            manhuntPlayer.setRole(newRole);
            
            // 역할에 따른 생명 설정
            if (newRole == PlayerRole.RUNNER) {
                manhuntPlayer.setLives(1);
            } else if (newRole == PlayerRole.HUNTER) {
                manhuntPlayer.setLives(3);
            } else {
                manhuntPlayer.setLives(0);
            }
        }
    }
    
    /**
     * 플레이어 생명 업데이트
     */
    public void updatePlayerLives(Player player, int newLives) {
        ManhuntPlayer manhuntPlayer = getPlayer(player);
        if (manhuntPlayer != null) {
            manhuntPlayer.setLives(newLives);
        }
    }
    
    /**
     * 플레이어 사망 처리
     */
    public void killPlayer(Player player) {
        ManhuntPlayer manhuntPlayer = getPlayer(player);
        if (manhuntPlayer != null) {
            manhuntPlayer.setDeathLocation(player.getLocation());
            manhuntPlayer.decrementLives();
            
            // 생명 소진 시 Deceased로 전환
            if (manhuntPlayer.getLives() <= 0) {
                manhuntPlayer.setRole(PlayerRole.DECEASED);
                manhuntPlayer.setAlive(false);
            }
        }
    }
    
    /**
     * 모든 플레이어 정보 출력
     */
    public String getAllPlayersInfo() {
        StringBuilder sb = new StringBuilder("§6=== 플레이어 목록 ===§r\n");
        
        for (ManhuntPlayer player : players.values()) {
            sb.append(player.getInfoString()).append("\n");
        }
        
        return sb.toString();
    }
    
    /**
     * 역할별 플레이어 정보 출력
     */
    public String getPlayersInfoByRole() {
        StringBuilder sb = new StringBuilder("§6=== 역할별 플레이어 ===§r\n");
        
        sb.append("§c러너§r: ");
        List<ManhuntPlayer> runners = getAllRunners();
        if (runners.isEmpty()) {
            sb.append("없음");
        } else {
            sb.append(runners.stream()
                    .map(p -> p.getPlayer().getName())
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("없음"));
        }
        sb.append("\n");
        
        sb.append("§b헌터§r: ");
        List<ManhuntPlayer> hunters = getAllHunters();
        if (hunters.isEmpty()) {
            sb.append("없음");
        } else {
            sb.append(hunters.stream()
                    .map(p -> p.getPlayer().getName())
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("없음"));
        }
        sb.append("\n");
        
        return sb.toString();
    }
    
    /**
     * 모든 플레이어 초기화
     */
    public void clearAll() {
        players.clear();
    }
}
