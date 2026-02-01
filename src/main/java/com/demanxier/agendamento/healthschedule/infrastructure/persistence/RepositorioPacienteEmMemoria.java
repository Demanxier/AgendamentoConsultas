package com.demanxier.agendamento.healthschedule.infrastructure.persistence;

import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioPaciente;
import com.demanxier.agendamento.healthschedule.domain.endities.Consulta;
import com.demanxier.agendamento.healthschedule.domain.endities.Paciente;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RepositorioPacienteEmMemoria implements RepositorioPaciente {

    private final Map<String, Paciente> db = new HashMap<>();


    @Override
    public void cadastrar(Paciente paciente) {
        db.put(paciente.getId(), paciente);
    }

    @Override
    public Paciente buscarPorId(String id) {
        return db.get(id);
    }
}
