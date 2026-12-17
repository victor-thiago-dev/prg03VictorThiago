/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.agendamento.repository;

import br.com.ifba.agendamento.dao.AgendamentoIDao;
import br.com.ifba.agendamento.entity.Agendamento;
import br.com.ifba.agendamento.entity.StatusAgendamento;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long>, AgendamentoIDao {

    @Override
    default Agendamento update(Agendamento agendamento) {
        return((JpaRepository<Agendamento, Long>) this).save(agendamento);
    }

    // várias condições + ordenação: o nome derivado ficaria ilegível, então @Query
    @Query("select a from Agendamento a join fetch a.servico "
            + "where a.barbeiro.id = :barbeiroId and a.status = :status "
            + "and a.dataHora >= :inicio and a.dataHora < :fim "
            + "order by a.dataHora")
    List<Agendamento> buscarDoBarbeiroNoPeriodo(@Param("barbeiroId") Long barbeiroId,
            @Param("status") StatusAgendamento status,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim);

    @Override
    default List<Agendamento> findAgendadosDoBarbeiroNoDia(Long barbeiroId, LocalDate dia) {
        return buscarDoBarbeiroNoPeriodo(barbeiroId, StatusAgendamento.AGENDADO,
                dia.atStartOfDay(), dia.plusDays(1).atStartOfDay());
    }
    
    @Override
    @Query("select a from Agendamento a join fetch a.servico "
            + "where a.cliente.id = :clienteId order by a.dataHora desc")
    List<Agendamento> findByClienteId(@Param("clienteId") Long clienteId);
}
