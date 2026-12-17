/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.agendamento.service;

import br.com.ifba.agendamento.dao.AgendamentoIDao;
import br.com.ifba.agendamento.entity.Agendamento;
import br.com.ifba.agendamento.entity.StatusAgendamento;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// dublê: cumpre o contrato do DAO guardando tudo numa lista, sem banco
class FakeAgendamentoDao implements AgendamentoIDao {

    private final List<Agendamento> lista = new ArrayList<>();
    private long proximoId = 1;

    @Override
    public Agendamento save(Agendamento agendamento) {
        agendamento.setId(proximoId++);
        lista.add(agendamento);
        return agendamento;
    }

    @Override
    public Agendamento update(Agendamento agendamento) {
        return agendamento;
    }

    @Override
    public void delete(Agendamento agendamento) {
        lista.remove(agendamento);
    }

    @Override
    public Optional<Agendamento> findById(Long id) {
        return lista.stream().filter(a -> id.equals(a.getId())).findFirst();
    }

    @Override
    public List<Agendamento> findAll() {
        return new ArrayList<>(lista);
    }

    @Override
    public List<Agendamento> findAgendadosDoBarbeiroNoDia(Long barbeiroId, LocalDate dia) {
        return lista.stream()
                .filter(a -> barbeiroId.equals(a.getBarbeiro().getId()))
                .filter(a -> a.getDataHora().toLocalDate().equals(dia))
                .filter(a -> a.getStatus() == StatusAgendamento.AGENDADO)
                .toList();
    }
    
    @Override
    public List<Agendamento> findByClienteId(Long clienteId) {
        return lista.stream()
                .filter(a -> clienteId.equals(a.getCliente().getId()))
                .toList();
    }
}