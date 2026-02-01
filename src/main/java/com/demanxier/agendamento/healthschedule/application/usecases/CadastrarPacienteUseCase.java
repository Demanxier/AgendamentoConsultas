package com.demanxier.agendamento.healthschedule.application.usecases;

import com.demanxier.agendamento.healthschedule.application.dto.CadastrarPacienteRequest;
import com.demanxier.agendamento.healthschedule.application.dto.CadastrarPacienteResponse;
import com.demanxier.agendamento.healthschedule.application.gateways.Notificador;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioMedico;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioPaciente;
import com.demanxier.agendamento.healthschedule.domain.endities.Paciente;

public class CadastrarPacienteUseCase {
    private final RepositorioPaciente repoPaciente;
    private final Notificador notificador;

    public CadastrarPacienteUseCase(
            RepositorioPaciente repoPaciente,
            Notificador notificador){
        this.repoPaciente = repoPaciente;
        this.notificador = notificador;
    }

    public CadastrarPacienteResponse cadastrar(CadastrarPacienteRequest request){
        try {
            Paciente novoPaciente = new Paciente(
                    request.getId(),
                    request.getNome(),
                    request.getCpf()
            );

            repoPaciente.cadastrar(novoPaciente);

            String msg = "Olá, Info do Paciente: " + request.getId() +" | " + request.getNome();
            notificador.enviar(msg, request.getId());

            return new CadastrarPacienteResponse(true, "Cadastro realizado com sucesso.");
        } catch (IllegalArgumentException e) {
            return new CadastrarPacienteResponse(false, e.getMessage());
        }
    }

}
