package com.devon.building.enums;

import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

@Getter
public enum RentType {
    TANG_TRET("Tang Tret"),
    NGUYEN_CAN("Nguyen Can"),
    NOI_THAT("Noi That");

    private final String name;

    RentType(String name) {
        this.name = name;
    }

    public static Map<String, String> getTypeCode() {
        Map<String, String> type = new LinkedHashMap<>();
        for (RentType t : RentType.values()) {
            type.put(t.toString(), t.name);
        }
        return type;
    }

    public static Optional<RentType> parse(String raw) {
        if (raw == null || raw.isBlank()) {
            return Optional.empty();
        }
        String code = raw.trim().toUpperCase(Locale.ROOT).replace(' ', '_');
        try {
            return Optional.of(RentType.valueOf(code));
        } catch (IllegalArgumentException ex) {
            return Optional.empty();
        }
    }
}
