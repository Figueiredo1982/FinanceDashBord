package com.financedashboard.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashUtil {
    
    /**
     * Gera o hash SHA-256 de uma string
     */
    public static String sha256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes());
            
            // Converter bytes para hexadecimal
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            
            return hexString.toString();
            
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Erro ao gerar hash SHA-256", e);
        }
    }
    
    /**
     * Verifica se uma senha corresponde ao hash
     */
    public static boolean verify(String password, String hash) {
        return sha256(password).equals(hash);
    }
    
    /**
     * Método para testar a classe
     */
    public static void main(String[] args) {
        String senha = "admin123";
        String hash = sha256(senha);
        
        System.out.println("Senha: " + senha);
        System.out.println("Hash: " + hash);
        System.out.println("Verificação: " + verify(senha, hash));
    }
}