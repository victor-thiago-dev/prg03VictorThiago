/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.agendamento.controller;

import br.com.ifba.agendamento.entity.Agendamento;
import br.com.ifba.infrastructure.controller.GenericIController;
import br.com.ifba.pessoa.entity.Barbeiro;
import br.com.ifba.pessoa.entity.Cliente;
import br.com.ifba.servico.entity.Servico;
import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoIController extends GenericIController<Agendamento> {

    List<Barbeiro> findBarbeirosLivres(List<Barbeiro> candidatos, Servico servico, LocalDateTime dataHora);
    
    List<Agendamento> findByCliente(Cliente cliente);
}