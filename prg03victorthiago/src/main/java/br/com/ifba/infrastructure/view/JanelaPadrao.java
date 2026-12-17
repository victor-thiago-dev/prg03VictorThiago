/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.infrastructure.view;

import java.awt.Component;
import java.awt.Container;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JFrame;
import javax.swing.JPanel;

public final class JanelaPadrao {

    private JanelaPadrao() { }

    // Coloca o formulário (layout absoluto do NetBeans, tamanho fixo) no centro de uma janela de tamanho padrão
    public static void centralizar(JFrame janela, int largura, int altura) {
        Container formulario = janela.getContentPane();
        formulario.doLayout();

        // os componentes não começam em x = 0: a margem direita igual à esquerda centraliza o conteúdo, e não o painel
        int esquerda = Integer.MAX_VALUE;
        for (Component componente : formulario.getComponents()) {
            esquerda = Math.min(esquerda, componente.getX());
        }
        if (esquerda == Integer.MAX_VALUE) {
            esquerda = 0;
        }

        JPanel moldura = new JPanel(new GridBagLayout());
        janela.setContentPane(moldura);
        moldura.add(formulario, new GridBagConstraints(0, 0, 1, 1, 0, 0,
                GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(0, 0, 0, esquerda), 0, 0));

        janela.setSize(largura, altura);
        janela.setResizable(false);
        janela.setLocationRelativeTo(null);
    }
}