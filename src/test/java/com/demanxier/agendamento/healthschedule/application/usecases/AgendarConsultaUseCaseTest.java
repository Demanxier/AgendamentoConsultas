package com.demanxier.agendamento.healthschedule.application.usecases;

import com.demanxier.agendamento.healthschedule.application.dto.*;
import com.demanxier.agendamento.healthschedule.application.gateways.Notificador;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioDeAgendamento;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioMedico;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioPaciente;
import com.demanxier.agendamento.healthschedule.domain.endities.Medico;
import com.demanxier.agendamento.healthschedule.domain.endities.Paciente;
import com.demanxier.agendamento.healthschedule.infrastructure.persistence.RepositorioAgendamentoEmMemoria;
import com.demanxier.agendamento.healthschedule.infrastructure.persistence.RepositorioMedicoEmMemoria;
import com.demanxier.agendamento.healthschedule.infrastructure.persistence.RepositorioPacienteEmMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AgendarConsultaUseCaseTest {

    private RepositorioDeAgendamento repoAgendamento;
    private RepositorioMedico repoMedico;
    private RepositorioPaciente repoPaciente;
    private List<String> notificacoes;
    private CadastrarMedicoUseCase cadastrarMedico;
    private CadastrarPacienteUseCase cadastrarPaciente;
    private AgendarConsultaUseCase agendarConsulta;
    private ListarConsultasUseCase listarConsultas;

    @BeforeEach
    void setUp() {
        repoAgendamento = new RepositorioAgendamentoEmMemoria();
        repoMedico = new RepositorioMedicoEmMemoria();
        repoPaciente = new RepositorioPacienteEmMemoria();
        notificacoes = new ArrayList<>();
        Notificador notificadorFake = (msg, dest) -> notificacoes.add(dest + ":" + msg);

        cadastrarMedico = new CadastrarMedicoUseCase(repoMedico, notificadorFake);
        cadastrarPaciente = new CadastrarPacienteUseCase(repoPaciente, notificadorFake);
        agendarConsulta = new AgendarConsultaUseCase(repoAgendamento, repoMedico, repoPaciente, notificadorFake);
        listarConsultas = new ListarConsultasUseCase(repoAgendamento);
    }

    @Test
    void deveCadastrarMedicoEPacientePelosCasosDeUso() {
        CadastrarMedicoResponse medResp = cadastrarMedico.cadastrar(new CadastrarMedicoRequest("Dr. Carlos", "CRM-1234"));
        CadastrarPacienteResponse pacResp = cadastrarPaciente.cadastrar(new CadastrarPacienteRequest("Ana Souza", "12345678901"));

        assertTrue(medResp.isSucesso());
        assertTrue(pacResp.isSucesso());
    }

    @Test
    void deveAgendarEListarConsultaComSucesso() {
        Medico medico = new Medico(null, "Dr. Carlos", "CRM-1234");
        Paciente paciente = new Paciente(null, "Ana Souza", "12345678901");
        repoMedico.cadastrar(medico);
        repoPaciente.cadastrar(paciente);

        LocalDateTime horario = LocalDateTime.now().plusDays(2);
        AgendarConsultaResponse resp = agendarConsulta.executar(
                new AgendarConsultaRequest(medico.getId(), paciente.getId(), horario)
        );

        assertTrue(resp.isSucesso());
        assertEquals(1, listarConsultas.executar().size());
        assertFalse(notificacoes.isEmpty());
    }

    @Test
    void deveImpedirAgendamentoDuplicadoNoMesmoHorario() {
        Medico medico = new Medico(null, "Dr. Carlos", "CRM-1234");
        Paciente paciente = new Paciente(null, "Ana Souza", "12345678901");
        repoMedico.cadastrar(medico);
        repoPaciente.cadastrar(paciente);

        LocalDateTime horario = LocalDateTime.now().plusDays(3);
        agendarConsulta.executar(new AgendarConsultaRequest(medico.getId(), paciente.getId(), horario));
        AgendarConsultaResponse segunda = agendarConsulta.executar(
                new AgendarConsultaRequest(medico.getId(), paciente.getId(), horario)
        );

        assertFalse(segunda.isSucesso());
        assertTrue(segunda.getMensagem().toLowerCase().contains("indisponível"));
    }

    @Test
    void deveRecusarAgendamentoNoPassado() {
        Medico medico = new Medico(null, "Dr. Carlos", "CRM-1234");
        Paciente paciente = new Paciente(null, "Ana Souza", "12345678901");
        repoMedico.cadastrar(medico);
        repoPaciente.cadastrar(paciente);

        AgendarConsultaResponse resp = agendarConsulta.executar(
                new AgendarConsultaRequest(medico.getId(), paciente.getId(), LocalDateTime.now().minusDays(1))
        );

        assertFalse(resp.isSucesso());
    }
}
