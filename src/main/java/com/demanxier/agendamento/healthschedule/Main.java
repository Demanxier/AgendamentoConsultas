package com.demanxier.agendamento.healthschedule;

import com.demanxier.agendamento.healthschedule.application.gateways.Notificador;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioDeAgendamento;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioMedico;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioPaciente;
import com.demanxier.agendamento.healthschedule.application.usecases.AgendarConsultaUseCase;
import com.demanxier.agendamento.healthschedule.application.usecases.CadastrarMedicoUseCase;
import com.demanxier.agendamento.healthschedule.application.usecases.CadastrarPacienteUseCase;
import com.demanxier.agendamento.healthschedule.application.usecases.ListarConsultasUseCase;
import com.demanxier.agendamento.healthschedule.infrastructure.controlles.ConsoleController;
import com.demanxier.agendamento.healthschedule.infrastructure.notifications.NotificadorEmail;
import com.demanxier.agendamento.healthschedule.infrastructure.persistence.RepositorioAgendamentoEmMemoria;
import com.demanxier.agendamento.healthschedule.infrastructure.persistence.RepositorioMedicoEmMemoria;
import com.demanxier.agendamento.healthschedule.infrastructure.persistence.RepositorioPacienteEmMemoria;

public class Main {
    public static void main(String[] args) {
        // Composition Root: injeção de dependências manual
        RepositorioDeAgendamento repositorio = new RepositorioAgendamentoEmMemoria();
        RepositorioMedico repoMedico = new RepositorioMedicoEmMemoria();
        RepositorioPaciente repoPaciente = new RepositorioPacienteEmMemoria();
        Notificador notificador = new NotificadorEmail();

        CadastrarMedicoUseCase medicoUseCase = new CadastrarMedicoUseCase(repoMedico, notificador);
        CadastrarPacienteUseCase pacienteUseCase = new CadastrarPacienteUseCase(repoPaciente, notificador);
        AgendarConsultaUseCase agendarUseCase = new AgendarConsultaUseCase(repositorio, repoMedico, repoPaciente, notificador);
        ListarConsultasUseCase listarConsultasUseCase = new ListarConsultasUseCase(repositorio);

        ConsoleController controller = new ConsoleController(
                agendarUseCase,
                medicoUseCase,
                pacienteUseCase,
                listarConsultasUseCase
        );

        controller.iniciar();
    }
}
