INSERT INTO barbearias (nome, endereco) VALUES
    ('Barbearia Central', 'Rua Principal, 100, Centro'),
    ('Barbearia Norte', 'Avenida Norte, 250, Bairro Norte');

INSERT INTO pessoas (tipo_pessoa, nome, cpf, telefone, email, especialidade, barbearia_id)
SELECT 'BARBEIRO', 'João Silva', '000.000.000-01', '74999990001', 'joao.barbeiro@exemplo.com',
       'Degradê', id FROM barbearias WHERE nome = 'Barbearia Central';

INSERT INTO pessoas (tipo_pessoa, nome, cpf, telefone, email, especialidade, barbearia_id)
SELECT 'BARBEIRO', 'Pedro Souza', '000.000.000-02', '74999990002', 'pedro.barbeiro@exemplo.com',
       'Barba', id FROM barbearias WHERE nome = 'Barbearia Central';

INSERT INTO pessoas (tipo_pessoa, nome, cpf, telefone, email, especialidade, barbearia_id)
SELECT 'BARBEIRO', 'Carlos Lima', '000.000.000-03', '74999990003', 'carlos.barbeiro@exemplo.com',
       'Corte clássico', id FROM barbearias WHERE nome = 'Barbearia Norte';

-- todos fazem todos os cortes...
INSERT INTO barbeiros_servicos (barbeiro_id, servico_id)
SELECT p.id, s.id FROM pessoas p CROSS JOIN servicos s WHERE p.tipo_pessoa = 'BARBEIRO';

-- ...menos o Carlos, que não faz o completo (para a tela filtrar)
DELETE FROM barbeiros_servicos
WHERE barbeiro_id = (SELECT id FROM pessoas WHERE email = 'carlos.barbeiro@exemplo.com')
  AND servico_id  = (SELECT id FROM servicos WHERE nome = 'corte, barba e sobrancelha');