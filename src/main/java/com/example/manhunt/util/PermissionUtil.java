package com.example.manhunt.util;

import org.bukkit.entity.Player;

/**
 * 권한 검증 유틸리티
 * 
 * v1.1에서 확장되어 세분화된 권한 검증을 지원합니다.
 * 권한 계층:
 * - manhunt.admin: 관리자 (모든 권한)
 * - manhunt.play: 일반 플레이어 (기본 권한)
 * - manhunt.config: 설정 관리 (OP 전용)
 */
public class PermissionUtil {
    
    /**
     * 플레이어가 특정 권한을 가지고 있는지 확인
     */
    public static boolean hasPermission(Player player, String permission) {
        return player.hasPermission(permission);
    }
    
    /**
     * 플레이어가 관리자인지 확인 (manhunt.admin)
     */
    public static boolean isAdmin(Player player) {
        return player.hasPermission("manhunt.admin") || player.isOp();
    }
    
    /**
     * 플레이어가 게임에 참가할 수 있는지 확인 (manhunt.play)
     */
    public static boolean canPlay(Player player) {
        return player.hasPermission("manhunt.play");
    }
    
    /**
     * 플레이어가 설정을 변경할 수 있는지 확인 (manhunt.config)
     */
    public static boolean canConfig(Player player) {
        return player.hasPermission("manhunt.config") || player.isOp();
    }
    
    /**
     * 플레이어가 관리자 메뉴에 접근할 수 있는지 확인 (v1.1)
     * 관리자(OP)만 접근 가능
     */
    public static boolean canAccessAdminMenu(Player player) {
        return player.hasPermission("manhunt.admin.menu") || player.isOp();
    }
    
    /**
     * 플레이어가 게임을 제어할 수 있는지 확인 (v1.1)
     * 게임 시작/종료/일시정지/재개 가능
     */
    public static boolean canControlGame(Player player) {
        return player.hasPermission("manhunt.admin.control") || player.isOp();
    }
    
    /**
     * 플레이어가 다른 플레이어의 팀을 변경할 수 있는지 확인 (v1.1)
     * 플레이어 팀 강제 변경/추방 가능
     */
    public static boolean canManageTeam(Player player) {
        return player.hasPermission("manhunt.admin.manage") || player.isOp();
    }
    
    /**
     * 플레이어가 자신의 팀을 변경할 수 있는지 확인
     * 게임에 참가하고 있는지 확인
     */
    public static boolean canChangeOwnRole(Player player) {
        return player.hasPermission("manhunt.play.menu");
    }
    
    /**
     * 플레이어가 게임에서 참가/탈퇴할 수 있는지 확인 (v1.1)
     */
    public static boolean canJoinLeaveGame(Player player) {
        return hasPermission(player, "manhunt.play.join") && hasPermission(player, "manhunt.play.leave");
    }
    
    /**
     * 플레이어가 설정을 조회할 수 있는지 확인 (v1.1)
     */
    public static boolean canGetConfig(Player player) {
        return player.hasPermission("manhunt.config.get") || player.isOp();
    }
    
    /**
     * 플레이어가 설정을 수정할 수 있는지 확인 (v1.1)
     */
    public static boolean canSetConfig(Player player) {
        return player.hasPermission("manhunt.config.set") || player.isOp();
    }
    
    /**
     * 플레이어가 설정을 재로드할 수 있는지 확인 (v1.1)
     */
    public static boolean canReloadConfig(Player player) {
        return player.hasPermission("manhunt.config.reload") || player.isOp();
    }
}
