package com.devtiro.pickup_game.util;

import com.devtiro.pickup_game.domain.entities.PlayerType;

public class PlayerTypeMapperUtil {

    private PlayerTypeMapperUtil() {} // utility class, no instantiation

    public static String toString(PlayerType type) {
        return type == null ? null : type.name();
    }

    public static PlayerType fromString(String s) {
        if (s == null || s.isBlank()) return null;
        return PlayerType.valueOf(s.trim());
    }
}
