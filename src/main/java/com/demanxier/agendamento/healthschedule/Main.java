package com.demanxier.agendamento.healthschedule;

import com.demanxier.agendamento.healthschedule.application.dto.AgendarConsultaRequest;
import com.demanxier.agendamento.healthschedule.application.dto.AgendarConsultaResponse;
import com.demanxier.agendamento.healthschedule.application.gateways.Notificador;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioDeAgendamento;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioMedico;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioPaciente;
import com.demanxier.agendamento.healthschedule.application.usecases.AgendarConsultaUseCase;
import com.demanxier.agendamento.healthschedule.application.usecases.CadastrarMedicoUseCase;
import com.demanxier.agendamento.healthschedule.application.usecases.CadastrarPacienteUseCase;
import com.demanxier.agendamento.healthschedule.infrastructure.controlles.ConsoleController;
import com.demanxier.agendamento.healthschedule.infrastructure.notifications.NotificadorEmail;
import com.demanxier.agendamento.healthschedule.infrastructure.persistence.RepositorioAgendamentoEmMemoria;
import com.demanxier.agendamento.healthschedule.infrastructure.persistence.RepositorioMedicoEmMemoria;
import com.demanxier.agendamento.healthschedule.infrastructure.persistence.RepositorioPacienteEmMemoria;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args){

        RepositorioDeAgendamento repositorio = new RepositorioAgendamentoEmMemoria();
        RepositorioMedico repoMedico = new RepositorioMedicoEmMemoria();
        RepositorioPaciente repoPaciente = new RepositorioPacienteEmMemoria();

        Notificador notificador = new NotificadorEmail();

        CadastrarMedicoUseCase medicoUseCase = new CadastrarMedicoUseCase(repoMedico, notificador);

        CadastrarPacienteUseCase pacienteUseCase = new CadastrarPacienteUseCase(repoPaciente, notificador);

        AgendarConsultaUseCase useCase = new AgendarConsultaUseCase(repositorio, repoMedico, repoPaciente, notificador);

        ConsoleController controller = new ConsoleController(useCase, medicoUseCase, pacienteUseCase);

        controller.iniciar();







        /* Implementação sem o Console Controller
        //1. Configuração da Injeção de Dependência (Manual)
        // Criado a implementação concreta do repositório
        RepositorioDeAgendamento repositorio = new RepositorioAgendamentoEmMemoria();
        Notificador notificador = new NotificadorEmail();

        //Criado o Caso de Uso injetando o repositório
        AgendarConsultaUseCase useCase = new AgendarConsultaUseCase(repositorio, notificador);


        // 2. Simulação de Uso (O que viria de um Controller/API)
        System.out.println("--- Tentativa 1: Agendar para amanhã ---");
        AgendarConsultaRequest request1 = new AgendarConsultaRequest(
                "medico222",
                "paciente777",
                LocalDateTime.now().plusDays(1)//Amanhã
        );
        AgendarConsultaResponse response1 = useCase.executar(request1);
        System.out.println("Resultado: " + response1.getMensagem());
        System.out.println(notificador);

        System.out.println("\n--- Tentativa 2: Agendar no passado (Deve falhar pela Entidade) ---");
        AgendarConsultaRequest request2 = new AgendarConsultaRequest(
                "medico123",
                "paciente999",
                LocalDateTime.now().minusDays(1) // Ontem
        );
        AgendarConsultaResponse response2 = useCase.executar(request2);
        System.out.println("Resultado: " + response2.getMensagem());

        System.out.println("\n--- Tentativa 3: Agendar no MESMO horário (Deve falhar) ---");
        AgendarConsultaResponse response3 = useCase.executar(request1);
        System.out.println("Resultado: " + response3.getMensagem());

         */
    }
}
