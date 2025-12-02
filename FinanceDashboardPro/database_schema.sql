-- ========================================
-- SCRIPT DE CRIAÇÃO DO BANCO DE DADOS
-- FinanceDashboardPro
-- ========================================

-- Tabela de Usuários
CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    email TEXT UNIQUE NOT NULL,
    senha_hash TEXT NOT NULL,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabela de Categorias
CREATE TABLE IF NOT EXISTS categorias (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL UNIQUE,
    tipo TEXT NOT NULL CHECK(tipo IN ('DESPESA', 'RECEITA')),
    cor TEXT DEFAULT '#808080'
);

-- Tabela de Despesas
CREATE TABLE IF NOT EXISTS despesas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    categoria_id INTEGER,
    valor REAL NOT NULL CHECK(valor > 0),
    descricao TEXT,
    data DATE NOT NULL,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (categoria_id) REFERENCES categorias(id) ON DELETE SET NULL
);

-- Tabela de Receitas
CREATE TABLE IF NOT EXISTS receitas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    categoria_id INTEGER,
    valor REAL NOT NULL CHECK(valor > 0),
    descricao TEXT,
    data DATE NOT NULL,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (categoria_id) REFERENCES categorias(id) ON DELETE SET NULL
);

-- Inserir Categorias Padrão
INSERT OR IGNORE INTO categorias (nome, tipo, cor) VALUES
    ('Alimentação', 'DESPESA', '#FF6B6B'),
    ('Transporte', 'DESPESA', '#4ECDC4'),
    ('Moradia', 'DESPESA', '#45B7D1'),
    ('Saúde', 'DESPESA', '#96CEB4'),
    ('Educação', 'DESPESA', '#FFEAA7'),
    ('Lazer', 'DESPESA', '#DFE6E9'),
    ('Outros', 'DESPESA', '#B2BEC3'),
    ('Salário', 'RECEITA', '#00B894'),
    ('Freelance', 'RECEITA', '#00CEC9'),
    ('Investimentos', 'RECEITA', '#FDCB6E'),
    ('Outros', 'RECEITA', '#74B9FF');

-- Criar Usuário de Teste (senha: admin123)
-- Hash SHA-256 de "admin123": 240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9
INSERT OR IGNORE INTO users (nome, email, senha_hash) VALUES
    ('Administrador', 'admin@financedashboard.com', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9');