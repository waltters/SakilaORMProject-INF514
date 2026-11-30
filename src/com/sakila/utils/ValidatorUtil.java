package com.sakila.utils;

import java.util.regex.Pattern;

public final class ValidatorUtil {

    private static final Pattern DATE_PATTERN = Pattern.compile("^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^(\\+?1[-.\\s]?)?\\(?\\d{3}\\)?[-.\\s]?\\d{3}[-.\\s]?\\d{4}$");
    private static final Pattern ID_PATTERN = Pattern.compile("^(\\d{3}-\\d{7}-\\d{1}|\\d{3}-\\d{2}-\\d{4})$");
    private static final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-ZÁÉÍÓÚáéíóúÑñ\\s]{2,45}$");

    private ValidatorUtil() {}

    public static boolean isValidDate(String date) {
        return date != null && DATE_PATTERN.matcher(date).matches();
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }

    public static boolean isValidIdDocument(String id) {
        return id != null && ID_PATTERN.matcher(id).matches();
    }

    public static boolean isValidName(String name) {
        return name != null && NAME_PATTERN.matcher(name).matches();
    }
}
