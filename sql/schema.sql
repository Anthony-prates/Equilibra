CREATE DATABASE IF NOT EXISTS equilibra;
USE equilibra;

CREATE TABLE usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL
);

CREATE TABLE carteira (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    usuario_id INT NOT NULL,
    FOREIGN KEY (usuario_id) REFERENCES usuario(id)
);

CREATE TABLE cartao (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    limite DECIMAL(12,2) NOT NULL,
    vencimento_fatura TINYINT UNSIGNED NOT NULL DEFAULT 0,
    melhor_dia_compra TINYINT UNSIGNED NOT NULL DEFAULT 0,
    carteira_id INT NOT NULL,
    FOREIGN KEY (carteira_id) REFERENCES carteira(id)
);

CREATE TABLE despesa_fatura (
    id INT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL,
    valor DECIMAL(12,2) NOT NULL,
    valor_parcela DECIMAL(12,2) NOT NULL,
    parcelas INT NOT NULL DEFAULT 1,
    categoria VARCHAR(50) NOT NULL,
    data VARCHAR(10) NOT NULL,
    cartao_id INT NOT NULL,
    FOREIGN KEY (cartao_id) REFERENCES cartao(id)
);
