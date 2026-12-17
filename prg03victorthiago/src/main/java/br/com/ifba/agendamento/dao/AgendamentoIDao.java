/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.agendamento.dao;

import br.com.ifba.agendamento.entity.Agendamento;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AgendamentoIDao {

    Agendamento save(Agendamento agendamento);

    Agendamento update(Agendamento agendamento);

    void delete(Agendamento agendamento);

    Optional<Agendamento> findById(Long id);

    List<Agendamento> findAll();

    // agendamentos ainda ativos (status AGENDADO) do barbeiro naquele dia
    List<Agendamento> findAgendadosDoBarbeiroNoDia(Long barbeiroId, LocalDate dia);
    
    // agendamentos do cliente, do mais recente para o mais antigo
    List<Agendamento> findByClienteId(Long clienteId);
}
