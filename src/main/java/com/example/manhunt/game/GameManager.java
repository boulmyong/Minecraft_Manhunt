package com.example.manhunt.game;

import com.example.manhunt.ManhuntPlugin;
import com.example.manhunt.player.PlayerManager;

/**
 * 게임 전체를 관리하는 클래스
 */
public class GameManager {
    
    private final ManhuntPlugin plugin;
    private GameSession currentSession;
    private GameTimer gameTimer;
    private long gameDuration; // 밀리초 단위
    
    public GameManager(ManhuntPlugin plugin) {
        this.plugin = plugin;
        this.gameDuration = 1800000; // 기본값: 30분
    }
    
    /**
     * 게임 시작
     */
    public void startGame() {
        if (currentSession != null && currentSession.isRunning()) {
            plugin.getServer().broadcastMessage("§c이미 게임이 진행 중입니다!§r");
            return;
        }
        
        PlayerManager playerManager = plugin.getPlayerManager();
        
        // Runner가 없으면 게임 시작 불가
        if (playerManager.getAllRunners().isEmpty()) {
            plugin.getServer().broadcastMessage("§c러너가 없어서 게임을 시작할 수 없습니다!§r");
            return;
        }
        
        // 새로운 게임 세션 생성
        currentSession = new GameSession(playerManager, gameDuration);
        currentSession.setState(GameState.RUNNING);
        
        // 게임 타이머 시작
        gameTimer = new GameTimer(plugin, currentSession);
        gameTimer.start();
        gameTimer.startWarningTimer();
        
        // 게임 상태 업데이트
        plugin.setGameState(GameState.RUNNING);
        
        // 브로드캐스트
        plugin.getServer().broadcastMessage("§a§l=== 게임 시작! ===§r");
        plugin.getServer().broadcastMessage(
            "§a러너 수: " + playerManager.getAllRunners().size() +
            " | 헌터 수: " + playerManager.getAllHunters().size()
        );
        plugin.getServer().broadcastMessage(
            "§a게임 시간: " + (gameDuration / 60000) + "분"
        );
    }
    
    /**
     * 게임 중지
     */
    public void stopGame() {
        if (currentSession == null || !currentSession.isRunning()) {
            plugin.getServer().broadcastMessage("§c진행 중인 게임이 없습니다!§r");
            return;
        }
        
        if (gameTimer != null) {
            gameTimer.stop();
        }
        
        currentSession.setState(GameState.ENDED);
        plugin.setGameState(GameState.ENDED);
        
        plugin.getServer().broadcastMessage("§c§l게임이 중지되었습니다!§r");
    }
    
    /**
     * 게임 일시정지
     */
    public void pauseGame() {
        if (currentSession == null || !currentSession.isRunning()) {
            plugin.getServer().broadcastMessage("§c진행 중인 게임이 없습니다!§r");
            return;
        }
        
        if (gameTimer != null) {
            gameTimer.stop();
        }
        
        currentSession.setState(GameState.PAUSED);
        plugin.setGameState(GameState.PAUSED);
        
        plugin.getServer().broadcastMessage("§e§l게임이 일시정지되었습니다!§r");
    }
    
    /**
     * 게임 재개
     */
    public void resumeGame() {
        if (currentSession == null || currentSession.getState() != GameState.PAUSED) {
            plugin.getServer().broadcastMessage("§c일시정지된 게임이 없습니다!§r");
            return;
        }
        
        currentSession.setState(GameState.RUNNING);
        gameTimer = new GameTimer(plugin, currentSession);
        gameTimer.start();
        
        plugin.setGameState(GameState.RUNNING);
        
        plugin.getServer().broadcastMessage("§a§l게임이 재개되었습니다!§r");
    }
    
    /**
     * 게임 초기화
     */
    public void resetGame() {
        if (gameTimer != null) {
            gameTimer.stop();
        }
        
        currentSession = null;
        plugin.setGameState(GameState.WAITING);
        plugin.getPlayerManager().clearAll();
        
        plugin.getServer().broadcastMessage("§6게임이 초기화되었습니다!§r");
    }
    
    /**
     * 현재 게임 세션 반환
     */
    public GameSession getCurrentSession() {
        return currentSession;
    }
    
    /**
     * 게임 진행 여부
     */
    public boolean isGameRunning() {
        return currentSession != null && currentSession.isRunning();
    }
    
    /**
     * 게임 지속시간 설정 (분 단위)
     */
    public void setGameDuration(int minutes) {
        this.gameDuration = minutes * 60000L;
        plugin.getLogger().info("게임 지속시간 설정: " + minutes + "분");
    }
    
    /**
     * 게임 지속시간 조회 (분 단위)
     */
    public int getGameDuration() {
        return (int) (gameDuration / 60000);
    }
    
    /**
     * 승리 조건 확인
     */
    public void checkWinCondition() {
        if (!isGameRunning()) {
            return;
        }
        
        PlayerManager playerManager = currentSession.getPlayerManager();
        
        // 모든 Runner가 Deceased인지 확인
        if (playerManager.getAliveRunners().isEmpty()) {
            endGame("§bHeadter 팀이 승리했습니다!§r");
            return;
        }
        
        // 모든 Hunter가 Deceased인지 확인
        if (playerManager.getAliveHunters().isEmpty()) {
            endGame("§c러너 팀이 승리했습니다!§r");
            return;
        }
    }
    
    /**
     * 게임 종료 처리
     */
    private void endGame(String winMessage) {
        stopGame();
        plugin.getServer().broadcastMessage("§a§l=== 게임 종료! ===§r");
        plugin.getServer().broadcastMessage(winMessage);
    }
}
