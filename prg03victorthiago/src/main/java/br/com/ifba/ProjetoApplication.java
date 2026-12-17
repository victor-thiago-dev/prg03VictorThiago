/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba;

import br.com.ifba.login.view.TelaLogin;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@Slf4j
@SpringBootApplication
public class ProjetoApplication {

    public static void main(String[] args) {
        definirVisual(); // antes de qualquer tela existir

        ConfigurableApplicationContext context = new SpringApplicationBuilder(ProjetoApplication.class)
                .headless(false) // obrigatório em aplicação desktop
                .run(args);

        // a tela vem pronta do contêiner, com controller, service e dao já dentro
        TelaLogin login = context.getBean(TelaLogin.class);
        SwingUtilities.invokeLater(() -> login.setVisible(true));
    }

    private static void definirVisual() {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException e) {
            log.warn("Nimbus indisponível, seguindo com o visual padrão", e);
        }
    }
}