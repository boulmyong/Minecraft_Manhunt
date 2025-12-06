package com.example.manhunt;

import org.bukkit.plugin.java.JavaPlugin;
import com.example.manhunt.player.PlayerManager;
import com.example.manhunt.game.GameState;
import com.example.manhunt.game.GameManager;
import com.example.manhunt.config.ConfigManager;
import com.example.manhunt.command.ManhuntTabCompleter;
import com.example.manhunt.gui.AdminMenuManager;
import com.example.manhunt.gui.AdminInventoryClickListener;

public class ManhuntPlugin extends JavaPlugin {

    private static ManhuntPlugin instance;
    private PlayerManager playerManager;
    private GameManager gameManager;
    private ConfigManager configManager;
    private GameState currentGameState;

    @Override
    public void onEnable() {
        instance = this;
        
        // 플레이어 매니저 초기화
        playerManager = new PlayerManager();
        
        // 게임 매니저 초기화
        gameManager = new GameManager(this);
        
        // 설정 매니저 초기화
        configManager = new ConfigManager(this);
        
        // 게임 상태 초기화
        currentGameState = GameState.WAITING;
        
        getLogger().info("§a=== Minecraft Manhunt Plugin 활성화 ===§r");
        getLogger().info("버전: " + getDescription().getVersion());
        getLogger().info("플레이어 매니저 초기화됨");
        getLogger().info("게임 매니저 초기화됨");
        getLogger().info("설정 매니저 초기화됨");
        
        // Register commands
        this.getCommand("manhunt").setExecutor(new ManhuntCommand(this));
        this.getCommand("manhunt").setTabCompleter(new ManhuntTabCompleter());
        
        // Register events
        getServer().getPluginManager().registerEvents(new ManhuntListener(this), this);
        getServer().getPluginManager().registerEvents(
            new com.example.manhunt.listener.PlayerEventListener(this), this);
        getServer().getPluginManager().registerEvents(
            new com.example.manhunt.chat.ChatListener(this), this);
        getServer().getPluginManager().registerEvents(
            new com.example.manhunt.listener.PlayerDamageListener(this), this);
        getServer().getPluginManager().registerEvents(
            new com.example.manhunt.listener.BlockBreakListener(this), this);
        getServer().getPluginManager().registerEvents(
            new com.example.manhunt.gui.InventoryClickListener(this), this);
        getServer().getPluginManager().registerEvents(
            new AdminInventoryClickListener(AdminMenuManager.getInstance(), playerManager, gameManager, configManager), this);
        
        getLogger().info("§a모든 시스템이 준비되었습니다!§r");
    }

    @Override
    public void onDisable() {
        // 플레이어 데이터 정리
        if (playerManager != null) {
            playerManager.clearAll();
        }
        
        getLogger().info("§c=== Minecraft Manhunt Plugin 비활성화 ===§r");
    }

    /**
     * 플러그인 인스턴스 반환
     */
    public static ManhuntPlugin getInstance() {
        return instance;
    }

    /**
     * 플레이어 매니저 반환
     */
    public PlayerManager getPlayerManager() {
        return playerManager;
    }

    /**
     * 게임 매니저 반환
     */
    public GameManager getGameManager() {
        return gameManager;
    }

    /**
     * 설정 매니저 반환
     */
    public ConfigManager getConfigManager() {
        return configManager;
    }

    /**
     * 게임 상태 반환
     */
    public GameState getGameState() {
        return currentGameState;
    }

    /**
     * 게임 상태 변경
     */
    public void setGameState(GameState newState) {
        this.currentGameState = newState;
        getLogger().info("게임 상태 변경: " + newState.getFormattedName());
    }
}
