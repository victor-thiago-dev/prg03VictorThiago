/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.pessoa.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("ADMIN")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Admin extends Pessoa {

    public Admin(String nome, String cpf, String telefone, String email) {
        super(nome, cpf, telefone, email);
    }

    @Override
    public String descreverFuncao() {
        return getNome() + " é administrador e gerencia os usuários do sistema";
    }
}
