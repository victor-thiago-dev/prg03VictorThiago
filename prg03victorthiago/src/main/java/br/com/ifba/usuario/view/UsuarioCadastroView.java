package br.com.ifba.usuario.view;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import br.com.ifba.barbearia.controller.BarbeariaIController;
import br.com.ifba.barbearia.entity.Barbearia;
import br.com.ifba.barbearia.view.BarbeariaCadastroView;
import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.pessoa.entity.Admin;
import br.com.ifba.pessoa.entity.Barbeiro;
import br.com.ifba.pessoa.entity.Cliente;
import br.com.ifba.pessoa.entity.Pessoa;
import br.com.ifba.usuario.controller.UsuarioIController;
import br.com.ifba.usuario.entity.StatusUsuario;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.validar.ValidadorUsuario;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class UsuarioCadastroView extends JDialog {

    private static final String CLIENTE = "Cliente";
    private static final String ADMIN = "Admin";
    private static final String BARBEIRO = "Barbeiro";

    private final UsuarioIController controller;
    private final BarbeariaIController barbeariaController;

    private final JComboBox<String> cmbTipo = new JComboBox<>(new String[]{CLIENTE, ADMIN, BARBEIRO});
    private final JTextField txtNome = new JTextField(20);
    private final JTextField txtCpf = new JTextField(20);
    private final JTextField txtTelefone = new JTextField(20);
    private final JTextField txtEmail = new JTextField(20);
    private final JTextField txtLogin = new JTextField(20);
    private final JPasswordField txtSenha = new JPasswordField(20);
    private final JPasswordField txtConfirmarSenha = new JPasswordField(20);
    private final JComboBox<StatusUsuario> cmbStatus = new JComboBox<>(StatusUsuario.values());

    // campos que só aparecem para barbeiro
    private final JLabel lblEspecialidade = new JLabel("Especialidade:");
    private final JTextField txtEspecialidade = new JTextField(20);
    private final JLabel lblBarbearia = new JLabel("Barbearia:");
    private final JComboBox<Barbearia> cmbBarbearia = new JComboBox<>();
    private final JPanel painelBarbearia = new JPanel(new BorderLayout(5, 0));

    private final JButton btnNovaBarbearia = new JButton("Nova");
    private final JButton btnSalvar = new JButton("Salvar");
    private final JButton btnCancelar = new JButton("Cancelar");

    public UsuarioCadastroView(Frame parent, UsuarioIController controller,
            BarbeariaIController barbeariaController) {
        super(parent, "Cadastrar usuário", true);
        this.controller = controller;
        this.barbeariaController = barbeariaController;
        montarTela();
        carregarBarbearias();
        mostrarCamposDoTipo();
        setLocationRelativeTo(parent);
    }

    private void montarTela() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        // mostra o nome da barbearia na lista
        cmbBarbearia.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> lista, Object valor,
                    int indice, boolean selecionado, boolean foco) {
                Object texto = valor instanceof Barbearia b ? b.getNome() : valor;
                return super.getListCellRendererComponent(lista, texto, indice, selecionado, foco);
            }
        });
        painelBarbearia.add(cmbBarbearia, BorderLayout.CENTER);
        painelBarbearia.add(btnNovaBarbearia, BorderLayout.EAST);

        addLinha(form, 0, new JLabel("Tipo:"), cmbTipo);
        addLinha(form, 1, new JLabel("Nome:"), txtNome);
        addLinha(form, 2, new JLabel("CPF:"), txtCpf);
        addLinha(form, 3, new JLabel("Telefone:"), txtTelefone);
        addLinha(form, 4, new JLabel("E-mail:"), txtEmail);
        addLinha(form, 5, new JLabel("Login:"), txtLogin);
        addLinha(form, 6, new JLabel("Senha:"), txtSenha);
        addLinha(form, 7, new JLabel("Confirmar senha:"), txtConfirmarSenha);
        addLinha(form, 8, new JLabel("Status:"), cmbStatus);
        addLinha(form, 9, lblEspecialidade, txtEspecialidade);
        addLinha(form, 10, lblBarbearia, painelBarbearia);

        JPanel botoes = new JPanel();
        botoes.add(btnSalvar);
        botoes.add(btnCancelar);

        cmbTipo.addActionListener(e -> mostrarCamposDoTipo());
        btnNovaBarbearia.addActionListener(e -> novaBarbearia());
        btnSalvar.addActionListener(e -> salvar());
        btnCancelar.addActionListener(e -> dispose());

        setLayout(new BorderLayout());
        add(form, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);
    }

    private void addLinha(JPanel painel, int linha, JLabel rotulo, JComponent campo) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.gridy = linha;

        c.gridx = 0;
        c.anchor = GridBagConstraints.EAST;
        painel.add(rotulo, c);

        c.gridx = 1;
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        painel.add(campo, c);
    }

    private boolean ehBarbeiro() {
        return BARBEIRO.equals(cmbTipo.getSelectedItem());
    }

    private void mostrarCamposDoTipo() {
        boolean barbeiro = ehBarbeiro();
        lblEspecialidade.setVisible(barbeiro);
        txtEspecialidade.setVisible(barbeiro);
        lblBarbearia.setVisible(barbeiro);
        painelBarbearia.setVisible(barbeiro);
        pack(); // ajusta o tamanho da janela
    }

    private void carregarBarbearias() {
        cmbBarbearia.removeAllItems();
        try {
            barbeariaController.findAll().forEach(cmbBarbearia::addItem);
        } catch (RuntimeException e) {
            log.error("Falha ao carregar as barbearias", e);
            aviso("Não foi possível carregar as barbearias.");
        }
    }

    private void novaBarbearia() {
        new BarbeariaCadastroView(this, barbeariaController).setVisible(true);
        carregarBarbearias();
    }

    private void salvar() {
        if (existeCampoEmBranco()) {
            aviso("Preencha todos os campos.");
            return;
        }
        if (ehBarbeiro() && cmbBarbearia.getSelectedItem() == null) {
            aviso("Selecione ou cadastre uma barbearia.");
            return;
        }
        if (!senhasConferem()) {
            aviso("As senhas não conferem.");
            return;
        }
        gravar(montarUsuario());
    }

    private boolean existeCampoEmBranco() {
        if (ehBarbeiro() && txtEspecialidade.getText().isBlank()) {
            return true;
        }
        return !ValidadorUsuario.camposPreenchidos(txtNome.getText(), txtCpf.getText(),
                txtTelefone.getText(), txtEmail.getText(), txtLogin.getText(), lerSenha());
    }

    private boolean senhasConferem() {
        return ValidadorUsuario.senhasIguais(lerSenha(), new String(txtConfirmarSenha.getPassword()));
    }

    private String lerSenha() {
        return new String(txtSenha.getPassword());
    }

    private Pessoa montarPessoa() {
        String nome = txtNome.getText().trim();
        String cpf = txtCpf.getText().trim();
        String telefone = txtTelefone.getText().trim();
        String email = txtEmail.getText().trim();

        if (ADMIN.equals(cmbTipo.getSelectedItem())) {
            return new Admin(nome, cpf, telefone, email);
        }
        if (ehBarbeiro()) {
            Barbeiro barbeiro = new Barbeiro(nome, cpf, telefone, email,
                    txtEspecialidade.getText().trim());
            barbeiro.setBarbearia((Barbearia) cmbBarbearia.getSelectedItem());
            return barbeiro;
        }
        return new Cliente(nome, cpf, telefone, email);
    }

    private Usuario montarUsuario() {
        Usuario usuario = new Usuario(montarPessoa(), txtLogin.getText().trim(), lerSenha());
        usuario.setStatus((StatusUsuario) cmbStatus.getSelectedItem());
        return usuario;
    }

    private void gravar(Usuario usuario) {
        try {
            controller.save(usuario);
            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso.");
            dispose();
        } catch (NegocioException e) {
            aviso(e.getMessage());
        } catch (RuntimeException e) {
            log.error("Falha ao salvar o usuário", e);
            JOptionPane.showMessageDialog(this,
                    "Não foi possível salvar. Verifique se CPF, e-mail ou login já estão cadastrados "
                    + "e se o banco de dados está acessível.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void aviso(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }
}