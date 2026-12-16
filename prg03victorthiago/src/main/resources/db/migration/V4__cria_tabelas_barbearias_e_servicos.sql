CREATE TABLE barbearias (
    id       BIGINT       AUTO_INCREMENT PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL,
    endereco VARCHAR(200) NOT NULL,
    CONSTRAINT uk_barbearias_nome UNIQUE (nome)
);

CREATE TABLE servicos (
    id              BIGINT        AUTO_INCREMENT PRIMARY KEY,
    nome            VARCHAR(60)   NOT NULL,
    preco           DECIMAL(10,2) NOT NULL,
    duracao_minutos INT           NOT NULL,
    CONSTRAINT uk_servicos_nome UNIQUE (nome)
);