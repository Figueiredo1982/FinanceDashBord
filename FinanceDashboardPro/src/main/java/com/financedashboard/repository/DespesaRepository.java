package com.financedashboard.repository;

import com.financedashboard.config.DBConnection;
import com.financedashboard.model.Despesa;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DespesaRepository {
    
    private static final Logger logger = LoggerFactory.getLogger(DespesaRepository.class);
    
    /**
     * Insere uma nova despesa no banco
     */
    public boolean insert(Despesa despesa) {
        String sql = "INSERT INTO despesas (user_id, categoria_id, valor, descricao, data) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, despesa.getUserId());
            stmt.setInt(2, despesa.getCategoriaId());
            stmt.setDouble(3, despesa.getValor());
            stmt.setString(4, despesa.getDescricao());
            stmt.setDate(5, Date.valueOf(despesa.getData()));
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                // SQLite: Buscar o último ID inserido
                String lastIdSql = "SELECT last_insert_rowid()";
                try (PreparedStatement lastIdStmt = conn.prepareStatement(lastIdSql);
                     ResultSet rs = lastIdStmt.executeQuery()) {
                    if (rs.next()) {
                        despesa.setId(rs.getInt(1));
                    }
                }
                logger.info("✅ Despesa inserida: ID=" + despesa.getId());
                return true;
            }
            
            return false;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao inserir despesa", e);
            throw new RuntimeException("Erro ao inserir despesa", e);
        }
    }
    
    /**
     * Atualiza uma despesa existente
     */
    public boolean update(Despesa despesa) {
        String sql = "UPDATE despesas SET categoria_id = ?, valor = ?, descricao = ?, data = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, despesa.getCategoriaId());
            stmt.setDouble(2, despesa.getValor());
            stmt.setString(3, despesa.getDescricao());
            stmt.setDate(4, Date.valueOf(despesa.getData()));
            stmt.setInt(5, despesa.getId());
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                logger.info("✅ Despesa atualizada: ID=" + despesa.getId());
                return true;
            }
            
            return false;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao atualizar despesa", e);
            throw new RuntimeException("Erro ao atualizar despesa", e);
        }
    }
    
    /**
     * Deleta uma despesa pelo ID
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM despesas WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                logger.info("✅ Despesa deletada: ID=" + id);
                return true;
            }
            
            return false;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao deletar despesa", e);
            throw new RuntimeException("Erro ao deletar despesa", e);
        }
    }
    
    /**
     * Busca uma despesa pelo ID
     */
    public Despesa findById(int id) {
        String sql = "SELECT d.*, c.nome as categoria_nome " +
                     "FROM despesas d " +
                     "LEFT JOIN categorias c ON d.categoria_id = c.id " +
                     "WHERE d.id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToDespesa(rs);
            }
            
            return null;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao buscar despesa por ID", e);
            throw new RuntimeException("Erro ao buscar despesa", e);
        }
    }
    
    /**
     * Lista todas as despesas de um usuário
     */
    public List<Despesa> findByUserId(int userId) {
        String sql = "SELECT d.*, c.nome as categoria_nome " +
                     "FROM despesas d " +
                     "LEFT JOIN categorias c ON d.categoria_id = c.id " +
                     "WHERE d.user_id = ? " +
                     "ORDER BY d.data DESC, d.id DESC";
        
        List<Despesa> despesas = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                despesas.add(mapResultSetToDespesa(rs));
            }
            
            logger.info("✅ " + despesas.size() + " despesas encontradas para usuário ID=" + userId);
            return despesas;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao listar despesas", e);
            throw new RuntimeException("Erro ao listar despesas", e);
        }
    }
    
    /**
     * Lista despesas de um usuário filtradas por categoria
     */
    public List<Despesa> findByUserIdAndCategoria(int userId, int categoriaId) {
        String sql = "SELECT d.*, c.nome as categoria_nome " +
                     "FROM despesas d " +
                     "LEFT JOIN categorias c ON d.categoria_id = c.id " +
                     "WHERE d.user_id = ? AND d.categoria_id = ? " +
                     "ORDER BY d.data DESC, d.id DESC";
        
        List<Despesa> despesas = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            stmt.setInt(2, categoriaId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                despesas.add(mapResultSetToDespesa(rs));
            }
            
            return despesas;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao listar despesas por categoria", e);
            throw new RuntimeException("Erro ao listar despesas", e);
        }
    }
    
    /**
     * Lista despesas de um usuário em um período
     */
    public List<Despesa> findByUserIdAndPeriodo(int userId, LocalDate dataInicio, LocalDate dataFim) {
        String sql = "SELECT d.*, c.nome as categoria_nome " +
                     "FROM despesas d " +
                     "LEFT JOIN categorias c ON d.categoria_id = c.id " +
                     "WHERE d.user_id = ? AND d.data BETWEEN ? AND ? " +
                     "ORDER BY d.data DESC, d.id DESC";
        
        List<Despesa> despesas = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            stmt.setDate(2, Date.valueOf(dataInicio));
            stmt.setDate(3, Date.valueOf(dataFim));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                despesas.add(mapResultSetToDespesa(rs));
            }
            
            return despesas;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao listar despesas por período", e);
            throw new RuntimeException("Erro ao listar despesas", e);
        }
    }
    
    /**
     * Calcula o total de despesas de um usuário
     */
    public double calcularTotalByUserId(int userId) {
        String sql = "SELECT COALESCE(SUM(valor), 0) as total FROM despesas WHERE user_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getDouble("total");
            }
            
            return 0.0;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao calcular total de despesas", e);
            throw new RuntimeException("Erro ao calcular total", e);
        }
    }
    
    /**
     * Conta quantas despesas um usuário tem
     */
    public int countByUserId(int userId) {
        String sql = "SELECT COUNT(*) as total FROM despesas WHERE user_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("total");
            }
            
            return 0;
            
        } catch (Exception e) {
            logger.error("❌ Erro ao contar despesas", e);
            throw new RuntimeException("Erro ao contar despesas", e);
        }
    }
    
    /**
     * Mapeia ResultSet para objeto Despesa
     */
    private Despesa mapResultSetToDespesa(ResultSet rs) throws SQLException {
        Despesa despesa = new Despesa();
        despesa.setId(rs.getInt("id"));
        despesa.setUserId(rs.getInt("user_id"));
        despesa.setCategoriaId(rs.getInt("categoria_id"));
        despesa.setCategoriaNome(rs.getString("categoria_nome"));
        despesa.setValor(rs.getDouble("valor"));
        despesa.setDescricao(rs.getString("descricao"));
        
        Date data = rs.getDate("data");
        if (data != null) {
            despesa.setData(data.toLocalDate());
        }
        
        Timestamp dataCriacao = rs.getTimestamp("data_criacao");
        if (dataCriacao != null) {
            despesa.setDataCriacao(dataCriacao.toLocalDateTime());
        }
        
        return despesa;
    }
}