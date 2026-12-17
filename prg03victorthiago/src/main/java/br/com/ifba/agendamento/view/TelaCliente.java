/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.agendamento.view;

import br.com.ifba.agendamento.controller.AgendamentoIController;
import br.com.ifba.agendamento.entity.Agendamento;
import br.com.ifba.barbearia.controller.BarbeariaIController;
import br.com.ifba.pessoa.controller.BarbeiroIController;
import br.com.ifba.pessoa.entity.Cliente;
import br.com.ifba.servico.controller.ServicoIController;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TelaCliente extends JFrame {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR"));

    private final BarbeariaIController barbeariaController;
    private final ServicoIController servicoController;
    private final BarbeiroIController barbeiroController;
    private final AgendamentoIController agendamentoController;

    private final JLabel lblBoasVindas = new JLabel(" ");
    private final JButton btnSair = new JButton("Sair");
    private final JTabbedPane abas = new JTabbedPane();
    private final DefaultTableModel modeloAgendamentos = new DefaultTableModel(
            new Object[]{"Data e hora", "Barbearia", "Barbeiro", "Corte", "Preço", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabelaAgendamentos = new JTable(modeloAgendamentos);

    private Cliente cliente;
    private Runnable aoSair = () -> { };

    public TelaCliente(BarbeariaIController barbeariaController, ServicoIController servicoController,
            BarbeiroIController barbeiroController, AgendamentoIController agendamentoController) {
        super("AppBarber - Área do cliente");
        this.barbeariaController = barbeariaController; // recebe, não cria
        this.servicoController = servicoController;
        this.barbeiroController = barbeiroController;
        this.agendamentoController = agendamentoController;

        montarTela();
        // fechar a janela é o mesmo que sair: volta para o login
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                sair();
            }
        });
        setSize(760, 520);
        setLocationRelativeTo(null);
    }

    private void montarTela() {
        lblBoasVindas.setFont(lblBoasVindas.getFont().deriveFont(Font.BOLD, 16f));

        JPanel topo = new JPanel(new BorderLayout());
        topo.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
        topo.add(lblBoasVindas, BorderLayout.CENTER);
        topo.add(btnSair, BorderLayout.EAST);
        btnSair.addActionListener(e -> sair());

        add(topo, BorderLayout.NORTH);
        add(abas, BorderLayout.CENTER);
    }

    // chamada pelo login: monta as abas para este cliente e mostra a janela
    public void abrir(Cliente cliente, Runnable aoSair) {
        this.cliente = cliente;
        this.aoSair = aoSair;
        lblBoasVindas.setText("Olá, " + cliente.getNome() + "!");

        abas.removeAll();
        abas.addTab("Agendar horário", new PainelAgendamento(cliente, barbeariaController,
                servicoController, barbeiroController, agendamentoController, this::aposAgendar));
        abas.addTab("Meus agendamentos", new JScrollPane(tabelaAgendamentos));
        carregarAgendamentos();
        setVisible(true);
    }

    private void aposAgendar() {
        carregarAgendamentos();
        abas.setSelectedIndex(1); // mostra o novo agendamento na lista
    }

    private void carregarAgendamentos() {
        modeloAgendamentos.setRowCount(0);
        try {
            for (Agendamento agendamento : agendamentoController.findByCliente(cliente)) {
                modeloAgendamentos.addRow(new Object[]{
                    agendamento.getDataHora().format(FORMATO_DATA),
                    agendamento.getBarbearia().getNome(),
                    agendamento.getBarbeiro().getNome(),
                    agendamento.getServico().getNome(),
                    MOEDA.format(agendamento.getServico().getPreco()),
                    agendamento.getStatus()
                });
            }
        } catch (RuntimeException e) {
            log.error("Falha ao carregar os agendamentos do cliente", e);
            JOptionPane.showMessageDialog(this,
                    "Não foi possível carregar os seus agendamentos. Verifique se o banco de dados está acessível.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void sair() {
        setVisible(false);
        aoSair.run();
    }
}