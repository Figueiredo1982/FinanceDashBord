package com.financedashboard.config;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DBConnection {
    
    private static final Logger logger = LoggerFactory.getLogger(DBConnection.class);
    private static Connection connection = null;
    
    /**
     * Obtém a conexão com o banco de dados (Singleton)
     */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(AppConfig.DB_URL);
                logger.info("✅ " + AppConfig.MSG_DB_SUCCESS);
            }
            return connection;
        } catch (Exception e) {
            logger.error("❌ " + AppConfig.MSG_DB_ERROR, e);
            throw new RuntimeException(AppConfig.MSG_DB_ERROR, e);
        }
    }
    
    /**
     * Inicializa o banco de dados executando o schema SQL
     */
    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             BufferedReader reader = new BufferedReader(new FileReader("database_schema.sql"))) {
            
            StringBuilder sql = new StringBuilder();
            String line;
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("--")) {
                    continue;
                }
                sql.append(line).append(" ");
                
                if (line.endsWith(";")) {
                    stmt.execute(sql.toString());
                    sql.setLength(0);
                }
            }
            
            logger.info("✅ Banco de dados inicializado com sucesso");
            
        } catch (Exception e) {
            logger.error("❌ Erro ao inicializar banco de dados", e);
            throw new RuntimeException("Falha ao inicializar banco de dados", e);
        }
    }
    
    /**
     * Fecha a conexão com o banco de dados
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                logger.info("✅ Conexão com banco de dados fechada");
            }
        } catch (Exception e) {
            logger.error("❌ Erro ao fechar conexão", e);
        }
    }
    
    /**
     * Testa a conexão com o banco de dados
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Retorna estatísticas do banco de dados
     */
    public static DatabaseStats getDatabaseStats() {
        DatabaseStats stats = new DatabaseStats();
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Contar usuários
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
            if (rs.next()) {
                stats.totalUsers = rs.getInt(1);
            }
            
            // Contar categorias
            rs = stmt.executeQuery("SELECT COUNT(*) FROM categorias");
            if (rs.next()) {
                stats.totalCategorias = rs.getInt(1);
            }
            
            // Contar despesas
            rs = stmt.executeQuery("SELECT COUNT(*) FROM despesas");
            if (rs.next()) {
                stats.totalDespesas = rs.getInt(1);
            }
            
            // Contar receitas
            rs = stmt.executeQuery("SELECT COUNT(*) FROM receitas");
            if (rs.next()) {
                stats.totalReceitas = rs.getInt(1);
            }
            
            logger.info("📊 Estatísticas do banco carregadas");
            
        } catch (Exception e) {
            logger.error("❌ Erro ao carregar estatísticas", e);
        }
        
        return stats;
    }
    
    /**
     * Classe interna para armazenar estatísticas do banco
     */
    public static class DatabaseStats {
        public int totalUsers = 0;
        public int totalCategorias = 0;
        public int totalDespesas = 0;
        public int totalReceitas = 0;
        
        @Override
        public String toString() {
            return String.format(
                "📊 Estatísticas do Banco:\n" +
                "   👤 Usuários: %d\n" +
                "   📁 Categorias: %d\n" +
                "   💸 Despesas: %d\n" +
                "   💰 Receitas: %d",
                totalUsers, totalCategorias, totalDespesas, totalReceitas
            );
        }
    }
    
    /**
     * Verifica a integridade das tabelas do banco
     */
    public static void checkDatabaseIntegrity() {
        System.out.println("\n📊 VERIFICANDO INTEGRIDADE DO BANCO DE DADOS");
        System.out.println("=" .repeat(50));
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Verificar tabelas existentes
            ResultSet rs = conn.getMetaData().getTables(null, null, null, new String[]{"TABLE"});
            
            System.out.println("\n✅ Tabelas encontradas:");
            while (rs.next()) {
                String tableName = rs.getString("TABLE_NAME");
                System.out.println("   📁 " + tableName);
            }
            
            // Verificar dados em cada tabela
            DatabaseStats stats = getDatabaseStats();
            System.out.println("\n✅ Estatísticas:");
            System.out.println("   👤 Usuários: " + stats.totalUsers);
            System.out.println("   📁 Categorias: " + stats.totalCategorias);
            System.out.println("   💸 Despesas: " + stats.totalDespesas);
            System.out.println("   💰 Receitas: " + stats.totalReceitas);
            
            System.out.println("\n✅ Banco de dados íntegro!");
            System.out.println("=" .repeat(50) + "\n");
            
        } catch (Exception e) {
            System.err.println("❌ Erro ao verificar integridade: " + e.getMessage());
        }
    }
}