/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.pessoa.controller;

import br.com.ifba.barbearia.entity.Barbearia;
import br.com.ifba.infrastructure.controller.GenericIController;
import br.com.ifba.pessoa.entity.Barbeiro;
import br.com.ifba.servico.entity.Servico;
import java.util.List;

public interface BarbeiroIController extends GenericIController<Barbeiro> {

    List<Barbeiro> findByEspecialidade(String especialidade);

    List<Barbeiro> findByBarbeariaAndServico(Barbearia barbearia, Servico servico);
}