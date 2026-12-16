/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.agendamento.entity;

import br.com.ifba.barbearia.entity.Barbearia;
import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.pessoa.entity.Barbeiro;
import br.com.ifba.pessoa.entity.Cliente;
import br.com.ifba.servico.entity.Servico;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "agendamentos")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString
public class Agendamento extends PersistenceEntity {

    @Getter
    @Setter
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Getter
    @Setter
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "barbeiro_id", nullable = false)
    private Barbeiro barbeiro;

    @Getter
    @Setter
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "barbearia_id", nullable = false)
    private Barbearia barbearia;

    @Getter
    @Setter
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "servico_id", nullable = false)
    private Servico servico;

    @Getter
    @Setter
    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    @Getter
    @Setter
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 10)
    private StatusAgendamento status = StatusAgendamento.AGENDADO;

    public Agendamento(Cliente cliente, Barbeiro barbeiro, Barbearia barbearia,
            Servico servico, LocalDateTime dataHora) {
        this.cliente = cliente;
        this.barbeiro = barbeiro;
        this.barbearia = barbearia;
        this.servico = servico;
        this.dataHora = dataHora;
    }

    // calculado, não é coluna: o horário em que o corte termina
    public LocalDateTime getFim() {
        return dataHora.plusMinutes(servico.getDuracaoMinutos());
    }
}