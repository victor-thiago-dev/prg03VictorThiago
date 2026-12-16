/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.agendamento.view;

import br.com.ifba.agendamento.controller.AgendamentoIController;
import br.com.ifba.agendamento.entity.Agendamento;
import br.com.ifba.barbearia.controller.BarbeariaIController;
import br.com.ifba.barbearia.entity.Barbearia;
import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.pessoa.controller.BarbeiroIController;
import br.com.ifba.pessoa.entity.Barbeiro;
import br.com.ifba.pessoa.entity.Cliente;
import br.com.ifba.servico.controller.ServicoIController;
import br.com.ifba.servico.entity.Servico;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AgendamentoView extends JDialog {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm");
    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR"));

    private final Cliente cliente;
    private final BarbeariaIController barbeariaController;
    private final ServicoIController servicoController;
    private final BarbeiroIController barbeiroController;
    private final AgendamentoIController agendamentoController;

    private final JComboBox<Barbearia> cmbBarbearia = new JComboBox<>();
    private final JSpinner spnData = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
    private final JComboBox<LocalTime> cmbHorario = new JComboBox<>();
    private final JPanel pnlServicos = new JPanel(new GridLayout(0, 1));
    private final ButtonGroup grupoServicos = new ButtonGroup();
    private final JComboBox<Barbeiro> cmbBarbeiro = new JComboBox<>();
    private final JLabel lblAviso = new JLabel(" ");
    private final JButton btnAgendar = new JButton("Agendar");
    private final JButton btnCancelar = new JButton("Cancelar");

    // enquanto as opções carregam, os combos disparam eventos que não devem consultar nada
    private boolean carregando = true;

    public AgendamentoView(Frame parent, Cliente cliente, BarbeariaIController barbeariaController,
            ServicoIController servicoController, BarbeiroIController barbeiroController,
            AgendamentoIController agendamentoController) {
        super(parent, "Agendar horário", true);
        this.cliente = cliente;
        this.barbeariaController = barbeariaController;
        this.servicoController = servicoController;
        this.barbeiroController = barbeiroController;
        this.agendamentoController = agendamentoController;

        montarTela();
        carregarOpcoes();
        carregando = false;
        atualizarBarbeiros();

        pack();
        setLocationRelativeTo(parent);
    }

    private void montarTela() {
        spnData.setEditor(new JSpinner.DateEditor(spnData, "dd/MM/yyyy"));
        mostrarTexto(cmbBarbearia, Barbearia::getNome);
        mostrarTexto(cmbBarbeiro, Barbeiro::getNome);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        addLinha(form, 0, "1. Barbearia:", cmbBarbearia);
        addLinha(form, 1, "2. Data:", spnData);
        addLinha(form, 2, "    Horário:", cmbHorario);
        addLinha(form, 3, "3. Tipo de corte:", pnlServicos);
        addLinha(form, 4, "4. Barbeiro:", cmbBarbeiro);
        addLinha(form, 5, "", lblAviso);

        JPanel botoes = new JPanel();
        botoes.add(btnAgendar);
        botoes.add(btnCancelar);

        cmbBarbearia.addActionListener(e -> atualizarBarbeiros());
        spnData.addChangeListener(e -> atualizarBarbeiros());
        cmbHorario.addActionListener(e -> atualizarBarbeiros());
        btnAgendar.addActionListener(e -> agendar());
        btnCancelar.addActionListener(e -> dispose());

        setLayout(new BorderLayout());
        add(form, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);
    }

    private void addLinha(JPanel painel, int linha, String rotulo, JComponent campo) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.gridy = linha;

        c.gridx = 0;
        c.anchor = GridBagConstraints.NORTHEAST;
        painel.add(new JLabel(rotulo), c);

        c.gridx = 1;
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        painel.add(campo, c);
    }

    private void carregarOpcoes() {
        try {
            for (Barbearia barbearia : barbeariaController.findAll()) {
                cmbBarbearia.addItem(barbearia);
            }
            for (int hora = 9; hora < 18; hora++) {
                cmbHorario.addItem(LocalTime.of(hora, 0));
                cmbHorario.addItem(LocalTime.of(hora, 30));
            }
            boolean primeiro = true;
            for (Servico servico : servicoController.findAll()) {
                JRadioButton opcao = new JRadioButton(servico.getNome() + "  ("
                        + MOEDA.format(servico.getPreco()) + ", " + servico.getDuracaoMinutos() + " min)");
                opcao.putClientProperty("servico", servico);
                opcao.addActionListener(e -> atualizarBarbeiros());
                grupoServicos.add(opcao);
                pnlServicos.add(opcao);
                if (primeiro) {
                    opcao.setSelected(true);
                    primeiro = false;
                }
            }
        } catch (RuntimeException e) {
            log.error("Falha ao carregar as opções de agendamento", e);
            JOptionPane.showMessageDialog(this,
                    "Não foi possível carregar as opções. Verifique se o banco de dados está acessível.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // a lista de barbeiros depende da barbearia, do corte, da data e do horário
    private void atualizarBarbeiros() {
        if (carregando) {
            return;
        }
        cmbBarbeiro.removeAllItems();
        lblAviso.setText(" ");

        Barbearia barbearia = (Barbearia) cmbBarbearia.getSelectedItem();
        Servico servico = servicoSelecionado();
        LocalDateTime dataHora = dataHoraSelecionada();
        if (barbearia == null || servico == null || dataHora == null) {
            return;
        }
        try {
            List<Barbeiro> candidatos = barbeiroController.findByBarbeariaAndServico(barbearia, servico);
            List<Barbeiro> livres = agendamentoController.findBarbeirosLivres(candidatos, servico, dataHora);
            livres.forEach(cmbBarbeiro::addItem);
            if (livres.isEmpty()) {
                lblAviso.setText("Nenhum barbeiro disponível nesse horário.");
            }
        } catch (NegocioException e) {
            lblAviso.setText(e.getMessage());
        } catch (RuntimeException e) {
            log.error("Falha ao consultar os barbeiros disponíveis", e);
            lblAviso.setText("Não foi possível consultar os barbeiros.");
        }
    }

    private void agendar() {
        Barbearia barbearia = (Barbearia) cmbBarbearia.getSelectedItem();
        Barbeiro barbeiro = (Barbeiro) cmbBarbeiro.getSelectedItem();
        Servico servico = servicoSelecionado();
        LocalDateTime dataHora = dataHoraSelecionada();
        try {
            agendamentoController.save(new Agendamento(cliente, barbeiro, barbearia, servico, dataHora));
            JOptionPane.showMessageDialog(this, "Agendado: " + servico.getNome() + " com "
                    + barbeiro.getNome() + " em " + dataHora.format(FORMATO) + ".");
            dispose();
        } catch (NegocioException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
            atualizarBarbeiros();
        } catch (RuntimeException e) {
            log.error("Falha ao agendar", e);
            JOptionPane.showMessageDialog(this,
                    "Não foi possível agendar. Verifique se o banco de dados está acessível.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Servico servicoSelecionado() {
        Enumeration<AbstractButton> botoes = grupoServicos.getElements();
        while (botoes.hasMoreElements()) {
            AbstractButton botao = botoes.nextElement();
            if (botao.isSelected()) {
                return (Servico) botao.getClientProperty("servico");
            }
        }
        return null;
    }

    private LocalDateTime dataHoraSelecionada() {
        LocalTime hora = (LocalTime) cmbHorario.getSelectedItem();
        if (hora == null) {
            return null;
        }
        LocalDate dia = ((Date) spnData.getValue()).toInstant()
                .atZone(ZoneId.systemDefault()).toLocalDate();
        return LocalDateTime.of(dia, hora);
    }

    // mostra o nome no combo (sem isso apareceria o toString completo da entidade)
    private static <T> void mostrarTexto(JComboBox<T> combo, Function<T, String> texto) {
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            @SuppressWarnings("unchecked")
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value != null) {
                    setText(texto.apply((T) value));
                }
                return this;
            }
        });
    }
}