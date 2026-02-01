package com.demanxier.agendamento.healthschedule.application.usecases;

import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioDeAgendamento;
import com.demanxier.agendamento.healthschedule.domain.endities.Consulta;

import java.util.ArrayList;
import java.util.List;

public class ListarConsultasUseCase {

    private final RepositorioDeAgendamento repositorio;

    public ListarConsultasUseCase(RepositorioDeAgendamento repositorio){
        this.repositorio = repositorio;
    }

    public List<String> executar(){
        List<Consulta> consultas = repositorio.listarTodas();
        List<String> relatorio = new ArrayList<>();

        for(Consulta c : consultas){
            relatorio.add(String.format("Data: %s | Medico ID: %s | Paciente ID: %s",
                    c.getDataHorario(), c.getIdMedico(), c.getIdPaciente()));
        }
        return relatorio;
    }
}
