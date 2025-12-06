package com.example.manhunt.player;

/**
 * 플레이어의 역할을 정의하는 열거형
 */
public enum PlayerRole {
    RUNNER("러너", "§c"),
    HUNTER("헌터", "§b"),
    SPECTATOR("관전자", "§7"),
    DECEASED("사망", "§8");

    private final String displayName;
    private final String colorCode;

    PlayerRole(String displayName, String colorCode) {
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
     * 색상이 적용된 역할명 반환
     */
    public String getFormattedName() {
        return colorCode + displayName + "§r";
    }

    /**
     * 문자열로부터 역할 찾기
     */
    public static PlayerRole fromString(String value) {
        try {
            return PlayerRole.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
