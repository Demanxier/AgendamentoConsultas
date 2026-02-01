package com.demanxier.agendamento.healthschedule.application.gateways;

import com.demanxier.agendamento.healthschedule.domain.endities.Consulta;
import com.demanxier.agendamento.healthschedule.domain.endities.Paciente;

import java.time.LocalDateTime;
import java.util.List;

public interface RepositorioPaciente {

    void cadastrar(Paciente paciente);
    Paciente buscarPorId(String id);
}
