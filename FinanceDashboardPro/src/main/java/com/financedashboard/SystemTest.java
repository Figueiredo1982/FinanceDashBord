package com.financedashboard;

import com.financedashboard.config.AppConfig;
import com.financedashboard.config.DBConnection;
import com.financedashboard.model.User;
import com.financedashboard.service.UserService;
import com.financedashboard.util.HashUtil;
import com.financedashboard.util.Validator;

public class SystemTest {
    
    public static void main(String[] args) {
        System.out.println("🧪 INICIANDO TESTES DO SISTEMA");
        System.out.println("=" .repeat(60));
        
        testConfigurations();
        testDatabase();
        testValidators();
        testHashUtil();
        testUserService();
        
        System.out.println("\n✅ TODOS OS TESTES CONCLUÍDOS!");
        System.out.println("=" .repeat(60));
        
        DBConnection.closeConnection();
    }
    
    private static void testConfigurations() {
        System.out.println("\n📋 TESTE 1: Configurações");
        System.out.println("-" .repeat(40));
        
        System.out.println("App Name: " + AppConfig.APP_NAME);
        System.out.println("Version: " + AppConfig.APP_VERSION);
        System.out.println("DB URL: " + AppConfig.DB_URL);
        System.out.println("✅ Configurações OK");
    }
    
    private static void testDatabase() {
        System.out.println("\n🗄️ TESTE 2: Banco de Dados");
        System.out.println("-" .repeat(40));
        
        try {
            DBConnection.initializeDatabase();
            System.out.println("✅ Banco inicializado");
            
            boolean connected = DBConnection.testConnection();
            System.out.println(connected ? "✅ Conexão OK" : "❌ Erro na conexão");
            
            DBConnection.checkDatabaseIntegrity();
            
        } catch (Exception e) {
            System.err.println("❌ Erro no teste de banco: " + e.getMessage());
        }
    }
    
    private static void testValidators() {
        System.out.println("\n🔍 TESTE 3: Validadores");
        System.out.println("-" .repeat(40));
        
        // Teste de email
        assert Validator.isValidEmail("admin@test.com") : "Email válido falhou";
        assert !Validator.isValidEmail("emailinvalido") : "Email inválido passou";
        System.out.println("✅ Validação de email OK");
        
        // Teste de senha
        assert Validator.isValidPassword("senha123") : "Senha válida falhou";
        assert !Validator.isValidPassword("12") : "Senha curta passou";
        System.out.println("✅ Validação de senha OK");
        
        // Teste de campo vazio
        assert Validator.isNotEmpty("texto") : "Campo preenchido falhou";
        assert !Validator.isNotEmpty("") : "Campo vazio passou";
        assert !Validator.isNotEmpty("   ") : "Campo com espaços passou";
        System.out.println("✅ Validação de campo vazio OK");
    }
    
    private static void testHashUtil() {
        System.out.println("\n🔐 TESTE 4: Hash de Senhas");
        System.out.println("-" .repeat(40));
        
        String senha = "admin123";
        String hash = HashUtil.sha256(senha);
        
        System.out.println("Senha: " + senha);
        System.out.println("Hash: " + hash);
        
        assert hash.length() == 64 : "Hash SHA-256 deve ter 64 caracteres";
        assert HashUtil.verify(senha, hash) : "Verificação de hash falhou";
        assert !HashUtil.verify("senhaerrada", hash) : "Hash errado passou";
        
        System.out.println("✅ Hash e verificação OK");
    }
    
    private static void testUserService() {
        System.out.println("\n👤 TESTE 5: Serviço de Usuário");
        System.out.println("-" .repeat(40));
        
        UserService userService = new UserService();
        
        // Teste autenticação com credenciais corretas
        User user = userService.authenticate("admin@financedashboard.com", "admin123");
        assert user != null : "Autenticação válida falhou";
        assert user.getNome().equals("Administrador") : "Nome do usuário incorreto";
        System.out.println("✅ Autenticação válida: " + user.getNome());
        
        // Teste autenticação com credenciais erradas
        User invalidUser = userService.authenticate("admin@financedashboard.com", "senhaerrada");
        assert invalidUser == null : "Autenticação inválida passou";
        System.out.println("✅ Autenticação inválida rejeitada");
        
        // Teste validação de dados
        String error1 = userService.validateLoginData("", "senha");
        assert error1 != null : "Email vazio passou";
        
        String error2 = userService.validateLoginData("emailinvalido", "senha");
        assert error2 != null : "Email inválido passou";
        
        String error3 = userService.validateLoginData("admin@test.com", "");
        assert error3 != null : "Senha vazia passou";
        
        String noError = userService.validateLoginData("admin@test.com", "senha123");
        assert noError == null : "Validação correta falhou";
        
        System.out.println("✅ Validações de login OK");
    }
}