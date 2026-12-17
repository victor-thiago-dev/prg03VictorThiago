/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.barbearia.view;

import br.com.ifba.barbearia.controller.BarbeariaIController;
import br.com.ifba.barbearia.entity.Barbearia;
import br.com.ifba.infrastructure.exception.NegocioException;
import java.awt.GridLayout;
import java.awt.Window;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class BarbeariaCadastroView extends JDialog {

    private final BarbeariaIController controller;
    private final JTextField txtNome = new JTextField(20);
    private final JTextField txtEndereco = new JTextField(20);

    public BarbeariaCadastroView(Window parent, BarbeariaIController controller) {
        super(parent, "Cadastrar barbearia", ModalityType.APPLICATION_MODAL);
        this.controller = controller;
        montarTela();
        pack();
        setLocationRelativeTo(parent);
    }

    private void montarTela() {
        JButton btnSalvar = new JButton("Salvar");
        JButton btnCancelar = new JButton("Cancelar");

        JPanel painel = new JPanel(new GridLayout(3, 2, 8, 8));
        painel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        painel.add(new JLabel("Nome:"));
        painel.add(txtNome);
        painel.add(new JLabel("Endereço:"));
        painel.add(txtEndereco);
        painel.add(btnSalvar);
        painel.add(btnCancelar);
        add(painel);

        btnSalvar.addActionListener(e -> salvar());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void salvar() {
        try {
            controller.save(new Barbearia(txtNome.getText().trim(), txtEndereco.getText().trim()));
            JOptionPane.showMessageDialog(this, "Barbearia cadastrada com sucesso.");
            dispose();
        } catch (NegocioException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException e) {
            log.error("Falha ao salvar a barbearia", e);
            JOptionPane.showMessageDialog(this, "Não foi possível salvar a barbearia.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}