CREATE TABLE agendamentos (
    id           BIGINT   AUTO_INCREMENT PRIMARY KEY,
    cliente_id   BIGINT   NOT NULL,
    barbeiro_id  BIGINT   NOT NULL,
    barbearia_id BIGINT   NOT NULL,
    servico_id   BIGINT   NOT NULL,
    data_hora    DATETIME NOT NULL,
    status       ENUM('AGENDADO', 'CANCELADO', 'CONCLUIDO') NOT NULL,
    CONSTRAINT fk_agendamentos_cliente   FOREIGN KEY (cliente_id)   REFERENCES pessoas (id),
    CONSTRAINT fk_agendamentos_barbeiro  FOREIGN KEY (barbeiro_id)  REFERENCES pessoas (id),
    CONSTRAINT fk_agendamentos_barbearia FOREIGN KEY (barbearia_id) REFERENCES barbearias (id),
    CONSTRAINT fk_agendamentos_servico   FOREIGN KEY (servico_id)   REFERENCES servicos (id)
);