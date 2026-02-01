package com.demanxier.agendamento.healthschedule.infrastructure.persistence;

import com.demanxier.agendamento.healthschedule.application.gateways.RepositorioMedico;
import com.demanxier.agendamento.healthschedule.domain.endities.Medico;

import java.util.HashMap;
import java.util.Map;

public class RepositorioMedicoEmMemoria implements RepositorioMedico {

    private final Map<String, Medico> db = new HashMap<>();

    @Override
    public void cadastrar(Medico medico) {
        db.put(medico.getId(), medico);
    }

    @Override
    public Medico buscarPorId(String id) {
        return db.get(id);
    }
}
