/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.servico.controller;

import br.com.ifba.servico.entity.Servico;
import br.com.ifba.servico.service.ServicoIService;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ServicoController implements ServicoIController {

    private final ServicoIService service;

    @Override
    public Servico save(Servico servico) {
        return service.save(servico);
    }

    @Override
    public Servico update(Servico servico) {
        return service.update(servico);
    }

    @Override
    public void delete(Servico servico) {
        service.delete(servico);
    }

    @Override
    public Optional<Servico> findById(Long id) {
        return service.findById(id);
    }

    @Override
    public List<Servico> findAll() {
        return service.findAll();
    }

    @Override
    public Optional<Servico> findByNome(String nome) {
        return service.findByNome(nome);
    }
}
