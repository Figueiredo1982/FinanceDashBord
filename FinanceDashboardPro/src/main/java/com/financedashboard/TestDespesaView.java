package com.financedashboard;

import com.financedashboard.config.AppConfig;
import com.financedashboard.config.DBConnection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestDespesaView extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            System.out.println("🧪 Testando tela de Despesas");
            
            // Inicializar banco
            DBConnection.initializeDatabase();
            
            // Carregar FXML
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource(AppConfig.getFXMLPath(AppConfig.DESPESA_FXML))
            );
            Parent root = loader.load();
            
            // Criar cena
            Scene scene = new Scene(root, 1200, 700);
            scene.getStylesheets().add(
                getClass().getResource(AppConfig.getCSSPath("style.css")).toExternalForm()
            );
            
            // Configurar janela
            primaryStage.setTitle("FinanceDashboardPro - Despesas (TESTE)");
            primaryStage.setScene(scene);
            primaryStage.show();
            
            System.out.println("✅ Tela de despesas carregada");
            
        } catch (Exception e) {
            System.err.println("❌ Erro ao carregar tela: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void stop() {
        DBConnection.closeConnection();
    }

    public static void main(String[] args) {
        launch(args);
    }
}