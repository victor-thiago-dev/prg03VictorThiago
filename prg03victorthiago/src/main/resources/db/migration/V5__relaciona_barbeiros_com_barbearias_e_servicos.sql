-- Barbeiro N:1 Barbearia (a coluna fica em pessoas porque a herança é SINGLE_TABLE)
ALTER TABLE pessoas
    ADD COLUMN barbearia_id BIGINT NULL,
    ADD CONSTRAINT fk_pessoas_barbearia FOREIGN KEY (barbearia_id) REFERENCES barbearias (id);

-- Barbeiro N:N Servico
CREATE TABLE barbeiros_servicos (
    barbeiro_id BIGINT NOT NULL,
    servico_id  BIGINT NOT NULL,
    PRIMARY KEY (barbeiro_id, servico_id),
    CONSTRAINT fk_barbeiros_servicos_barbeiro FOREIGN KEY (barbeiro_id) REFERENCES pessoas (id),
    CONSTRAINT fk_barbeiros_servicos_servico  FOREIGN KEY (servico_id)  REFERENCES servicos (id)
);