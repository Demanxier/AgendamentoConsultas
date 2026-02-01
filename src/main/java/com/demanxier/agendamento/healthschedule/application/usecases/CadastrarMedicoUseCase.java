package com.demanxier.agendamento.healthschedule.application.usecases;

import com.demanxier.agendamento.healthschedule.application.dto.CadastrarMedicoRequest;
import com.demanxier.agendamento.healthschedule.application.dto.CadastrarMedicoResponse;
import com.demanxier.agendamento.healthschedule.application.gateways.Notificador;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioMedico;
import com.demanxier.agendamento.healthschedule.domain.endities.Medico;

public class CadastrarMedicoUseCase {

    private final RepositorioMedico repoMedico;
    private final Notificador notificador;

    public CadastrarMedicoUseCase(
            RepositorioMedico repoMedico,
            Notificador notificador){
        this.repoMedico = repoMedico;
        this.notificador = notificador;
    }

    public CadastrarMedicoResponse cadastrar(CadastrarMedicoRequest request){
        try {
            Medico novoMedico = new Medico(
                    request.getId(),
                    request.getNome(),
                    request.getCrm()
            );

            repoMedico.cadastrar(novoMedico);

            String msg = "Olá, Info do Médico: " + request.getId() + " | " + request.getNome();
            notificador.enviar(msg, request.getId());

            return new CadastrarMedicoResponse(true, "Médico cadastrado com sucesso.");

        } catch (IllegalArgumentException e) {
            return new CadastrarMedicoResponse(false, e.getMessage());
        }
    }
}
