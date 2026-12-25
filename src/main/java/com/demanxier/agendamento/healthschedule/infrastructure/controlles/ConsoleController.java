package com.demanxier.agendamento.healthschedule.infrastructure.controlles;

import com.demanxier.agendamento.healthschedule.application.dto.*;
import com.demanxier.agendamento.healthschedule.application.usecases.AgendarConsultaUseCase;
import com.demanxier.agendamento.healthschedule.application.usecases.CadastrarMedicoUseCase;
import com.demanxier.agendamento.healthschedule.application.usecases.CadastrarPacienteUseCase;
import com.demanxier.agendamento.healthschedule.application.usecases.ListarConsultasUseCase;
import com.demanxier.agendamento.healthschedule.domain.endities.Medico;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ConsoleController {

    private final AgendarConsultaUseCase agendarConsultaUseCase;
    private final CadastrarMedicoUseCase cadastrarMedicoUseCase;
    private final CadastrarPacienteUseCase cadastrarPacienteUseCase;
    private final ListarConsultasUseCase listarConsultasUseCase;
    private final Scanner scanner;

    public ConsoleController(
            AgendarConsultaUseCase agendarConsultaUseCase,
            CadastrarMedicoUseCase cadastrarMedicoUseCase,
            CadastrarPacienteUseCase cadastrarPacienteUseCase,
            ListarConsultasUseCase listarConsultasUseCase) {
        this.agendarConsultaUseCase = agendarConsultaUseCase;
        this.cadastrarMedicoUseCase = cadastrarMedicoUseCase;
        this.cadastrarPacienteUseCase = cadastrarPacienteUseCase;
        this.listarConsultasUseCase = listarConsultasUseCase;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean rodando = true;
        while (rodando) {
            System.out.println("\n=== HEALTH SCHEDULE SYSTEM ===");
            System.out.println("1. Cadastrar Médico");
            System.out.println("2. Cadastrar Paciente");
            System.out.println("3. Agendar Consulta");
            System.out.println("4. Listar Consultas");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1":
                    fluxoCadastrarMedico();
                    break;
                case "2":
                    fluxoCadastrarPaciente();
                    break;
                case "3":
                    fluxoAgendar();
                    break;
                case "4":
                    fluxoListarConsultas();
                    break;
                case "5":
                    rodando = false;
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private void fluxoListarConsultas() {
        System.out.println("\n--- Consultas Agendadas ---");
        List<String> consultas = listarConsultasUseCase.executar();
        if (consultas.isEmpty()) {
            System.out.println("Nenhuma consulta agendada até o momento.");
            return;
        }
        consultas.forEach(System.out::println);
    }

    private void fluxoAgendar(){
        System.out.println("\n--- Novo Agendamento ---");

        System.out.println("ID do Médico: ");
        String idMedico = scanner.nextLine();

        System.out.println("ID do Paciente: ");
        String idPaciente = scanner.nextLine();

        System.out.println("Data/Hora (dd/MM/yyyy HH:mm): ");
        String dataTexto = scanner.nextLine();

        try{
            //Conversão de entrada bruta (String) para Objeto Java
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            LocalDateTime dataHorario = LocalDateTime.parse(dataTexto, formatter);

            //1. Cria o DTO de Request
            AgendarConsultaRequest request = new AgendarConsultaRequest(idMedico, idPaciente, dataHorario);

            //2. Chama o Caso de Uso
            AgendarConsultaResponse response = agendarConsultaUseCase.executar(request);

            //3. Exibe o resultado(Presenter simples)
            if(response.isSucesso()){
                System.out.println("SUCESSO: " + response.getMensagem());
            }else {
                System.out.println("ERRO: " + response.getMensagem());
            }

        } catch (DateTimeParseException e) {
            System.out.println("Formato da data inválido. Use dia/mes/ano hora:minuto");
        }catch (Exception e){
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }

    private void fluxoCadastrarMedico(){
        System.out.println("Nome do médico: ");
        String nome = scanner.nextLine();
        System.out.println("CRM: ");
        String crm = scanner.nextLine();

        try{
            CadastrarMedicoRequest request = new CadastrarMedicoRequest(nome, crm);

            CadastrarMedicoResponse response = cadastrarMedicoUseCase.cadastrar(request);

            if (response.isSucesso()){
                System.out.println("SUCESSO: " + response.getMensagem());
            }else {
                System.out.println("ERRO: " + response.getMensagem());
            }
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

    }

    private void fluxoCadastrarPaciente(){
        System.out.println("Nome do Paciente: ");
        String nome = scanner.nextLine();
        System.out.println("CPF: ");
        String cpf = scanner.nextLine();

        try{
            CadastrarPacienteRequest request = new CadastrarPacienteRequest(nome, cpf);

            CadastrarPacienteResponse response = cadastrarPacienteUseCase.cadastrar(request);

            if (response.isSucesso()){
                System.out.println("SUCESSO: " + response.getMensagem());
            }else {
                System.out.println("Erro: " + response.getMensagem());
            }
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

    }
}
