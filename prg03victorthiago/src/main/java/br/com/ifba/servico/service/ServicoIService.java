/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.servico.service;

import br.com.ifba.infrastructure.service.GenericIService;
import br.com.ifba.servico.entity.Servico;
import java.util.Optional;

public interface ServicoIService extends GenericIService<Servico> {

    Optional<Servico> findByNome(String nome);
}