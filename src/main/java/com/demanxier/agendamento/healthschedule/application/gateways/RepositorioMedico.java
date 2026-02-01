package com.demanxier.agendamento.healthschedule.application.gateways;

import com.demanxier.agendamento.healthschedule.domain.endities.Medico;

public interface RepositorioMedico {
    void cadastrar(Medico medico);
    Medico buscarPorId(String id);
}
