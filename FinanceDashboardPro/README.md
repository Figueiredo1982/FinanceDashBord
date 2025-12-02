# 💰 FinanceDashboardPro

Sistema de Gestão Financeira Desktop desenvolvido com JavaFX + JDBC + MVC

## 📋 Sobre o Projeto

FinanceDashboardPro é uma aplicação desktop completa para gerenciamento financeiro pessoal, desenvolvida seguindo padrões profissionais de arquitetura de software.

## 🚀 Tecnologias Utilizadas

- **Java 17+**
- **JavaFX 21** - Interface gráfica
- **SQLite** - Banco de dados
- **Maven** - Gerenciamento de dependências
- **SLF4J + Logback** - Sistema de logs
- **Arquitetura MVC** - Padrão de projeto

## 📂 Estrutura do ProjetoFinanceDashboardPro/
├── src/main/java/
│   └── com.financedashboard/
│       ├── config/          # Configurações e conexão BD
│       ├── model/           # Modelos de dados
│       ├── repository/      # Acesso ao banco (DAO)
│       ├── service/         # Regras de negócio
│       ├── controller/      # Controladores JavaFX
│       └── util/            # Utilitários
│
└── src/main/resources/
└── com.financedashboard/
├── view/            # Arquivos FXML
├── css/             # Estilos CSS
└── icons/           # Ícones e imagens# 💰 FinanceDashboardPro

Sistema de Gestão Financeira Desktop desenvolvido com JavaFX + JDBC + MVC

## 📋 Sobre o Projeto

FinanceDashboardPro é uma aplicação desktop completa para gerenciamento financeiro pessoal, desenvolvida seguindo padrões profissionais de arquitetura de software.

## 🚀 Tecnologias Utilizadas

- **Java 17+**
- **JavaFX 21** - Interface gráfica
- **SQLite** - Banco de dados
- **Maven** - Gerenciamento de dependências
- **SLF4J + Logback** - Sistema de logs
- **Arquitetura MVC** - Padrão de projeto

## 📂 Estrutura do Projeto
```
FinanceDashboardPro/
├── src/main/java/
│   └── com.financedashboard/
│       ├── config/          # Configurações e conexão BD
│       ├── model/           # Modelos de dados
│       ├── repository/      # Acesso ao banco (DAO)
│       ├── service/         # Regras de negócio
│       ├── controller/      # Controladores JavaFX
│       └── util/            # Utilitários
│
└── src/main/resources/
    └── com.financedashboard/
        ├── view/            # Arquivos FXML
        ├── css/             # Estilos CSS
        └── icons/           # Ícones e imagens
```

## ✨ Funcionalidades Implementadas (Semana 1)

✅ Sistema de Login com autenticação
✅ Hash de senhas (SHA-256)
✅ Validação de dados de entrada
✅ Banco de dados SQLite com 4 tabelas
✅ Tela principal com dashboard
✅ Navegação entre telas
✅ Sistema de logout
✅ Interface moderna e responsiva

## 🎯 Funcionalidades Planejadas

### Semana 2 - Módulo de Despesas
- CRUD completo de despesas
- Listagem em tabela
- Filtros e busca

### Semana 3 - Módulo de Receitas
- CRUD completo de receitas
- Gerenciamento de categorias
- Integração com despesas

### Semana 4 - Relatórios
- Gráficos financeiros (Pizza, Barras, Linha)
- Exportação de dados
- Dashboard avançado

## 🔧 Como Executar

### Pré-requisitos
- JDK 17 ou superior
- Maven 3.6+
- Eclipse IDE (ou IntelliJ IDEA)

### Executar via Maven
```bash
mvn clean javafx:run
```

### Executar via Eclipse
1. Botão direito no projeto
2. Run As → Maven build...
3. Goals: `javafx:run`
4. Run

## 👤 Credenciais de Teste

**Email:** admin@financedashboard.com  
**Senha:** admin123

## 📊 Banco de Dados

O sistema usa SQLite com as seguintes tabelas:

- **users** - Usuários do sistema
- **categorias** - Categorias de despesas/receitas
- **despesas** - Registros de despesas
- **receitas** - Registros de receitas

## 📝 Licença

Projeto educacional - Livre para uso e modificação

## 👨‍💻 Autor

Desenvolvido como projeto de aprendizado de JavaFX e arquitetura MVC

---

**Versão:** 1.0.0  
**Status:** Em Desenvolvimento 🚧