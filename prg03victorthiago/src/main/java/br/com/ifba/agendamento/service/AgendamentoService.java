/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.agendamento.service;

import br.com.ifba.agendamento.dao.AgendamentoIDao;
import br.com.ifba.agendamento.entity.Agendamento;
import br.com.ifba.agendamento.entity.StatusAgendamento;
import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.pessoa.entity.Barbeiro;
import br.com.ifba.pessoa.entity.Cliente;
import br.com.ifba.servico.entity.Servico;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AgendamentoService implements AgendamentoIService {

    static final LocalTime HORA_ABERTURA = LocalTime.of(9, 0);
    static final LocalTime HORA_FECHAMENTO = LocalTime.of(18, 0);

    private final AgendamentoIDao dao;

    // regras de negócio: valem para qualquer tela (ou API) que chamar
    @Override
    public Agendamento save(Agendamento agendamento) {
        validarCampos(agendamento);
        Barbeiro barbeiro = agendamento.getBarbeiro();
        Servico servico = agendamento.getServico();
        LocalDateTime inicio = agendamento.getDataHora();
        LocalDateTime fim = agendamento.getFim();
        log.info("Agendando {} com {} em {}", servico.getNome(), barbeiro.getNome(), inicio);

        if (!inicio.isAfter(LocalDateTime.now())) {
            throw recusar("Escolha uma data e um horário futuros.");
        }
        if (!dentroDoExpediente(inicio, fim)) {
            throw recusar("Atendemos das " + HORA_ABERTURA + " às " + HORA_FECHAMENTO
                    + ", e o corte precisa terminar até o fechamento.");
        }
        if (!agendamento.getBarbearia().equals(barbeiro.getBarbearia())) {
            throw recusar("O barbeiro não atende nesta barbearia.");
        }
        if (!barbeiro.realizaServico(servico)) {
            throw recusar("O barbeiro não realiza este tipo de corte.");
        }
        if (!estaLivre(barbeiro, inicio, fim)) {
            throw recusar("O barbeiro já tem um agendamento nesse horário.");
        }

        agendamento.setStatus(StatusAgendamento.AGENDADO);
        Agendamento salvo = dao.save(agendamento);
        log.info("Agendamento confirmado: {}", salvo.getId());
        return salvo;
    }

    @Override
    public Agendamento update(Agendamento agendamento) {
        validarCampos(agendamento);
        log.info("Atualizando agendamento: {}", agendamento.getId());
        return dao.update(agendamento);
    }

    @Override
    public void delete(Agendamento agendamento) {
        log.info("Excluindo agendamento: {}", agendamento.getId());
        dao.delete(agendamento);
    }

    @Override
    public Optional<Agendamento> findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public List<Agendamento> findAll() {
        return dao.findAll();
    }

    @Override
    public List<Barbeiro> findBarbeirosLivres(List<Barbeiro> candidatos, Servico servico,
            LocalDateTime dataHora) {
        if (servico == null || dataHora == null) {
            throw recusar("Selecione o tipo de corte, a data e o horário.");
        }
        LocalDateTime fim = dataHora.plusMinutes(servico.getDuracaoMinutos());
        log.debug("Buscando barbeiros livres para {} em {}", servico.getNome(), dataHora);
        return candidatos.stream()
                .filter(barbeiro -> estaLivre(barbeiro, dataHora, fim))
                .toList();
    }

    private void validarCampos(Agendamento agendamento) {
        if (agendamento == null || agendamento.getCliente() == null
                || agendamento.getBarbeiro() == null || agendamento.getBarbearia() == null
                || agendamento.getServico() == null || agendamento.getDataHora() == null) {
            throw recusar("Selecione a barbearia, a data, o horário, o tipo de corte e o barbeiro.");
        }
    }

    private boolean dentroDoExpediente(LocalDateTime inicio, LocalDateTime fim) {
        return !inicio.toLocalTime().isBefore(HORA_ABERTURA)
                && fim.toLocalDate().equals(inicio.toLocalDate())
                && !fim.toLocalTime().isAfter(HORA_FECHAMENTO);
    }

    // dois horários se sobrepõem quando um começa antes de o outro terminar (e vice-versa)
    private boolean estaLivre(Barbeiro barbeiro, LocalDateTime inicio, LocalDateTime fim) {
        return dao.findAgendadosDoBarbeiroNoDia(barbeiro.getId(), inicio.toLocalDate()).stream()
                .noneMatch(existente -> existente.getDataHora().isBefore(fim)
                        && existente.getFim().isAfter(inicio));
    }

    private NegocioException recusar(String motivo) {
        log.warn("Operação recusada: {}", motivo);
        return new NegocioException(motivo);
    }
    
    @Override
    public List<Agendamento> findByCliente(Cliente cliente) {
        if (cliente == null) {
            throw recusar("Cliente não informado.");
        }
        return dao.findByClienteId(cliente.getId());
    }
}