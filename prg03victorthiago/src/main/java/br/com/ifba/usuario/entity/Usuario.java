/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.pessoa.entity.Pessoa;
import br.com.ifba.usuario.interfaces.Autenticavel;
import br.com.ifba.usuario.validar.ValidadorUsuario;
import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "usuarios")
@NoArgsConstructor
@ToString(exclude = "senha")
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class Usuario extends PersistenceEntity implements Autenticavel {

    @Getter
    @EqualsAndHashCode.Include // a identidade de um Usuario é o login
    @Column(name = "login", nullable = false, unique = true, length = 50)
    private String login;

    @Getter
    @Column(name = "senha", nullable = false)
    private String senha;

    @Getter
    @Setter
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 10)
    private StatusUsuario status = StatusUsuario.ATIVO;

    // O cascade = ALL faz o Hibernate salvar e apagar a Pessoa junto com o Usuario.
    // O EAGER traz a pessoa na mesma consulta, e a listagem precisa do nome
    @Getter
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "pessoa_id", nullable = false)
    private Pessoa pessoa;

    // N:N: um usuário pode ter vários perfis (tabela usuarios_perfis)
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "usuarios_perfis",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "perfil_id"))
    private List<Perfil> perfis = new ArrayList<>();

    @Getter
    @Transient
    private Perfil perfilAtivo;

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    public Usuario(Pessoa pessoa, String login, String senha) {
        this.pessoa = pessoa;
        this.login = login;
        this.senha = senha;
    }

    public Usuario(Pessoa pessoa, String login, String senha, Perfil perfil) {
        this(pessoa, login, senha);
        adicionarPerfil(perfil);
    }

    public final void adicionarPerfil(Perfil perfil) {
        if (perfil != null && !perfis.contains(perfil)) {
            perfis.add(perfil);
            if (perfilAtivo == null) {
                perfilAtivo = perfil;
            }
        }
    }

    public List<Perfil> getPerfis() {
        return Collections.unmodifiableList(perfis);
    }

    public void setPerfilAtivo(Perfil perfil) {
        if (perfil == null || !perfis.contains(perfil)) {
            throw new IllegalArgumentException("Usuário não possui esse perfil.");
        }
        this.perfilAtivo = perfil;
    }

    // setters com regra de negócio: o Lombok não pode gerar estes dois
    public void setLogin(String login) {
        if (ValidadorUsuario.contemPalavraProibida(login)) {
            throw new IllegalArgumentException("Login contém palavra não permitida.");
        }
        this.login = login;
    }

    public void setSenha(String senha) {
        if (!ValidadorUsuario.senhaForte(senha)) {
            throw new IllegalArgumentException("Senha não atende ao tamanho mínimo.");
        }
        this.senha = senha;
    }
}