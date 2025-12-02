package com.financedashboard.controller;

import com.financedashboard.model.User;
import com.financedashboard.service.UserService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class LoginController {
    
    @FXML
    private TextField emailField;
    
    @FXML
    private PasswordField passwordField;
    
    @FXML
    private Button loginButton;
    
    @FXML
    private Label errorLabel;
    
    private UserService userService;
    
    @FXML
    private void initialize() {
        userService = new UserService();
        System.out.println("✅ LoginController inicializado");
        
        // Adicionar listener para limpar erro ao digitar
        emailField.textProperty().addListener((obs, old, newVal) -> hideError());
        passwordField.textProperty().addListener((obs, old, newVal) -> hideError());
    }
    
    @FXML
    private void handleLogin() {
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        
        System.out.println("🔐 Tentativa de login...");
        System.out.println("   Email: " + email);
        
        // Validar dados
        String validationError = userService.validateLoginData(email, password);
        if (validationError != null) {
            showError(validationError);
            return;
        }
        
        // Desabilitar botão durante autenticação
        loginButton.setDisable(true);
        
        // Tentar autenticar
        User user = userService.authenticate(email, password);
        
        if (user != null) {
            System.out.println("✅ Login bem-sucedido!");
            System.out.println("   Usuário: " + user.getNome());
            System.out.println("   ID: " + user.getId());
            
            // Navegar para tela principal
            openMainScreen(user);
            
        } else {
            System.out.println("❌ Falha no login");
            showError("E-mail ou senha incorretos");
            loginButton.setDisable(false);
        }
    }

    /**
     * Abre a tela principal
     */
    private void openMainScreen(User user) {
        try {
            // Carregar FXML da tela principal
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.financedashboard/view/main.fxml"));
            Parent root = loader.load();
            
            // Obter o controller e passar o usuário
            MainController mainController = loader.getController();
            mainController.setUser(user);
            
            // Criar nova cena
            Scene scene = new Scene(root, 1200, 700);
            scene.getStylesheets().add(getClass().getResource("/com.financedashboard/css/style.css").toExternalForm());
            
            // Obter o Stage atual e trocar a cena
            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("FinanceDashboardPro - Painel Principal");
            stage.centerOnScreen();
            
            System.out.println("✅ Tela principal carregada");
            
        } catch (Exception e) {
            System.err.println("❌ Erro ao abrir tela principal: " + e.getMessage());
            e.printStackTrace();
            showError("Erro ao carregar tela principal");
            loginButton.setDisable(false);
        }
    }
    
    private void showError(String message) {
        errorLabel.setText("❌ " + message);
        errorLabel.setStyle("-fx-text-fill: #E74C3C; -fx-background-color: rgba(231, 76, 60, 0.1); " +
                           "-fx-background-radius: 5; -fx-padding: 10; " +
                           "-fx-border-color: #E74C3C; -fx-border-radius: 5; -fx-border-width: 1;");
        errorLabel.setVisible(true);
    }
    
    private void showSuccess(String message) {
        errorLabel.setText("✅ " + message);
        errorLabel.setStyle("-fx-text-fill: #2ECC71; -fx-background-color: rgba(46, 204, 113, 0.1); " +
                           "-fx-background-radius: 5; -fx-padding: 10; " +
                           "-fx-border-color: #2ECC71; -fx-border-radius: 5; -fx-border-width: 1;");
        errorLabel.setVisible(true);
    }
    
    private void hideError() {
        errorLabel.setVisible(false);
    }
}