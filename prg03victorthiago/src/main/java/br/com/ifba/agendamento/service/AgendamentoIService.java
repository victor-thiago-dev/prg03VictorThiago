/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.agendamento.service;

import br.com.ifba.agendamento.entity.Agendamento;
import br.com.ifba.infrastructure.service.GenericIService;
import br.com.ifba.pessoa.entity.Barbeiro;
import br.com.ifba.pessoa.entity.Cliente;
import br.com.ifba.servico.entity.Servico;
import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoIService extends GenericIService<Agendamento> {

    // dos candidatos, devolve só os barbeiros sem agendamento nesse horário
    List<Barbeiro> findBarbeirosLivres(List<Barbeiro> candidatos, Servico servico, LocalDateTime dataHora);
    
    List<Agendamento> findByCliente(Cliente cliente);
}