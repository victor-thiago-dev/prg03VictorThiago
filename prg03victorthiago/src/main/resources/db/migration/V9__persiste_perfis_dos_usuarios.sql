CREATE TABLE usuarios_perfis (
    usuario_id BIGINT NOT NULL,
    perfil_id  BIGINT NOT NULL,
    PRIMARY KEY (usuario_id, perfil_id),
    CONSTRAINT fk_usuarios_perfis_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios (id),
    CONSTRAINT fk_usuarios_perfis_perfil  FOREIGN KEY (perfil_id)  REFERENCES perfis (id)
);

INSERT IGNORE INTO perfis (nome, descricao) VALUES
    ('CLIENTE', 'Agenda horários nas barbearias'),
    ('BARBEIRO', 'Atende os clientes'),
    ('ADMIN', 'Administra o sistema');

-- quem já existe ganha o perfil que combina com o tipo de pessoa
INSERT INTO usuarios_perfis (usuario_id, perfil_id)
SELECT u.id, pf.id
FROM usuarios u
JOIN pessoas p ON p.id = u.pessoa_id
JOIN perfis pf ON pf.nome = p.tipo_pessoa;