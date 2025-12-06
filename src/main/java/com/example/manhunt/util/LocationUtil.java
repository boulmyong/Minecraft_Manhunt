package com.example.manhunt.util;

import org.bukkit.Location;

/**
 * 위치 관련 유틸리티
 */
public class LocationUtil {
    
    /**
     * 두 위치 사이의 거리 계산
     */
    public static double distance(Location loc1, Location loc2) {
        if (!loc1.getWorld().equals(loc2.getWorld())) {
            return Double.MAX_VALUE;
        }
        return loc1.distance(loc2);
    }
    
    /**
     * 두 위치가 같은 청크에 있는지 확인
     */
    public static boolean isSameChunk(Location loc1, Location loc2) {
        return loc1.getChunk().equals(loc2.getChunk());
    }
    
    /**
     * 위치 문자열로 변환
     */
    public static String locationToString(Location loc) {
        if (loc == null) {
            return "알 수 없음";
        }
        return String.format("%s (%.1f, %.1f, %.1f)",
            loc.getWorld().getName(),
            loc.getX(), loc.getY(), loc.getZ());
    }
    
    /**
     * 위치 정보 출력 (짧음)
     */
    public static String getShortLocationInfo(Location loc) {
        if (loc == null) {
            return "N/A";
        }
        return String.format("(%.0f, %.0f, %.0f)", loc.getX(), loc.getY(), loc.getZ());
    }
}
