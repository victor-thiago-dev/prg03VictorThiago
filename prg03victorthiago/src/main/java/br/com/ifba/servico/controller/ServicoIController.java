/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.servico.controller;

import br.com.ifba.infrastructure.controller.GenericIController;
import br.com.ifba.servico.entity.Servico;
import java.util.Optional;

public interface ServicoIController extends GenericIController<Servico> {

    Optional<Servico> findByNome(String nome);
}
