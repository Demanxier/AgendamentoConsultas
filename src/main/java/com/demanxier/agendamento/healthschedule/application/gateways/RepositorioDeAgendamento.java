package com.demanxier.agendamento.healthschedule.application.gateways;

import com.demanxier.agendamento.healthschedule.domain.endities.Consulta;

import java.time.LocalDateTime;
import java.util.List;

public interface RepositorioDeAgendamento {

    boolean existeConsultaDeAgendamento(String idMedico, LocalDateTime horario);
    void salvar(Consulta consulta);

    List<Consulta> listarTodas();

}
