package com.financedashboard.controller;

import com.financedashboard.config.AppConfig;
import com.financedashboard.model.User;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class MainController {
    
    @FXML
    private Label userNameLabel;
    
    @FXML
    private Label welcomeLabel;
    
    @FXML
    private Label totalDespesasLabel;
    
    @FXML
    private Label countDespesasLabel;
    
    @FXML
    private Label totalReceitasLabel;
    
    @FXML
    private Label countReceitasLabel;
    
    @FXML
    private Label saldoLabel;
    
    @FXML
    private Label statusLabel;
    
    private User currentUser;
    
    @FXML
    private void initialize() {
        System.out.println("✅ MainController inicializado");
        loadDashboardData();
    }
    
    /**
     * Define o usuário logado
     */
    public void setUser(User user) {
        this.currentUser = user;
        userNameLabel.setText("👤 " + user.getNome());
        welcomeLabel.setText("Bem-vindo, " + user.getNome() + "!");
        
        System.out.println("✅ Usuário definido: " + user.getNome());
    }
    
    /**
     * Carrega os dados do dashboard
     */
    private void loadDashboardData() {
        // Por enquanto, dados fictícios
        // Na Semana 2 vamos buscar dados reais do banco
        totalDespesasLabel.setText("R$ 0,00");
        countDespesasLabel.setText("0 lançamentos");
        
        totalReceitasLabel.setText("R$ 0,00");
        countReceitasLabel.setText("0 lançamentos");
        
        saldoLabel.setText("R$ 0,00");
        
        statusLabel.setText("✅ Sistema operacional");
    }
    
    // ========================================
    // HANDLERS DE MENU
    // ========================================
    
    @FXML
    private void handleNovaDespesa() {
        showInfo("Módulo de Despesas", "Esta funcionalidade será implementada na Semana 2!");
    }
    
    @FXML
    private void handleNovaReceita() {
        showInfo("Módulo de Receitas", "Esta funcionalidade será implementada na Semana 3!");
    }
    
    @FXML
    private void handleRelatorios() {
        showInfo("Módulo de Relatórios", "Esta funcionalidade será implementada na Semana 4!");
    }
    
    @FXML
    private void handleCategorias() {
        showInfo("Gerenciar Categorias", "Esta funcionalidade será implementada na Semana 3!");
    }
    
    @FXML
    private void handleConfiguracoes() {
        showInfo("Configurações", "Em desenvolvimento...");
    }
    
    @FXML
    private void handleExportar() {
        showInfo("Exportar Dados", "Em desenvolvimento...");
    }
    
    @FXML
    private void handleSobre() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sobre");
        alert.setHeaderText(AppConfig.APP_NAME);
        alert.setContentText(
            "Versão: " + AppConfig.APP_VERSION + "\n" +
            "Autor: " + AppConfig.APP_AUTHOR + "\n\n" +
            "Sistema de Gestão Financeira Desktop\n" +
            "Desenvolvido com JavaFX + JDBC"
        );
        alert.showAndWait();
    }
    
    @FXML
    private void handleSair() {
        handleLogout();
    }
    
    @FXML
    private void handleLogout() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar Saída");
        alert.setHeaderText("Deseja realmente sair?");
        alert.setContentText("Você será desconectado do sistema.");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                System.out.println("👋 Logout realizado");
                Platform.exit();
            }
        });
    }
    
    // ========================================
    // MÉTODOS AUXILIARES
    // ========================================
    
    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}