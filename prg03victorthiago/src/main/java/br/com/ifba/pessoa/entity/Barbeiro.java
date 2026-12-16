/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.pessoa.entity;

import br.com.ifba.barbearia.entity.Barbearia;
import br.com.ifba.servico.entity.Servico;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@DiscriminatorValue("BARBEIRO")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString(callSuper = true)
public class Barbeiro extends Pessoa {

    // nullable (padrão): na tabela única, Cliente e Admin deixam essas colunas vazias
    @Getter
    @Setter
    @Column(name = "especialidade", length = 100)
    private String especialidade;

    // N:1: cada barbeiro trabalha em uma barbearia
    @Getter
    @Setter
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "barbearia_id")
    private Barbearia barbearia;

    // N:N: os tipos de corte que o barbeiro realiza
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "barbeiros_servicos",
            joinColumns = @JoinColumn(name = "barbeiro_id"),
            inverseJoinColumns = @JoinColumn(name = "servico_id"))
    private Set<Servico> servicos = new HashSet<>();

    public Barbeiro(String nome, String cpf, String telefone, String email, String especialidade) {
        super(nome, cpf, telefone, email);
        this.especialidade = especialidade;
    }

    public Set<Servico> getServicos() {
        return Collections.unmodifiableSet(servicos);
    }

    public void adicionarServico(Servico servico) {
        if (servico != null) {
            servicos.add(servico);
        }
    }

    public boolean realizaServico(Servico servico) {
        return servicos.contains(servico);
    }

    @Override
    public String descreverFuncao() {
        return "Barbeiro: " + getNome() + ", especialidade: " + getEspecialidade();
    }
}