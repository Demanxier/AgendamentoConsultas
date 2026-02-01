package com.demanxier.agendamento.healthschedule.domain.endities;

import java.time.LocalDateTime;

public class Consulta {
    private String id;
    private String idMedico;
    private String idPaciente;
    private LocalDateTime dataHorario;
    private boolean cancelada;

    // Construtor garante que uma consulta só nasce se tiver dados válidos.
    public Consulta(String idMedico, String idPaciente, LocalDateTime dataHorario) {
        if(dataHorario.isBefore(LocalDateTime.now())){
            throw new IllegalArgumentException("Não é possível agendar cunsultas no passado.");
        }
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.dataHorario = dataHorario;
        this.cancelada = false;
        // Gera um ID simples (Poderia ser um UUID)
        this.id = String.valueOf(System.currentTimeMillis());
    }

    // Getters básicos (Sem Setters para proteger a integridade)
    public String getIdMedico() {
        return idMedico;
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public LocalDateTime getDataHorario() {
        return dataHorario;
    }

    // Regra de negócio na entidade
    public void cancelar(){
        this.cancelada = true;
    }
}
