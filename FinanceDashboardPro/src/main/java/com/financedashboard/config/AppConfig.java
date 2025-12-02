package com.financedashboard.config;

public class AppConfig {
    
    // Informações da aplicação
    public static final String APP_NAME = "FinanceDashboardPro";
    public static final String APP_VERSION = "1.0.0";
    public static final String APP_AUTHOR = "Seu Nome";
    
    // Configurações de banco de dados
    public static final String DB_FILE = "finance.db";
    public static final String DB_URL = "jdbc:sqlite:" + DB_FILE;
    
    // Configurações de interface
    public static final int WINDOW_WIDTH = 1200;
    public static final int WINDOW_HEIGHT = 700;
    public static final int WINDOW_MIN_WIDTH = 800;
    public static final int WINDOW_MIN_HEIGHT = 600;
    
    // Paths de recursos
    public static final String FXML_PATH = "/com.financedashboard/view/";
    public static final String CSS_PATH = "/com.financedashboard/css/";
    public static final String ICONS_PATH = "/com.financedashboard/icons/";
    
    // Nomes dos arquivos FXML
    public static final String LOGIN_FXML = "login.fxml";
    public static final String MAIN_FXML = "main.fxml";
    public static final String DESPESA_FXML = "despesa.fxml";
    public static final String RECEITA_FXML = "receita.fxml";
    public static final String RELATORIO_FXML = "relatorios.fxml";
    
    // Configurações de segurança
    public static final String HASH_ALGORITHM = "SHA-256";
    public static final int SESSION_TIMEOUT_MINUTES = 30;
    
    // Configurações de formato
    public static final String DATE_FORMAT = "dd/MM/yyyy";
    public static final String DATETIME_FORMAT = "dd/MM/yyyy HH:mm:ss";
    public static final String CURRENCY_SYMBOL = "R$";
    
    // Cores do tema (HEX)
    public static final String PRIMARY_COLOR = "#2C3E50";
    public static final String SECONDARY_COLOR = "#34495E";
    public static final String SUCCESS_COLOR = "#2ECC71";
    public static final String DANGER_COLOR = "#E74C3C";
    public static final String WARNING_COLOR = "#F39C12";
    public static final String INFO_COLOR = "#3498DB";
    
    // Mensagens do sistema
    public static final String MSG_DB_SUCCESS = "Conexão com banco estabelecida";
    public static final String MSG_DB_ERROR = "Erro ao conectar ao banco de dados";
    public static final String MSG_LOGIN_SUCCESS = "Login realizado com sucesso";
    public static final String MSG_LOGIN_ERROR = "Usuário ou senha inválidos";
    
    /**
     * Retorna o caminho completo de um arquivo FXML
     */
    public static String getFXMLPath(String fileName) {
        return FXML_PATH + fileName;
    }
    
    /**
     * Retorna o caminho completo de um arquivo CSS
     */
    public static String getCSSPath(String fileName) {
        return CSS_PATH + fileName;
    }
    
    /**
     * Retorna o caminho completo de um ícone
     */
    public static String getIconPath(String fileName) {
        return ICONS_PATH + fileName;
    }
    
    /**
     * Retorna informações completas da aplicação
     */
    public static String getAppInfo() {
        return APP_NAME + " v" + APP_VERSION + " - " + APP_AUTHOR;
    }
}