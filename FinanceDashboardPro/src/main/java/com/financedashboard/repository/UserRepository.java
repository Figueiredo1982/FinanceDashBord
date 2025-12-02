package com.financedashboard.repository;

import com.financedashboard.config.DBConnection;
import com.financedashboard.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserRepository {
    
    private static final Logger logger = LoggerFactory.getLogger(UserRepository.class);
    
    /**
     * Busca usuário por e-mail
     */
    public User findByEmail(String email) {
        String sql = "SELECT id, nome, email, senha_hash FROM users WHERE email = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setNome(rs.getString("nome"));
                user.setEmail(rs.getString("email"));
                user.setSenhaHash(rs.getString("senha_hash"));
                
                logger.info("✅ Usuário encontrado: " + email);
                return user;
            }
            
            logger.warn("⚠️ Usuário não encontrado: " + email);
            return null;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao buscar usuário: " + email, e);
            throw new RuntimeException("Erro ao buscar usuário", e);
        }
    }
    
    /**
     * Busca usuário por ID
     */
    public User findById(int id) {
        String sql = "SELECT id, nome, email, senha_hash FROM users WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setNome(rs.getString("nome"));
                user.setEmail(rs.getString("email"));
                user.setSenhaHash(rs.getString("senha_hash"));
                
                return user;
            }
            
            return null;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao buscar usuário por ID: " + id, e);
            throw new RuntimeException("Erro ao buscar usuário", e);
        }
    }
    
    /**
     * Verifica se o e-mail já existe no banco
     */
    public boolean emailExists(String email) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
            return false;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao verificar e-mail: " + email, e);
            throw new RuntimeException("Erro ao verificar e-mail", e);
        }
    }
}