package com.dospax.aqua.person.domain.util;

public interface StringSanitizer {
    static String text(String value) {
        value = value.strip();
        value = value.replaceAll("\\s", "_");
        return value.toUpperCase();
    }

    static String digits(String value) {
        return value.replaceAll("[\\s\\-]", "");
    }
}
