package com.demanxier.agendamento.healthschedule.application.dto;

public class AgendarConsultaResponse {

    private boolean sucesso;
    private String mensagem;

    public AgendarConsultaResponse(boolean sucesso, String mensagem) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
    }

    public boolean isSucesso() {
        return sucesso;
    }

    public String getMensagem() {
        return mensagem;
    }
}
