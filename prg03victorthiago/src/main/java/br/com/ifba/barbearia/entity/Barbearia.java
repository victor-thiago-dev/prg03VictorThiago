/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.barbearia.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "barbearias")
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class Barbearia extends PersistenceEntity {

    @Getter
    @Setter
    @EqualsAndHashCode.Include // a identidade da barbearia é o nome
    @Column(name = "nome", nullable = false, unique = true, length = 100)
    private String nome;

    @Getter
    @Setter
    @Column(name = "endereco", nullable = false, length = 200)
    private String endereco;
}