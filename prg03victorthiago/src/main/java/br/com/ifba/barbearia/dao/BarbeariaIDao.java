/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.barbearia.dao;

import br.com.ifba.barbearia.entity.Barbearia;
import java.util.List;
import java.util.Optional;

public interface BarbeariaIDao {

    Barbearia save(Barbearia barbearia);

    Barbearia update(Barbearia barbearia);

    void delete(Barbearia barbearia);

    Optional<Barbearia> findById(Long id);

    List<Barbearia> findAll();

    Optional<Barbearia> findByNome(String nome);
}