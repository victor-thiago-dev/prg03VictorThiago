/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.servico.repository;

import br.com.ifba.servico.dao.ServicoIDao;
import br.com.ifba.servico.entity.Servico;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ServicoRepository extends JpaRepository<Servico, Long>, ServicoIDao {

    @Override
    default Servico update(Servico servico) {
        return ((JpaRepository<Servico, Long>) this).save(servico);
    }

    // do mais simples para o mais completo
    @Override
    @Query("select s from Servico s order by s.duracaoMinutos, s.nome")
    List<Servico> findAll();
}