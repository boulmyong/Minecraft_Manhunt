package com.example.manhunt.config;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import com.example.manhunt.ManhuntPlugin;
import java.io.File;
import java.io.IOException;

/**
 * 설정 파일을 관리하는 클래스
 */
public class ConfigManager {
    
    private final ManhuntPlugin plugin;
    private File configFile;
    private FileConfiguration config;
    private GameConfig gameConfig;
    
    public ConfigManager(ManhuntPlugin plugin) {
        this.plugin = plugin;
        this.gameConfig = new GameConfig();
        loadConfig();
    }
    
    /**
     * 설정 파일 로드
     */
    public void loadConfig() {
        configFile = new File(plugin.getDataFolder(), "config.yml");
        
        // 데이터 폴더 생성
        if (!plugin.getDataFolder().exists()) {
            plugin.getDataFolder().mkdirs();
        }
        
        // 설정 파일이 없으면 생성
        if (!configFile.exists()) {
            plugin.saveResource("config.yml", false);
        }
        
        config = YamlConfiguration.loadConfiguration(configFile);
        parseConfig();
        
        plugin.getLogger().info("설정 파일이 로드되었습니다: " + configFile.getAbsolutePath());
    }
    
    /**
     * 설정 파일 파싱
     */
    private void parseConfig() {
        // Game 설정
        gameConfig.setGameDuration(config.getInt("game.duration", 30));
        gameConfig.setHunterDefaultLives(config.getInt("game.hunter_default_lives", 3));
        gameConfig.setRunnerDefaultLives(config.getInt("game.runner_default_lives", 1));
        gameConfig.setWorldBorderEnabled(config.getBoolean("game.world_border.enabled", true));
        gameConfig.setWorldBorderSize(config.getInt("game.world_border.size", 1000));
        
        // Chat 설정
        gameConfig.setDeceasedChatEnabled(config.getBoolean("chat.deceased_chat_enabled", true));
        gameConfig.setTeamChatEnabled(config.getBoolean("chat.team_chat_enabled", true));
        
        // Features 설정
        gameConfig.setShowGameTimer(config.getBoolean("features.show_game_timer", true));
        gameConfig.setShowPlayerList(config.getBoolean("features.show_player_list", true));
        gameConfig.setShowStatistics(config.getBoolean("features.show_statistics", true));
        gameConfig.setShowWarnings(config.getBoolean("features.show_warnings", true));
    }
    
    /**
     * 설정 저장
     */
    public void saveConfig() {
        try {
            // 설정값 업데이트
            config.set("game.duration", gameConfig.getGameDuration());
            config.set("game.hunter_default_lives", gameConfig.getHunterDefaultLives());
            config.set("game.runner_default_lives", gameConfig.getRunnerDefaultLives());
            config.set("game.world_border.enabled", gameConfig.isWorldBorderEnabled());
            config.set("game.world_border.size", gameConfig.getWorldBorderSize());
            
            config.set("chat.deceased_chat_enabled", gameConfig.isDeceasedChatEnabled());
            config.set("chat.team_chat_enabled", gameConfig.isTeamChatEnabled());
            
            config.set("features.show_game_timer", gameConfig.isShowGameTimer());
            config.set("features.show_player_list", gameConfig.isShowPlayerList());
            config.set("features.show_statistics", gameConfig.isShowStatistics());
            config.set("features.show_warnings", gameConfig.isShowWarnings());
            
            config.save(configFile);
            plugin.getLogger().info("설정 파일이 저장되었습니다!");
        } catch (IOException e) {
            plugin.getLogger().severe("설정 파일 저장 실패: " + e.getMessage());
        }
    }
    
    /**
     * 게임 설정 객체 반환
     */
    public GameConfig getGameConfig() {
        return gameConfig;
    }
    
    /**
     * 설정값 조회
     */
    public String getConfigValue(String key) {
        Object value = config.get(key);
        return value != null ? value.toString() : "설정되지 않음";
    }
    
    /**
     * 설정값 설정
     */
    public void setConfigValue(String key, Object value) {
        config.set(key, value);
        saveConfig();
    }
    
    /**
     * 모든 설정 출력
     */
    public String getAllConfigInfo() {
        StringBuilder sb = new StringBuilder("§6=== 게임 설정 ===§r\n");
        sb.append(gameConfig.getConfigInfo()).append("\n");
        sb.append("Deceased 채팅: ").append(gameConfig.isDeceasedChatEnabled() ? "활성화" : "비활성화").append("\n");
        sb.append("팀 채팅: ").append(gameConfig.isTeamChatEnabled() ? "활성화" : "비활성화").append("\n");
        
        return sb.toString();
    }
}
