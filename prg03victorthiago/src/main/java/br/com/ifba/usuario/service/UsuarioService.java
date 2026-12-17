/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.service;

import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.pessoa.entity.Pessoa;
import br.com.ifba.usuario.dao.UsuarioIDao;
import br.com.ifba.usuario.entity.StatusUsuario;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.UsuarioNaoEncontradoException;
import br.com.ifba.usuario.validar.ValidadorUsuario;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    private final UsuarioIDao dao;

    // regras de negócio: valem para qualquer tela (ou API) que chamar
    @Override
    public Usuario save(Usuario usuario) {
        if (usuario == null) {
            throw recusar("Usuário não pode ser nulo.");
        }
        log.info("Salvando usuário: {}", usuario.getLogin());
        Pessoa pessoa = usuario.getPessoa();
        if (pessoa == null || !ValidadorUsuario.camposPreenchidos(
                pessoa.getNome(), pessoa.getCpf(), pessoa.getEmail(), usuario.getLogin())) {
            throw recusar("Preencha nome, CPF, e-mail e login.");
        }
        if (!ValidadorUsuario.cpfValido(pessoa.getCpf())) {
            throw recusar("CPF inválido.");
        }
        if (pessoa instanceof br.com.ifba.pessoa.entity.Barbeiro barbeiro
            && barbeiro.getBarbearia() == null) {
            throw recusar("Selecione a barbearia do barbeiro.");
        }
        if (ValidadorUsuario.contemPalavraProibida(usuario.getLogin())) {
            throw recusar("Login contém palavra não permitida.");
        }
        boolean senhaForte = ValidadorUsuario.senhaForte(usuario.getSenha());
        log.debug("senha forte: {}", senhaForte);
        if (!senhaForte) {
            throw recusar("A senha deve ter no mínimo "
                    + ValidadorUsuario.TAMANHO_MINIMO_SENHA + " caracteres.");
        }
        if (dao.existsByLogin(usuario.getLogin())) {
            throw recusar("Já existe um usuário com esse login.");
        }
        Usuario salvo = dao.save(usuario);
        log.info("Usuário cadastrado: {}", salvo.getLogin());
        return salvo;
    }

    @Override
    public Usuario update(Usuario usuario) {
        if (usuario == null || usuario.getPessoa() == null
                || !ValidadorUsuario.camposPreenchidos(usuario.getPessoa().getNome())) {
            throw recusar("O nome é obrigatório.");
        }
        if (usuario.getStatus() == null) {
            throw recusar("O status é obrigatório.");
        }
        log.info("Atualizando usuário: {}", usuario.getLogin());
        return dao.update(usuario);
    }

    @Override
    public void delete(Usuario usuario) {
        log.info("Excluindo usuário: {}", usuario.getLogin());
        dao.delete(usuario);
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public List<Usuario> findAll() {
        return dao.findAll();
    }

    @Override
    public Usuario findByLogin(String login) {
        try {
            return dao.findByLogin(login);
        } catch (UsuarioNaoEncontradoException e) {
            log.warn("login inexistente: {}", login);
            throw e;
        }
    }

    @Override
    public List<Usuario> findByStatus(StatusUsuario status) {
        return dao.findByStatus(status);
    }

    // busca em branco = lista tudo
    @Override
    public List<Usuario> findByLoginOrNome(String texto) {
        if (texto == null || texto.isBlank()) {
            return dao.findAll();
        }
        log.debug("Buscando usuários por: {}", texto);
        return dao.findByLoginOrNome(texto.trim());
    }

    private NegocioException recusar(String motivo) {
        log.warn("Operação recusada: {}", motivo);
        return new NegocioException(motivo);
    }
    
     private static final String LOGIN_INVALIDO = "Login ou senha inválidos.";

    @Override
    public Usuario autenticar(String login, String senha) {
        if (!ValidadorUsuario.camposPreenchidos(login, senha)) {
            throw recusar("Informe o login e a senha.");
        }
        String loginInformado = login.trim();
        log.info("Tentativa de login: {}", loginInformado);
        Usuario usuario;
        try {
            usuario = dao.findByLogin(loginInformado);
        } catch (UsuarioNaoEncontradoException e) {
            log.warn("Login recusado: usuário inexistente: {}", loginInformado);
            throw new NegocioException(LOGIN_INVALIDO);
        }
        if (!usuario.autenticar(loginInformado, senha)) {
            log.warn("Login recusado: senha incorreta para {}", loginInformado);
            throw new NegocioException(LOGIN_INVALIDO);
        }
        if (usuario.getStatus() != StatusUsuario.ATIVO) {
            log.warn("Login recusado: usuário inativo: {}", loginInformado);
            throw new NegocioException("Usuário inativo. Procure o administrador.");
        }
        log.info("Login realizado: {}", usuario.getLogin());
        return usuario;
    }
}