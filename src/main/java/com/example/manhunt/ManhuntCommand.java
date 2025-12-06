package com.example.manhunt;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import com.example.manhunt.player.PlayerRole;
import com.example.manhunt.player.PlayerManager;

public class ManhuntCommand implements CommandExecutor {
    
    private final ManhuntPlugin plugin;
    
    public ManhuntCommand(ManhuntPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, 
                            @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cThis command can only be executed by players!");
            return false;
        }
        
        Player player = (Player) sender;
        
        if (args.length == 0) {
            sendHelpMessage(player);
            return false;
        }
        
        String subcommand = args[0].toLowerCase();
        PlayerManager playerManager = plugin.getPlayerManager();
        
        switch (subcommand) {
            case "join":
                return handleJoinCommand(player, playerManager);
            case "leave":
                return handleLeaveCommand(player, playerManager);
            case "role":
                return handleRoleCommand(player, playerManager, args);
            case "list":
                return handleListCommand(player, playerManager);
            case "status":
                return handleStatusCommand(player, plugin);
            case "start":
                return handleStartCommand(player, plugin);
            case "pause":
                return handlePauseCommand(player, plugin);
            case "resume":
                return handleResumeCommand(player, plugin);
            case "reset":
                return handleResetCommand(player, plugin);
            case "config":
                return handleConfigCommand(player, plugin, args);
            case "admin.menu":
                return handleAdminMenuCommand(player);
            case "admin.team":
                return handleAdminTeamCommand(player, playerManager, args);
            case "admin.kick":
                return handleAdminKickCommand(player, playerManager, args);
            case "menu":
                com.example.manhunt.gui.MenuManager.openMainMenu(player);
                return true;
            case "help":
                sendHelpMessage(player);
                return true;
            default:
                player.sendMessage("§c알 수 없는 명령어입니다!");
                sendHelpMessage(player);
                return false;
        }
    }
    
    private boolean handleJoinCommand(Player player, PlayerManager playerManager) {
        if (playerManager.hasPlayer(player)) {
            player.sendMessage("§c이미 게임에 참가했습니다!");
            return false;
        }
        
        playerManager.addPlayer(player, PlayerRole.SPECTATOR);
        player.sendMessage("§a게임에 참가했습니다!");
        plugin.getServer().broadcastMessage("§6" + player.getName() + "§f가 게임에 참가했습니다!");
        
        return true;
    }
    
    private boolean handleLeaveCommand(Player player, PlayerManager playerManager) {
        if (!playerManager.hasPlayer(player)) {
            player.sendMessage("§c게임에 참가하지 않았습니다!");
            return false;
        }
        
        playerManager.removePlayer(player);
        player.sendMessage("§a게임에서 탈퇴했습니다!");
        plugin.getServer().broadcastMessage("§6" + player.getName() + "§f가 게임에서 탈퇴했습니다!");
        
        return true;
    }
    
    private boolean handleRoleCommand(Player player, PlayerManager playerManager, String[] args) {
        if (!playerManager.hasPlayer(player)) {
            player.sendMessage("§c먼저 게임에 참가해야 합니다!");
            return false;
        }
        
        if (args.length < 2) {
            player.sendMessage("§c사용법: /manhunt role <runner|hunter|spectator>");
            return false;
        }
        
        PlayerRole newRole = PlayerRole.fromString(args[1]);
        if (newRole == null) {
            player.sendMessage("§c유효하지 않은 역할입니다!");
            return false;
        }
        
        playerManager.changePlayerRole(player, newRole);
        player.sendMessage("§a역할이 " + newRole.getFormattedName() + "§a로 변경되었습니다!");
        
        return true;
    }
    
    private boolean handleListCommand(Player player, PlayerManager playerManager) {
        player.sendMessage(playerManager.getPlayersInfoByRole());
        return true;
    }
    
    private boolean handleStatusCommand(Player player, ManhuntPlugin plugin) {
        player.sendMessage("§6=== 게임 상태 ===§r");
        player.sendMessage("상태: " + plugin.getGameState().getFormattedName());
        player.sendMessage("전체 플레이어: " + plugin.getPlayerManager().getAllPlayers().size());
        
        return true;
    }
    
    private boolean handleStartCommand(Player player, ManhuntPlugin plugin) {
        if (!player.hasPermission("manhunt.admin")) {
            player.sendMessage("§c권한이 없습니다!");
            return false;
        }
        
        plugin.getGameManager().startGame();
        return true;
    }
    
    private boolean handleStopCommand(Player player, ManhuntPlugin plugin) {
        if (!player.hasPermission("manhunt.admin")) {
            player.sendMessage("§c권한이 없습니다!");
            return false;
        }
        
        plugin.getGameManager().stopGame();
        return true;
    }
    
    private boolean handlePauseCommand(Player player, ManhuntPlugin plugin) {
        if (!player.hasPermission("manhunt.admin")) {
            player.sendMessage("§c권한이 없습니다!");
            return false;
        }
        
        plugin.getGameManager().pauseGame();
        return true;
    }
    
    private boolean handleResumeCommand(Player player, ManhuntPlugin plugin) {
        if (!player.hasPermission("manhunt.admin")) {
            player.sendMessage("§c권한이 없습니다!");
            return false;
        }
        
        plugin.getGameManager().resumeGame();
        return true;
    }
    
    private boolean handleResetCommand(Player player, ManhuntPlugin plugin) {
        if (!player.hasPermission("manhunt.admin")) {
            player.sendMessage("§c권한이 없습니다!");
            return false;
        }
        
        plugin.getGameManager().resetGame();
        return true;
    }
    
    private boolean handleConfigCommand(Player player, ManhuntPlugin plugin, String[] args) {
        if (!player.hasPermission("manhunt.config")) {
            player.sendMessage("§c권한이 없습니다!");
            return false;
        }
        
        if (args.length < 2) {
            player.sendMessage("§c사용법: /manhunt config <get|set> [key] [value]");
            return false;
        }
        
        String action = args[1].toLowerCase();
        
        if (action.equals("get")) {
            player.sendMessage(plugin.getConfigManager().getAllConfigInfo());
            return true;
        } else if (action.equals("set")) {
            if (args.length < 4) {
                player.sendMessage("§c사용법: /manhunt config set <key> <value>");
                return false;
            }
            
            String key = args[2];
            String value = args[3];
            
            try {
                if (key.equals("duration")) {
                    int duration = Integer.parseInt(value);
                    plugin.getConfigManager().getGameConfig().setGameDuration(duration);
                    plugin.getConfigManager().saveConfig();
                    player.sendMessage("§a게임 시간이 " + duration + "분으로 설정되었습니다!");
                } else {
                    player.sendMessage("§c알 수 없는 설정 키입니다!");
                }
            } catch (NumberFormatException e) {
                player.sendMessage("§c숫자 형식이 올바르지 않습니다!");
            }
            
            return true;
        } else {
            player.sendMessage("§c사용법: /manhunt config <get|set>");
            return false;
        }
    }
    
    private void sendHelpMessage(Player player) {
        player.sendMessage("§6=== Minecraft Manhunt 도움말 ===§r");
        player.sendMessage("§a/manhunt menu§r - 게임 메뉴 열기");
        player.sendMessage("§a/manhunt join§r - 게임 참가");
        player.sendMessage("§a/manhunt leave§r - 게임 탈퇴");
        player.sendMessage("§a/manhunt role <역할>§r - 역할 변경");
        player.sendMessage("§a/manhunt list§r - 플레이어 목록");
        player.sendMessage("§a/manhunt status§r - 게임 상태");
        player.sendMessage("§a/manhunt start§r - 게임 시작 (관리자)");
        player.sendMessage("§a/manhunt stop§r - 게임 종료 (관리자)");
        player.sendMessage("§a/manhunt pause§r - 게임 일시정지 (관리자)");
        player.sendMessage("§a/manhunt resume§r - 게임 재개 (관리자)");
        player.sendMessage("§a/manhunt reset§r - 게임 초기화 (관리자)");
        player.sendMessage("§a/manhunt config <get|set>§r - 설정 관리 (관리자)");
        player.sendMessage("§a/manhunt admin.menu§r - 관리자 메뉴 (관리자)");
        player.sendMessage("§a/manhunt admin.team <플레이어> <역할>§r - 플레이어 팀 변경 (관리자)");
        player.sendMessage("§a/manhunt admin.kick <플레이어>§r - 플레이어 추방 (관리자)");
    }
    
    /**
     * v1.1 신규: 관리자 메뉴 열기
     */
    private boolean handleAdminMenuCommand(Player player) {
        // 관리자 권한 확인
        if (!com.example.manhunt.util.PermissionUtil.canAccessAdminMenu(player)) {
            player.sendMessage("§c권한이 없습니다!");
            return false;
        }
        
        player.sendMessage("§a관리자 메뉴를 준비 중입니다...");
        // TODO: AdminMenuManager.openAdminMenu(player) 호출 (Phase 3에서 구현)
        return true;
    }
    
    /**
     * v1.1 신규: 플레이어 팀 강제 변경
     */
    private boolean handleAdminTeamCommand(Player player, PlayerManager playerManager, String[] args) {
        // 관리자 권한 확인
        if (!com.example.manhunt.util.PermissionUtil.canManageTeam(player)) {
            player.sendMessage("§c권한이 없습니다!");
            return false;
        }
        
        if (args.length < 3) {
            player.sendMessage("§c사용법: /manhunt admin.team <플레이어> <역할>");
            return false;
        }
        
        String targetPlayerName = args[1];
        String roleName = args[2].toLowerCase();
        
        // 대상 플레이어 찾기
        Player targetPlayer = plugin.getServer().getPlayer(targetPlayerName);
        if (targetPlayer == null) {
            player.sendMessage("§c플레이어 \"" + targetPlayerName + "\"를 찾을 수 없습니다!");
            return false;
        }
        
        // 역할 파싱
        PlayerRole newRole;
        try {
            newRole = PlayerRole.fromString(roleName);
        } catch (IllegalArgumentException e) {
            player.sendMessage("§c유효하지 않은 역할입니다! (runner, hunter, spectator, deceased)");
            return false;
        }
        
        // 게임에 참가되어 있지 않으면 먼저 추가
        if (!playerManager.hasPlayer(targetPlayer)) {
            playerManager.addPlayer(targetPlayer, newRole);
        } else {
            // 이미 참가한 경우 역할만 변경
            playerManager.changePlayerRole(targetPlayer, newRole);
        }
        
        player.sendMessage("§a" + targetPlayer.getName() + "의 역할을 " + newRole.getFormattedName() + "§a로 변경했습니다!");
        targetPlayer.sendMessage("§6관리자가 당신의 역할을 " + newRole.getFormattedName() + "§6로 변경했습니다!");
        
        return true;
    }
    
    /**
     * v1.1 신규: 플레이어 추방
     */
    private boolean handleAdminKickCommand(Player player, PlayerManager playerManager, String[] args) {
        // 관리자 권한 확인
        if (!com.example.manhunt.util.PermissionUtil.canManageTeam(player)) {
            player.sendMessage("§c권한이 없습니다!");
            return false;
        }
        
        if (args.length < 2) {
            player.sendMessage("§c사용법: /manhunt admin.kick <플레이어>");
            return false;
        }
        
        String targetPlayerName = args[1];
        Player targetPlayer = plugin.getServer().getPlayer(targetPlayerName);
        
        if (targetPlayer == null) {
            player.sendMessage("§c플레이어 \"" + targetPlayerName + "\"를 찾을 수 없습니다!");
            return false;
        }
        
        if (!playerManager.hasPlayer(targetPlayer)) {
            player.sendMessage("§c플레이어 \"" + targetPlayerName + "\"는 게임에 참가하지 않았습니다!");
            return false;
        }
        
        playerManager.removePlayer(targetPlayer);
        player.sendMessage("§a" + targetPlayer.getName() + "을(를) 게임에서 추방했습니다!");
        targetPlayer.sendMessage("§c관리자가 당신을 게임에서 추방했습니다!");
        
        return true;
    }
}
