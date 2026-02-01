package com.demanxier.agendamento.healthschedule.application.dto;

import java.time.LocalDateTime;


public class AgendarConsultaRequest {

    private String idMedico;
    private String idPaciente;
    private LocalDateTime dataHorario;

    public AgendarConsultaRequest(String idMedico, String idPaciente, LocalDateTime dataHorario) {
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.dataHorario = dataHorario;
    }

    public String getIdMedico() {
        return idMedico;
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public LocalDateTime getDataHorario() {
        return dataHorario;
    }
}
