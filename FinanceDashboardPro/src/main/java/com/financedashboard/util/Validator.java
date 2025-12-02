package com.financedashboard.util;

import java.util.regex.Pattern;

public class Validator {
    
    // Regex para validar e-mail
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );
    
    /**
     * Valida se o e-mail tem formato válido
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }
    
    /**
     * Valida se a senha tem comprimento mínimo
     */
    public static boolean isValidPassword(String password, int minLength) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        return password.length() >= minLength;
    }
    
    /**
     * Valida se a senha tem comprimento mínimo (padrão: 6 caracteres)
     */
    public static boolean isValidPassword(String password) {
        return isValidPassword(password, 6);
    }
    
    /**
     * Valida se um campo de texto não está vazio
     */
    public static boolean isNotEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }
    
    /**
     * Valida se um número é positivo
     */
    public static boolean isPositive(double value) {
        return value > 0;
    }
    /**
     * Valida se um valor monetário é válido (positivo e não nulo)
     */
    public static boolean isValidMoneyValue(Double value) {
        return value != null && value > 0;
    }

    /**
     * Valida se uma data não é nula
     */
    public static boolean isValidDate(java.time.LocalDate date) {
        return date != null;
    }

    /**
     * Valida se uma data não está no futuro
     */
    public static boolean isNotFutureDate(java.time.LocalDate date) {
        if (date == null) return false;
        return !date.isAfter(java.time.LocalDate.now());
    }

    /**
     * Valida se um ID é válido (maior que zero)
     */
    public static boolean isValidId(int id) {
        return id > 0;
    }

    /**
     * Valida se uma string tem tamanho mínimo
     */
    public static boolean hasMinLength(String text, int minLength) {
        if (text == null) return false;
        return text.trim().length() >= minLength;
    }

    /**
     * Valida se uma string tem tamanho máximo
     */
    public static boolean hasMaxLength(String text, int maxLength) {
        if (text == null) return true;
        return text.trim().length() <= maxLength;
    }
}