/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.pessoa.service;

import br.com.ifba.barbearia.entity.Barbearia;
import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.pessoa.dao.BarbeiroIDao;
import br.com.ifba.pessoa.entity.Barbeiro;
import br.com.ifba.servico.entity.Servico;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BarbeiroService implements BarbeiroIService {

    private final BarbeiroIDao dao;

    @Override
    public Barbeiro save(Barbeiro barbeiro) {
        RegrasPessoa.validar(barbeiro);
        return dao.save(barbeiro);
    }

    @Override
    public Barbeiro update(Barbeiro barbeiro) {
        RegrasPessoa.validar(barbeiro);
        return dao.update(barbeiro);
    }

    @Override
    public void delete(Barbeiro barbeiro) {
        dao.delete(barbeiro);
    }

    @Override
    public Optional<Barbeiro> findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public List<Barbeiro> findAll() {
        return dao.findAll();
    }

    @Override
    public List<Barbeiro> findByEspecialidade(String especialidade) {
        return dao.findByEspecialidade(especialidade);
    }

    @Override
    public List<Barbeiro> findByBarbeariaAndServico(Barbearia barbearia, Servico servico) {
        if (barbearia == null || servico == null) {
            throw new NegocioException("Selecione a barbearia e o tipo de corte.");
        }
        return dao.findByBarbeariaId(barbearia.getId()).stream()
                .filter(barbeiro -> barbeiro.realizaServico(servico))
                .toList();
    }
}