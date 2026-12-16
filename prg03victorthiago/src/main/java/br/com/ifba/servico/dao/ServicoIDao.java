/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.servico.dao;

import br.com.ifba.servico.entity.Servico;
import java.util.List;
import java.util.Optional;

public interface ServicoIDao {

    Servico save(Servico servico);

    Servico update(Servico servico);

    void delete(Servico servico);

    Optional<Servico> findById(Long id);

    List<Servico> findAll();

    Optional<Servico> findByNome(String nome);
}