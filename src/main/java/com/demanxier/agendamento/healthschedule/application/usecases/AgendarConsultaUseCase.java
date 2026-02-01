package com.demanxier.agendamento.healthschedule.application.usecases;

import com.demanxier.agendamento.healthschedule.application.dto.AgendarConsultaRequest;
import com.demanxier.agendamento.healthschedule.application.dto.AgendarConsultaResponse;
import com.demanxier.agendamento.healthschedule.application.gateways.Notificador;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioDeAgendamento;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioMedico;
import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioPaciente;
import com.demanxier.agendamento.healthschedule.domain.endities.Consulta;

public class AgendarConsultaUseCase {

    // Dependemos da abstração, não da implantação concreta.
    private final RepositorioDeAgendamento repositorio;
    private final RepositorioMedico repoMedico;
    private final RepositorioPaciente repoPaciente;
    private final Notificador notificador;

    public AgendarConsultaUseCase(
            RepositorioDeAgendamento repositorio,
            RepositorioMedico repoMedico,
            RepositorioPaciente repoPaciente,
            Notificador notificador){
        this.repositorio = repositorio;
        this.repoMedico = repoMedico;
        this.repoPaciente = repoPaciente;
        this.notificador = notificador;
    }


    public AgendarConsultaResponse executar(AgendarConsultaRequest request){

        if(repoMedico.buscarPorId(request.getIdMedico()) == null){
            return new AgendarConsultaResponse(false, "Médico não encontrado!");
        }

        if (repoPaciente.buscarPorId(request.getIdPaciente()) == null){
            return new AgendarConsultaResponse(false, "Paciente não encontrado!");
        }

        boolean horarioOcupado = repositorio.existeConsultaDeAgendamento(
                request.getIdMedico(),
                request.getDataHorario()
        );

        if(horarioOcupado){
            return new AgendarConsultaResponse(false, "Médico indisponível neste horário.");
        }

        try {
            //2. Criar a Entidade (Validação de domínio ocorrem no construtor da Entidade)
            Consulta novaConsulta = new Consulta(
                    request.getIdMedico(),
                    request.getIdPaciente(),
                    request.getDataHorario()
            );

            //3. Persistir
            repositorio.salvar(novaConsulta);

            // Nota: Estamos usando o ID do paciente como "destinatário" para simplificar.
            // Em uma situação real, seria buscado o email do paciente no repositório anterior.
            String msg = "Olá, sua consulta foi agendada para: " + request.getDataHorario();
            notificador.enviar(msg, request.getIdPaciente());

            return new AgendarConsultaResponse(true, "Agendamento realizado com sucesso.");
        }catch (IllegalArgumentException e){
            return new AgendarConsultaResponse(false, e.getMessage());
        }
    }
}
