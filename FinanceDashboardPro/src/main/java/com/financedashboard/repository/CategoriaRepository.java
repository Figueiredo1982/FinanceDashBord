package com.financedashboard.repository;

import com.financedashboard.config.DBConnection;
import com.financedashboard.model.Categoria;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepository {
    
    private static final Logger logger = LoggerFactory.getLogger(CategoriaRepository.class);
    
    /**
     * Busca todas as categorias de um tipo (DESPESA ou RECEITA)
     */
    public List<Categoria> findByTipo(String tipo) {
        String sql = "SELECT id, nome, tipo, cor FROM categorias WHERE tipo = ? ORDER BY nome";
        
        List<Categoria> categorias = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, tipo);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt("id"));
                categoria.setNome(rs.getString("nome"));
                categoria.setTipo(rs.getString("tipo"));
                categoria.setCor(rs.getString("cor"));
                categorias.add(categoria);
            }
            
            logger.info("✅ " + categorias.size() + " categorias encontradas do tipo: " + tipo);
            return categorias;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao buscar categorias", e);
            throw new RuntimeException("Erro ao buscar categorias", e);
        }
    }
    
    /**
     * Busca uma categoria pelo ID
     */
    public Categoria findById(int id) {
        String sql = "SELECT id, nome, tipo, cor FROM categorias WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt("id"));
                categoria.setNome(rs.getString("nome"));
                categoria.setTipo(rs.getString("tipo"));
                categoria.setCor(rs.getString("cor"));
                return categoria;
            }
            
            return null;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao buscar categoria por ID", e);
            throw new RuntimeException("Erro ao buscar categoria", e);
        }
    }
    
    /**
     * Lista todas as categorias
     */
    public List<Categoria> findAll() {
        String sql = "SELECT id, nome, tipo, cor FROM categorias ORDER BY tipo, nome";
        
        List<Categoria> categorias = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt("id"));
                categoria.setNome(rs.getString("nome"));
                categoria.setTipo(rs.getString("tipo"));
                categoria.setCor(rs.getString("cor"));
                categorias.add(categoria);
            }
            
            return categorias;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao listar categorias", e);
            throw new RuntimeException("Erro ao listar categorias", e);
        }
    }
}