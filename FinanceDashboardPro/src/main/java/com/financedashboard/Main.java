package com.financedashboard;

import com.financedashboard.config.AppConfig;
import com.financedashboard.config.DBConnection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            System.out.println("🚀 Iniciando " + AppConfig.getAppInfo());
            
            // Inicializar banco de dados
            DBConnection.initializeDatabase();
            System.out.println("✅ Banco de dados inicializado");
            
            // Carregar tela de login
            FXMLLoader loader = new FXMLLoader(getClass().getResource(AppConfig.getFXMLPath(AppConfig.LOGIN_FXML)));
            Parent root = loader.load();
            
            // Criar cena com CSS
            Scene scene = new Scene(root, 400, 600);
            scene.getStylesheets().add(getClass().getResource(AppConfig.getCSSPath("style.css")).toExternalForm());
            
            // Configurar janela
            primaryStage.setTitle(AppConfig.APP_NAME + " - Login");
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);
            primaryStage.show();
            
            System.out.println("✅ Tela de login carregada com sucesso!");
            
        } catch (Exception e) {
            System.err.println("❌ ERRO ao carregar aplicação: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void stop() {
        DBConnection.closeConnection();
        System.out.println("👋 Aplicação encerrada");
    }

    public static void main(String[] args) {
        launch(args);
    }
}