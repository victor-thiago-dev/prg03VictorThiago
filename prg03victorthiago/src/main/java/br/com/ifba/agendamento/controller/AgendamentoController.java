/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.agendamento.controller;

import br.com.ifba.agendamento.entity.Agendamento;
import br.com.ifba.agendamento.service.AgendamentoIService;
import br.com.ifba.pessoa.entity.Barbeiro;
import br.com.ifba.pessoa.entity.Cliente;
import br.com.ifba.servico.entity.Servico;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class AgendamentoController implements AgendamentoIController {

    private final AgendamentoIService service;

    @Override
    public Agendamento save(Agendamento agendamento) {
        return service.save(agendamento);
    }

    @Override
    public Agendamento update(Agendamento agendamento) {
        return service.update(agendamento);
    }

    @Override
    public void delete(Agendamento agendamento) {
        service.delete(agendamento);
    }

    @Override
    public Optional<Agendamento> findById(Long id) {
        return service.findById(id);
    }

    @Override
    public List<Agendamento> findAll() {
        return service.findAll();
    }

    @Override
    public List<Barbeiro> findBarbeirosLivres(List<Barbeiro> candidatos, Servico servico,
            LocalDateTime dataHora) {
        return service.findBarbeirosLivres(candidatos, servico, dataHora);
    }
    
    @Override
    public List<Agendamento> findByCliente(Cliente cliente) {
        return service.findByCliente(cliente);
    }
}
