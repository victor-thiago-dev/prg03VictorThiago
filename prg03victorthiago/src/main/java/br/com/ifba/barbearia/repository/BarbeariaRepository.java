/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.barbearia.repository;

import br.com.ifba.barbearia.dao.BarbeariaIDao;
import br.com.ifba.barbearia.entity.Barbearia;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BarbeariaRepository extends JpaRepository<Barbearia, Long>, BarbeariaIDao {

    @Override
    default Barbearia update(Barbearia barbearia) {
        return ((JpaRepository<Barbearia, Long>) this).save(barbearia);
    }

    @Override
    @Query("select b from Barbearia b order by b.nome")
    List<Barbearia> findAll();
}