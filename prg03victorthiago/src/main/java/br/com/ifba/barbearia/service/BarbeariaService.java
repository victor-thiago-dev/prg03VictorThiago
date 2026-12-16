/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.barbearia.service;

import br.com.ifba.barbearia.dao.BarbeariaIDao;
import br.com.ifba.barbearia.entity.Barbearia;
import br.com.ifba.infrastructure.exception.NegocioException;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class BarbeariaService implements BarbeariaIService {

    private final BarbeariaIDao dao;

    @Override
    public Barbearia save(Barbearia barbearia) {
        validar(barbearia);
        if (dao.findByNome(barbearia.getNome()).isPresent()) {
            throw new NegocioException("Já existe uma barbearia com esse nome.");
        }
        log.info("Salvando barbearia: {}", barbearia.getNome());
        return dao.save(barbearia);
    }

    @Override
    public Barbearia update(Barbearia barbearia) {
        validar(barbearia);
        return dao.update(barbearia);
    }

    @Override
    public void delete(Barbearia barbearia) {
        dao.delete(barbearia);
    }

    @Override
    public Optional<Barbearia> findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public List<Barbearia> findAll() {
        return dao.findAll();
    }

    @Override
    public Optional<Barbearia> findByNome(String nome) {
        return dao.findByNome(nome);
    }

    private void validar(Barbearia barbearia) {
        if (barbearia == null || estaEmBranco(barbearia.getNome()) || estaEmBranco(barbearia.getEndereco())) {
            throw new NegocioException("Preencha o nome e o endereço da barbearia.");
        }
    }

    private boolean estaEmBranco(String texto) {
        return texto == null || texto.isBlank();
    }
}