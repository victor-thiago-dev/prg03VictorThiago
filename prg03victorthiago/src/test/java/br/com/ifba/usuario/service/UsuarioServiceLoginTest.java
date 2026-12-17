/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.pessoa.entity.Cliente;
import br.com.ifba.usuario.entity.StatusUsuario;
import br.com.ifba.usuario.entity.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsuarioServiceLoginTest {

    private FakeUsuarioDao dao;
    private UsuarioIService service;

    @BeforeEach
    void preparar() {
        dao = new FakeUsuarioDao();
        service = new UsuarioService(dao);
        Cliente ana = new Cliente("Ana", "12345678901", "74999990000", "ana@exemplo.com");
        service.save(new Usuario(ana, "ana", "senha1234"));
    }

    @Test
    void deveEntrarComLoginESenhaCorretos() {
        Usuario usuario = service.autenticar("ana", "senha1234");

        assertEquals("ana", usuario.getLogin());
    }

    @Test
    void naoDeveEntrarComSenhaIncorreta() {
        assertThrows(NegocioException.class, () -> service.autenticar("ana", "errada123"));
    }

    @Test
    void naoDeveEntrarComLoginInexistente() {
        assertThrows(NegocioException.class, () -> service.autenticar("naoexiste", "senha1234"));
    }

    @Test
    void naoDeveRevelarSeOLoginExiste() {
        String comSenhaErrada = assertThrows(NegocioException.class,
                () -> service.autenticar("ana", "errada123")).getMessage();
        String comLoginInexistente = assertThrows(NegocioException.class,
                () -> service.autenticar("naoexiste", "errada123")).getMessage();

        assertEquals(comSenhaErrada, comLoginInexistente);
    }

    @Test
    void naoDeveEntrarSeOUsuarioEstaInativo() {
        dao.findByLogin("ana").setStatus(StatusUsuario.INATIVO);

        assertThrows(NegocioException.class, () -> service.autenticar("ana", "senha1234"));
    }

    @Test
    void naoDeveEntrarComCamposEmBranco() {
        assertThrows(NegocioException.class, () -> service.autenticar("  ", ""));
    }
}
