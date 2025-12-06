package com.example.manhunt.gui;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import com.example.manhunt.player.PlayerManager;
import com.example.manhunt.game.GameManager;
import com.example.manhunt.config.ConfigManager;
import com.example.manhunt.util.MessageUtil;

/**
 * 관리자 인벤토리 클릭 이벤트 핸들러
 * 
 * 기능:
 * - 관리자 메뉴에서의 클릭 이벤트 처리
 * - 페이지 네비게이션 처리
 * - 메뉴 항목별 기능 실행
 * 
 * 처리 메뉴:
 * - AdminMenu: 메인 관리자 메뉴
 * - PlayerManagementMenu: 플레이어 관리
 * - GameSettingsMenu: 게임 설정
 * - GameStatusMenu: 게임 현황
 * - GameControlMenu: 게임 제어
 * 
 * @author ManhuntPlugin
 * @version 1.1.0
 */
public class AdminInventoryClickListener implements Listener {
    
    private final AdminMenuManager adminMenuManager;
    private final PlayerManager playerManager;
    private final GameManager gameManager;
    private final ConfigManager configManager;
    
    /**
     * AdminInventoryClickListener를 생성합니다.
     */
    public AdminInventoryClickListener(AdminMenuManager adminMenuManager, 
                                       PlayerManager playerManager,
                                       GameManager gameManager,
                                       ConfigManager configManager) {
        this.adminMenuManager = adminMenuManager;
        this.playerManager = playerManager;
        this.gameManager = gameManager;
        this.configManager = configManager;
    }
    
    /**
     * 인벤토리 클릭 이벤트를 처리합니다.
     */
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();
        Inventory inventory = event.getInventory();
        int slot = event.getRawSlot();
        
        // 현재 열린 메뉴가 없으면 무시
        if (!adminMenuManager.hasOpenMenu(player)) {
            return;
        }
        
        // 인벤토리 검증
        if (!event.getView().getTitle().contains("관리") && 
            !event.getView().getTitle().contains("게임") &&
            !event.getView().getTitle().contains("플레이어")) {
            return;
        }
        
        event.setCancelled(true);
        
        // 슬롯 범위 확인
        if (slot < 0 || slot >= inventory.getSize()) {
            return;
        }
        
        AdminMenuManager.AdminMenuType menuType = adminMenuManager.getOpenMenuType(player);
        
        if (menuType == null) {
            return;
        }
        
        switch (menuType) {
            case MAIN:
                handleMainMenuClick(player, slot);
                break;
            case PLAYER_MANAGEMENT:
                handlePlayerManagementClick(player, slot);
                break;
            case GAME_SETTINGS:
                handleGameSettingsClick(player, slot);
                break;
            case GAME_STATUS:
                handleGameStatusClick(player, slot);
                break;
            case GAME_CONTROL:
                handleGameControlClick(player, slot);
                break;
        }
    }
    
    /**
     * 메인 메뉴 클릭을 처리합니다.
     */
    private void handleMainMenuClick(Player player, int slot) {
        switch (slot) {
            case 0: // 플레이어 관리
                adminMenuManager.openPlayerManagementMenu(player);
                break;
            case 1: // 게임 설정
                adminMenuManager.openGameSettingsMenu(player);
                break;
            case 2: // 게임 현황
                adminMenuManager.openGameStatusMenu(player);
                break;
            case 3: // 게임 제어
                adminMenuManager.openGameControlMenu(player);
                break;
            case 4: // 통계/로그
                MessageUtil.sendActionBar(player, "§e이 기능은 추후 구현될 예정입니다");
                break;
            case 8: // 도움말
                MessageUtil.sendActionBar(player, "§b관리자 메뉴 도움말: 각 메뉴에서 항목을 클릭하여 기능을 실행할 수 있습니다");
                break;
        }
    }
    
    /**
     * 플레이어 관리 메뉴 클릭을 처리합니다.
     */
    private void handlePlayerManagementClick(Player player, int slot) {
        if (slot == 24) {
            // 이전 페이지
            MessageUtil.sendActionBar(player, "§e이전 페이지로 이동합니다");
        } else if (slot == 25) {
            // 메인 메뉴로 돌아가기
            adminMenuManager.openAdminMenu(player);
        } else if (slot == 26) {
            // 다음 페이지
            MessageUtil.sendActionBar(player, "§e다음 페이지로 이동합니다");
        } else {
            // 플레이어 선택 (추후 구현)
            MessageUtil.sendActionBar(player, "§e플레이어 선택 기능은 추후 구현될 예정입니다");
        }
    }
    
    /**
     * 게임 설정 메뉴 클릭을 처리합니다.
     */
    private void handleGameSettingsClick(Player player, int slot) {
        switch (slot) {
            case 24: // 저장
                // 설정 저장 로직
                configManager.saveConfig();
                MessageUtil.sendActionBar(player, "§a게임 설정이 저장되었습니다");
                adminMenuManager.openAdminMenu(player);
                break;
            case 25: // 취소
                // 설정 변경 없이 돌아가기
                MessageUtil.sendActionBar(player, "§c변경 사항이 취소되었습니다");
                adminMenuManager.openAdminMenu(player);
                break;
            case 26: // 돌아가기
                adminMenuManager.openAdminMenu(player);
                break;
            default:
                // 설정 항목 클릭 (추후 구현)
                MessageUtil.sendActionBar(player, "§e설정 수정 기능은 추후 구현될 예정입니다");
                break;
        }
    }
    
    /**
     * 게임 현황 메뉴 클릭을 처리합니다.
     */
    private void handleGameStatusClick(Player player, int slot) {
        if (slot == 26) {
            // 돌아가기
            adminMenuManager.openAdminMenu(player);
        } else {
            // 팀 정보 클릭 (추후 구현)
            MessageUtil.sendActionBar(player, "§e팀 정보 상세보기는 추후 구현될 예정입니다");
        }
    }
    
    /**
     * 게임 제어 메뉴 클릭을 처리합니다.
     */
    private void handleGameControlClick(Player player, int slot) {
        switch (slot) {
            case 0: // 게임 시작
                try {
                    gameManager.startGame();
                    MessageUtil.sendActionBar(player, "§a게임이 시작되었습니다");
                } catch (Exception e) {
                    MessageUtil.sendActionBar(player, "§c게임을 시작할 수 없습니다");
                }
                break;
            case 1: // 게임 중지
                try {
                    gameManager.stopGame();
                    MessageUtil.sendActionBar(player, "§a게임이 중지되었습니다");
                } catch (Exception e) {
                    MessageUtil.sendActionBar(player, "§c게임을 중지할 수 없습니다");
                }
                break;
            case 2: // 게임 일시중지
                try {
                    gameManager.pauseGame();
                    MessageUtil.sendActionBar(player, "§a게임이 일시중지되었습니다");
                } catch (Exception e) {
                    MessageUtil.sendActionBar(player, "§c게임을 일시중지할 수 없습니다");
                }
                break;
            case 3: // 게임 재개
                try {
                    gameManager.resumeGame();
                    MessageUtil.sendActionBar(player, "§a게임이 재개되었습니다");
                } catch (Exception e) {
                    MessageUtil.sendActionBar(player, "§c게임을 재개할 수 없습니다");
                }
                break;
            case 4: // 게임 리셋
                try {
                    gameManager.resetGame();
                    MessageUtil.sendActionBar(player, "§a게임이 리셋되었습니다");
                } catch (Exception e) {
                    MessageUtil.sendActionBar(player, "§c게임을 리셋할 수 없습니다");
                }
                break;
            case 26: // 돌아가기
                adminMenuManager.openAdminMenu(player);
                break;
        }
    }
}
