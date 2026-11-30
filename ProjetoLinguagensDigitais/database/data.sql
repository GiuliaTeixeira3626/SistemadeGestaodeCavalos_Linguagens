-- ==============================================================
-- DADOS INICIAIS PARA TESTE (DML)
-- ==============================================================

INSERT INTO proprietario (nome, cpf, telefone) VALUES
('Carlos Silveira', '111.222.333-44', '11987654321'),
('Mariana Albuquerque', '222.333.444-55', '19991234567');

INSERT INTO modalidade (nome, categoria) VALUES
('Salto', 'Hipismo'),
('Tres Tambores', 'Velocidade');

-- Cavalo comum
INSERT INTO cavalo (nome, raca, idade, valor_base, tipo, proprietario_id, pai_campeao, mae_campea, taxa_cobertura) VALUES
('Relampago', 'Quarto de Milha', 5, 30000.0, 'PADRAO', 1, NULL, NULL, NULL);

-- Cavalo Matriz (nascido de campeoes com heranca)
INSERT INTO cavalo (nome, raca, idade, valor_base, tipo, proprietario_id, pai_campeao, mae_campea, taxa_cobertura) VALUES
('Estrela Campea', 'Quarto de Milha', 6, 60000.0, 'MATRIZ_CAMPEAO', 2, 'Thunder Leo', 'Lady Bella', 8000.0);

INSERT INTO premiacao (nome_evento, colocacao, valor_premio, cavalo_id, modalidade_id) VALUES
('Torneio Regional', 1, 15000.0, 1, 2),
('Grande Premio Nacional', 1, 25000.0, 2, 1);
