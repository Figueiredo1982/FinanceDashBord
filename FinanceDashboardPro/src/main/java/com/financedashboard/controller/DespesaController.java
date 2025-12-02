package com.financedashboard.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class DespesaController {
    
    // Formulário
    @FXML private Label formTitleLabel;
    @FXML private TextField descricaoField;
    @FXML private ComboBox categoriaComboBox;
    @FXML private TextField valorField;
    @FXML private DatePicker dataPicker;
    @FXML private Label messageLabel;
    @FXML private Button salvarButton;
    @FXML private Button cancelarButton;
    
    // Tabela
    @FXML private TableView despesasTable;
    @FXML private TableColumn dataColumn;
    @FXML private TableColumn categoriaColumn;
    @FXML private TableColumn descricaoColumn;
    @FXML private TableColumn valorColumn;
    @FXML private TableColumn acoesColumn;
    
    // Filtros
    @FXML private ComboBox filtroMesComboBox;
    @FXML private ComboBox filtroCategoriaComboBox;
    
    // Labels
    @FXML private Label totalLabel;
    @FXML private Label countLabel;
    @FXML private Label totalGeralLabel;
    @FXML private Label totalMesLabel;
    @FXML private Label quantidadeLabel;
    
    @FXML
    private void initialize() {
        System.out.println("✅ DespesaController inicializado");
        
        // Dados fictícios temporários
        totalLabel.setText("Total: R$ 0,00");
        countLabel.setText("0 despesas");
        totalGeralLabel.setText("R$ 0,00");
        totalMesLabel.setText("R$ 0,00");
        quantidadeLabel.setText("0");
    }
    
    @FXML
    private void handleVoltar() {
        System.out.println("🔙 Voltando para tela principal...");
        // TODO: Implementar navegação (Dia 11)
        Stage stage = (Stage) descricaoField.getScene().getWindow();
        stage.close();
    }
    
    @FXML
    private void handleSalvar() {
        System.out.println("💾 Botão Salvar clicado");
        System.out.println("   Descrição: " + descricaoField.getText());
        System.out.println("   Valor: " + valorField.getText());
        // TODO: Implementar lógica (Dia 11)
    }
    
    @FXML
    private void handleCancelar() {
        System.out.println("✖ Botão Cancelar clicado");
        // TODO: Implementar lógica (Dia 11)
    }
    
    @FXML
    private void handleFiltrar() {
        System.out.println("🔍 Filtros aplicados");
        // TODO: Implementar lógica (Dia 11)
    }
    
    @FXML
    private void handleLimparFiltros() {
        System.out.println("🔄 Limpar filtros");
        // TODO: Implementar lógica (Dia 11)
    }
}