package com.example.inventorymanagement.util;

import com.example.inventorymanagement.exception.BadRequestException;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Map;

public final class RequestUtil {

    private RequestUtil() {
    }

    public static double requireDouble(Map<String, Object> body, String key) {
        Object value = body == null ? null : body.get(key);
        if (!(value instanceof Number)) {
            throw new BadRequestException("'" + key + "' is required and must be a number");
        }
        return ((Number) value).doubleValue();
    }

    public static int requireInt(Map<String, Object> body, String key) {
        Object value = body == null ? null : body.get(key);
        if (!(value instanceof Number)) {
            throw new BadRequestException("'" + key + "' is required and must be a number");
        }
        return ((Number) value).intValue();
    }

    public static String requireString(Map<String, Object> body, String key) {
        Object value = body == null ? null : body.get(key);
        if (!(value instanceof String) || ((String) value).isBlank()) {
            throw new BadRequestException("'" + key + "' is required");
        }
        return ((String) value).trim();
    }

    public static String optionalString(Map<String, Object> body, String key) {
        Object value = body == null ? null : body.get(key);
        if (value instanceof String && !((String) value).isBlank()) {
            return ((String) value).trim();
        }
        return null;
    }

    public static LocalDate requireDate(Map<String, Object> body, String key) {
        String text = requireString(body, key);
        try {
            return LocalDate.parse(text);
        } catch (DateTimeParseException ex) {
            throw new BadRequestException("'" + key + "' must be a date in yyyy-MM-dd format");
        }
    }
}
