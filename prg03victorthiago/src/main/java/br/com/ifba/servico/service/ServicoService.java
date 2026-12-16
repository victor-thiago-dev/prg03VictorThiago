/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.servico.service;

import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.servico.dao.ServicoIDao;
import br.com.ifba.servico.entity.Servico;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ServicoService implements ServicoIService {

    private final ServicoIDao dao;

    @Override
    public Servico save(Servico servico) {
        validar(servico);
        if (dao.findByNome(servico.getNome()).isPresent()) {
            throw new NegocioException("Já existe um tipo de corte com esse nome.");
        }
        log.info("Salvando tipo de corte: {}", servico.getNome());
        return dao.save(servico);
    }

    @Override
    public Servico update(Servico servico) {
        validar(servico);
        return dao.update(servico);
    }

    @Override
    public void delete(Servico servico) {
        dao.delete(servico);
    }

    @Override
    public Optional<Servico> findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public List<Servico> findAll() {
        return dao.findAll();
    }

    @Override
    public Optional<Servico> findByNome(String nome) {
        return dao.findByNome(nome);
    }

    private void validar(Servico servico) {
        if (servico == null || servico.getNome() == null || servico.getNome().isBlank()) {
            throw new NegocioException("O nome do tipo de corte é obrigatório.");
        }
        if (servico.getPreco() == null || servico.getPreco().signum() <= 0) {
            throw new NegocioException("O preço deve ser maior que zero.");
        }
        if (servico.getDuracaoMinutos() <= 0) {
            throw new NegocioException("A duração deve ser maior que zero.");
        }
    }
}