package com.financedashboard.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtil {
    
    // Formatadores padrão
    private static final DateTimeFormatter FORMATTER_BR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATTER_ISO = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    /**
     * Formata uma data no padrão brasileiro (dd/MM/yyyy)
     */
    public static String formatToBrazilian(LocalDate date) {
        if (date == null) return "";
        return date.format(FORMATTER_BR);
    }
    
    /**
     * Formata uma data no padrão ISO (yyyy-MM-dd)
     */
    public static String formatToISO(LocalDate date) {
        if (date == null) return "";
        return date.format(FORMATTER_ISO);
    }
    
    /**
     * Converte string no formato brasileiro para LocalDate
     */
    public static LocalDate parseFromBrazilian(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr, FORMATTER_BR);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida. Use o formato dd/MM/yyyy");
        }
    }
    
    /**
     * Converte string no formato ISO para LocalDate
     */
    public static LocalDate parseFromISO(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr, FORMATTER_ISO);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida. Use o formato yyyy-MM-dd");
        }
    }
    
    /**
     * Retorna a data de hoje
     */
    public static LocalDate today() {
        return LocalDate.now();
    }
    
    /**
     * Retorna o primeiro dia do mês atual
     */
    public static LocalDate firstDayOfMonth() {
        return LocalDate.now().withDayOfMonth(1);
    }
    
    /**
     * Retorna o último dia do mês atual
     */
    public static LocalDate lastDayOfMonth() {
        LocalDate now = LocalDate.now();
        return now.withDayOfMonth(now.lengthOfMonth());
    }
    
    /**
     * Retorna o primeiro dia do ano atual
     */
    public static LocalDate firstDayOfYear() {
        return LocalDate.now().withDayOfYear(1);
    }
    
    /**
     * Verifica se uma data está no mês atual
     */
    public static boolean isCurrentMonth(LocalDate date) {
        if (date == null) return false;
        LocalDate now = LocalDate.now();
        return date.getMonth() == now.getMonth() && date.getYear() == now.getYear();
    }
    
    /**
     * Verifica se uma data está no ano atual
     */
    public static boolean isCurrentYear(LocalDate date) {
        if (date == null) return false;
        return date.getYear() == LocalDate.now().getYear();
    }
}