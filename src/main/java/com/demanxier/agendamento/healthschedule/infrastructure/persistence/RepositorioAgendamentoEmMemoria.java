package com.demanxier.agendamento.healthschedule.infrastructure.persistence;

import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioDeAgendamento;
import com.demanxier.agendamento.healthschedule.application.usecases.ListarConsultasUseCase;
import com.demanxier.agendamento.healthschedule.domain.endities.Consulta;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositorioAgendamentoEmMemoria implements RepositorioDeAgendamento {

    // Simulando um banco de dados com uma lista estática
    private final List<Consulta> bancoDeDados = new ArrayList<>();

    @Override
    public boolean existeConsultaDeAgendamento(String idMedico, LocalDateTime horario) {
        // Se fosse um banco de dados seria um "SELECT * FROM..."
        return bancoDeDados.stream()
                .anyMatch(c-> c.getIdMedico().equals(idMedico) && c.getDataHorario().equals(horario));
    }

    @Override
    public void salvar(Consulta consulta) {
        bancoDeDados.add(consulta);
        System.out.println("LOG (Infra): Consulta salva no banco em memória: " + consulta.getDataHorario());
    }

    @Override
    public List<Consulta> listarTodas() {
        return new ArrayList<>(bancoDeDados);
    }
}
