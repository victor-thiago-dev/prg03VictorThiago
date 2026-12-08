/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.pessoa.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "pessoas")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_pessoa")
@NoArgsConstructor(access = AccessLevel.PROTECTED) // exigido pela JPA
@AllArgsConstructor
@ToString
public abstract class Pessoa extends PersistenceEntity {

    @Getter
    @Setter
    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Getter
    @Setter
    @ToString.Exclude // CPF completo não vai para o log
    @Column(name = "cpf", nullable = false, unique = true, length = 14)
    private String cpf;

    @Getter
    @Setter
    @Column(name = "telefone", length = 20)
    private String telefone;

    @Getter
    @Setter
    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    public abstract String descreverFuncao();
}