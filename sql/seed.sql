SET NAMES utf8mb4;
USE equilibra;

INSERT INTO usuario (nome, email, senha) VALUES
('admin', 'admin@equilibra.com', '123456');

INSERT INTO carteira (nome, usuario_id) VALUES
('Minha Carteira Teste', 1);

INSERT INTO cartao (nome, tipo, limite, vencimento_fatura, melhor_dia_compra, carteira_id) VALUES
('Nubank', 'Crédito', 3500.00, 14, 7, 1);

INSERT INTO despesa_fatura (descricao, valor, valor_parcela, parcelas, categoria, data, cartao_id) VALUES
('Aluguel', 1500.00, 300.00, 5, 'Compra', '10/07/2026', 1);
