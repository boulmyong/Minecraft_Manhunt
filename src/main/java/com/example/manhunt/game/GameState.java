package com.example.manhunt.game;

/**
 * 게임의 상태를 정의하는 열거형
 */
public enum GameState {
    WAITING("대기", "§7"),
    RUNNING("진행 중", "§a"),
    PAUSED("일시정지", "§e"),
    ENDED("종료", "§c");

    private final String displayName;
    private final String colorCode;

    GameState(String displayName, String colorCode) {
        this.displayName = displayName;
        this.colorCode = colorCode;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getColorCode() {
        return colorCode;
    }

    /**
     * 색상이 적용된 상태명 반환
     */
    public String getFormattedName() {
        return colorCode + displayName + "§r";
    }

    /**
     * 문자열로부터 상태 찾기
     */
    public static GameState fromString(String value) {
        try {
            return GameState.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
