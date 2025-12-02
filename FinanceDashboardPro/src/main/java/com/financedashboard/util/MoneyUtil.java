package com.financedashboard.util;

import java.text.NumberFormat;
import java.util.Locale;

public class MoneyUtil {
    
    private static final Locale LOCALE_BR = new Locale("pt", "BR");
    private static final NumberFormat CURRENCY_FORMAT = NumberFormat.getCurrencyInstance(LOCALE_BR);
    
    /**
     * Formata um valor como moeda brasileira (R$ 1.234,56)
     */
    public static String format(double value) {
        return CURRENCY_FORMAT.format(value);
    }
    
    /**
     * Formata um valor como moeda brasileira sem o símbolo (1.234,56)
     */
    public static String formatWithoutSymbol(double value) {
        return String.format(LOCALE_BR, "%.2f", value);
    }
    
    /**
     * Converte uma string em double (aceita vírgula e ponto)
     */
    public static Double parse(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        
        try {
            // Remove espaços, R$ e pontos de milhar
            String cleaned = value.trim()
                .replace("R$", "")
                .replace(" ", "")
                .replace(".", "");
            
            // Substitui vírgula por ponto
            cleaned = cleaned.replace(",", ".");
            
            return Double.parseDouble(cleaned);
            
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valor monetário inválido: " + value);
        }
    }
    
    /**
     * Verifica se um valor monetário é válido
     */
    public static boolean isValid(String value) {
        try {
            Double parsed = parse(value);
            return parsed != null && parsed > 0;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Arredonda um valor para 2 casas decimais
     */
    public static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}