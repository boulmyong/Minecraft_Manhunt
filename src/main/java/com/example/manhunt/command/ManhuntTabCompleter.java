package com.example.manhunt.command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * /manhunt 명령어의 자동완성(Tab Completion) 기능을 제공합니다.
 * 
 * 기능:
 * - 사용자가 TAB 키를 누를 때 가능한 명령어 자동 제시
 * - 권한에 따라 표시되는 명령어 제한
 * - 파라미터별 자동완성 지원
 * 
 * @author ManhuntPlugin
 * @version 1.1.0
 */
public class ManhuntTabCompleter implements TabCompleter {

    /**
     * 일반 플레이어가 사용 가능한 명령어 목록
     */
    private static final List<String> PLAYER_COMMANDS = Arrays.asList(
        "help",
        "join",
        "leave",
        "role",
        "list",
        "status",
        "menu"
    );

    /**
     * 관리자(OP)만 사용 가능한 명령어 목록
     */
    private static final List<String> ADMIN_COMMANDS = Arrays.asList(
        "start",
        "stop",
        "pause",
        "resume",
        "reset",
        "config",
        "admin.menu",
        "admin.team",
        "admin.kick"
    );

    /**
     * role 명령어의 파라미터 목록 (역할)
     */
    private static final List<String> ROLE_PARAMETERS = Arrays.asList(
        "runner",
        "hunter",
        "spectator"
    );

    /**
     * config 명령어의 서브커맨드
     */
    private static final List<String> CONFIG_SUBCOMMANDS = Arrays.asList(
        "get",
        "set",
        "reload",
        "list"
    );

    /**
     * admin.team 명령어의 역할 파라미터
     */
    private static final List<String> ADMIN_TEAM_ROLES = Arrays.asList(
        "runner",
        "hunter",
        "spectator",
        "deceased"
    );

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        // 명령어가 /manhunt가 아니면 무시
        if (!command.getName().equalsIgnoreCase("manhunt")) {
            return new ArrayList<>();
        }

        // 인자가 없으면 메인 명령어 목록 반환
        if (args.length == 0) {
            return getMainCommands(sender);
        }

        // 첫 번째 인자가 부분적으로 입력된 경우
        if (args.length == 1) {
            return getMainCommandCompletions(sender, args[0]);
        }

        // 두 번째 이상의 인자는 첫 번째 명령어에 따라 처리
        String firstArg = args[0].toLowerCase();

        switch (firstArg) {
            case "role":
                return getRoleCompletions(args);
            case "config":
                return getConfigCompletions(sender, args);
            case "admin.team":
                return getAdminTeamCompletions(args);
            case "admin.kick":
                return getPlayerCompletions(args);
            default:
                return new ArrayList<>();
        }
    }

    /**
     * 권한에 따라 사용 가능한 메인 명령어 목록을 반환합니다.
     */
    private List<String> getMainCommands(CommandSender sender) {
        List<String> commands = new ArrayList<>(PLAYER_COMMANDS);

        // OP 권한이 있으면 관리자 명령어도 추가
        if (sender.isOp() || sender.hasPermission("manhunt.admin")) {
            commands.addAll(ADMIN_COMMANDS);
        }

        return commands;
    }

    /**
     * 입력된 부분 문자열에 따라 일치하는 메인 명령어를 반환합니다.
     */
    private List<String> getMainCommandCompletions(CommandSender sender, String partial) {
        List<String> completions = new ArrayList<>();
        List<String> availableCommands = getMainCommands(sender);

        String lowerPartial = partial.toLowerCase();
        for (String cmd : availableCommands) {
            if (cmd.startsWith(lowerPartial)) {
                completions.add(cmd);
            }
        }

        return completions;
    }

    /**
     * /manhunt role [역할] 명령어의 자동완성
     */
    private List<String> getRoleCompletions(String[] args) {
        if (args.length != 2) {
            return new ArrayList<>();
        }

        List<String> completions = new ArrayList<>();
        String partial = args[1].toLowerCase();

        for (String role : ROLE_PARAMETERS) {
            if (role.startsWith(partial)) {
                completions.add(role);
            }
        }

        return completions;
    }

    /**
     * /manhunt config [서브커맨드] 명령어의 자동완성
     */
    private List<String> getConfigCompletions(CommandSender sender, String[] args) {
        // 관리자 권한 확인
        if (!sender.isOp() && !sender.hasPermission("manhunt.config")) {
            return new ArrayList<>();
        }

        if (args.length != 2) {
            return new ArrayList<>();
        }

        List<String> completions = new ArrayList<>();
        String partial = args[1].toLowerCase();

        for (String subCmd : CONFIG_SUBCOMMANDS) {
            if (subCmd.startsWith(partial)) {
                completions.add(subCmd);
            }
        }

        return completions;
    }

    /**
     * /manhunt admin.team [플레이어] [역할] 명령어의 자동완성
     */
    private List<String> getAdminTeamCompletions(String[] args) {
        // admin.team [플레이어] [역할] 형식
        if (args.length == 2) {
            // 두 번째 인자 = 플레이어 이름
            return getPlayerCompletions(args);
        } else if (args.length == 3) {
            // 세 번째 인자 = 역할
            return getRoleCompletions(args);
        }

        return new ArrayList<>();
    }

    /**
     * 온라인 플레이어 목록 기반 자동완성
     * 게임에 참여하고 있는 플레이어만 반환합니다.
     */
    private List<String> getPlayerCompletions(String[] args) {
        int partialIndex = args.length - 1;
        String partial = args[partialIndex].toLowerCase();

        List<String> completions = new ArrayList<>();
        
        for (Player player : org.bukkit.Bukkit.getOnlinePlayers()) {
            String name = player.getName();
            if (name.toLowerCase().startsWith(partial)) {
                completions.add(name);
            }
        }

        return completions;
    }
}
