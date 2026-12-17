/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.agendamento.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import br.com.ifba.agendamento.entity.Agendamento;
import br.com.ifba.barbearia.entity.Barbearia;
import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.pessoa.entity.Barbeiro;
import br.com.ifba.pessoa.entity.Cliente;
import br.com.ifba.servico.entity.Servico;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AgendamentoServiceTest {

    private AgendamentoIService service;
    private Barbearia central;
    private Servico corte;
    private Servico corteEBarba;
    private Barbeiro joao;
    private Barbeiro pedro;
    private Cliente ana;

    @BeforeEach
    void preparar() {
        service = new AgendamentoService(new FakeAgendamentoDao());

        central = new Barbearia("Barbearia Central", "Rua Principal, 100");
        central.setId(1L);
        corte = new Servico("corte", new BigDecimal("35.00"), 30);
        corteEBarba = new Servico("corte e barba", new BigDecimal("55.00"), 60);

        joao = barbeiro("João", "11111111111", "joao@exemplo.com", 10L);
        pedro = barbeiro("Pedro", "22222222222", "pedro@exemplo.com", 11L);
        ana = new Cliente("Ana", "33333333333", "74999990000", "ana@exemplo.com");
        ana.setId(20L);
    }

    private Barbeiro barbeiro(String nome, String cpf, String email, Long id) {
        Barbeiro barbeiro = new Barbeiro(nome, cpf, "74999990000", email, "Degradê");
        barbeiro.setId(id);
        barbeiro.setBarbearia(central);
        barbeiro.adicionarServico(corte);
        return barbeiro;
    }

    private LocalDateTime amanhaAs(int hora, int minuto) {
        return LocalDate.now().plusDays(1).atTime(hora, minuto);
    }

    private Agendamento agendamento(Barbeiro barbeiro, Servico servico, LocalDateTime dataHora) {
        return new Agendamento(ana, barbeiro, central, servico, dataHora);
    }

    @Test
    void deveAgendarQuandoTudoEstaCerto() {
        Agendamento agendamento = agendamento(joao, corte, amanhaAs(10, 0));

        assertDoesNotThrow(() -> service.save(agendamento));
        assertNotNull(agendamento.getId());
    }

    @Test
    void naoDeveAgendarNoPassado() {
        Agendamento agendamento = agendamento(joao, corte, LocalDate.now().minusDays(1).atTime(10, 0));

        assertThrows(NegocioException.class, () -> service.save(agendamento));
    }

    @Test
    void naoDeveAgendarAntesDaAbertura() {
        Agendamento agendamento = agendamento(joao, corte, amanhaAs(8, 30));

        assertThrows(NegocioException.class, () -> service.save(agendamento));
    }

    @Test
    void naoDeveAgendarSeOCorteTerminaDepoisDoFechamento() {
        Agendamento agendamento = agendamento(joao, corte, amanhaAs(17, 45));

        assertThrows(NegocioException.class, () -> service.save(agendamento));
    }

    @Test
    void devePermitirOUltimoHorarioQueTerminaNoFechamento() {
        Agendamento agendamento = agendamento(joao, corte, amanhaAs(17, 30));

        assertDoesNotThrow(() -> service.save(agendamento));
    }

    @Test
    void naoDeveAgendarComBarbeiroDeOutraBarbearia() {
        joao.setBarbearia(new Barbearia("Barbearia Norte", "Avenida Norte, 250"));
        Agendamento agendamento = agendamento(joao, corte, amanhaAs(10, 0));

        assertThrows(NegocioException.class, () -> service.save(agendamento));
    }

    @Test
    void naoDeveAgendarCorteQueOBarbeiroNaoRealiza() {
        Agendamento agendamento = agendamento(joao, corteEBarba, amanhaAs(10, 0));

        assertThrows(NegocioException.class, () -> service.save(agendamento));
    }

    @Test
    void naoDeveAgendarDoisClientesNoMesmoHorarioComOMesmoBarbeiro() {
        service.save(agendamento(joao, corte, amanhaAs(10, 0)));
        Agendamento conflito = agendamento(joao, corte, amanhaAs(10, 0));

        assertThrows(NegocioException.class, () -> service.save(conflito));
    }

    @Test
    void devePermitirHorariosSeguidosComOMesmoBarbeiro() {
        service.save(agendamento(joao, corte, amanhaAs(10, 0)));
        Agendamento seguinte = agendamento(joao, corte, amanhaAs(10, 30));

        assertDoesNotThrow(() -> service.save(seguinte));
    }

    @Test
    void deveListarSoOsBarbeirosLivresNoHorario() {
        service.save(agendamento(joao, corte, amanhaAs(10, 0)));

        List<Barbeiro> livres = service.findBarbeirosLivres(List.of(joao, pedro), corte, amanhaAs(10, 0));

        assertEquals(List.of(pedro), livres);
    }
    
    @Test
    void deveListarSoOsAgendamentosDoCliente() {
        Cliente carlos = new Cliente("Carlos", "44444444444", "74999990000", "carlos@exemplo.com");
        carlos.setId(21L);
        service.save(agendamento(joao, corte, amanhaAs(10, 0)));                        // da Ana
        service.save(new Agendamento(carlos, pedro, central, corte, amanhaAs(11, 0)));  // do Carlos

        List<Agendamento> daAna = service.findByCliente(ana);

        assertEquals(1, daAna.size());
        assertEquals(joao, daAna.get(0).getBarbeiro());
    }
}