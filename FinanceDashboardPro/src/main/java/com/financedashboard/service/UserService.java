package com.financedashboard.service;

import com.financedashboard.model.User;
import com.financedashboard.repository.UserRepository;
import com.financedashboard.util.HashUtil;
import com.financedashboard.util.Validator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserService {
    
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;
    
    public UserService() {
        this.userRepository = new UserRepository();
    }
    
    /**
     * Autentica um usuário
     * @return User se autenticação bem-sucedida, null caso contrário
     */
    public User authenticate(String email, String password) {
        
        // Validar campos vazios
        if (!Validator.isNotEmpty(email) || !Validator.isNotEmpty(password)) {
            logger.warn("⚠️ Tentativa de login com campos vazios");
            return null;
        }
        
        // Validar formato do e-mail
        if (!Validator.isValidEmail(email)) {
            logger.warn("⚠️ Tentativa de login com e-mail inválido: " + email);
            return null;
        }
        
        // Buscar usuário no banco
        User user = userRepository.findByEmail(email);
        
        if (user == null) {
            logger.warn("⚠️ Usuário não encontrado: " + email);
            return null;
        }
        
        // Verificar senha
        String passwordHash = HashUtil.sha256(password);
        
        if (!passwordHash.equals(user.getSenhaHash())) {
            logger.warn("⚠️ Senha incorreta para usuário: " + email);
            return null;
        }
        
        logger.info("✅ Login bem-sucedido: " + email);
        return user;
    }
    
    /**
     * Valida os dados de login
     */
    public String validateLoginData(String email, String password) {
        if (!Validator.isNotEmpty(email)) {
            return "Por favor, digite seu e-mail";
        }
        
        if (!Validator.isValidEmail(email)) {
            return "E-mail inválido";
        }
        
        if (!Validator.isNotEmpty(password)) {
            return "Por favor, digite sua senha";
        }
        
        if (!Validator.isValidPassword(password, 3)) {
            return "Senha muito curta";
        }
        
        return null; // Sem erros
    }
}