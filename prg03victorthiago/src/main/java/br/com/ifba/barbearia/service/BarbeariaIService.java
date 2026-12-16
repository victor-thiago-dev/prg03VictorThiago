/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.barbearia.service;

import br.com.ifba.barbearia.entity.Barbearia;
import br.com.ifba.infrastructure.service.GenericIService;
import java.util.Optional;

public interface BarbeariaIService extends GenericIService<Barbearia> {

    Optional<Barbearia> findByNome(String nome);
}
