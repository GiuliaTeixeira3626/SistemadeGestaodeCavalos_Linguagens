-- ==============================================================
-- SCRIPT SQL DE CRIACAO DO BANCO DE DADOS (DDL)
-- ==============================================================

CREATE TABLE IF NOT EXISTS proprietario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL,
    telefone VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS modalidade (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(60) NOT NULL,
    categoria VARCHAR(50) NOT NULL
);

-- Tabela unificada com Heranca (Single Table Inheritance)
-- Armazena Cavalo (tipo = 'PADRAO') e CavaloMatriz (tipo = 'MATRIZ_CAMPEAO')
CREATE TABLE IF NOT EXISTS cavalo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    raca VARCHAR(60) NOT NULL,
    idade INT NOT NULL,
    valor_base DOUBLE NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    proprietario_id INT,
    pai_campeao VARCHAR(100),
    mae_campea VARCHAR(100),
    taxa_cobertura DOUBLE,
    CONSTRAINT fk_prop FOREIGN KEY (proprietario_id) REFERENCES proprietario(id)
);

CREATE TABLE IF NOT EXISTS premiacao (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome_evento VARCHAR(100) NOT NULL,
    colocacao INT NOT NULL,
    valor_premio DOUBLE NOT NULL,
    cavalo_id INT NOT NULL,
    modalidade_id INT NOT NULL,
    CONSTRAINT fk_cav FOREIGN KEY (cavalo_id) REFERENCES cavalo(id),
    CONSTRAINT fk_mod FOREIGN KEY (modalidade_id) REFERENCES modalidade(id)
);
