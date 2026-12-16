/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.barbearia.controller;

import br.com.ifba.barbearia.entity.Barbearia;
import br.com.ifba.barbearia.service.BarbeariaIService;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class BarbeariaController implements BarbeariaIController {

    private final BarbeariaIService service;

    @Override
    public Barbearia save(Barbearia barbearia) {
        return service.save(barbearia);
    }

    @Override
    public Barbearia update(Barbearia barbearia) {
        return service.update(barbearia);
    }

    @Override
    public void delete(Barbearia barbearia) {
        service.delete(barbearia);
    }

    @Override
    public Optional<Barbearia> findById(Long id) {
        return service.findById(id);
    }

    @Override
    public List<Barbearia> findAll() {
        return service.findAll();
    }

    @Override
    public Optional<Barbearia> findByNome(String nome) {
        return service.findByNome(nome);
    }
}