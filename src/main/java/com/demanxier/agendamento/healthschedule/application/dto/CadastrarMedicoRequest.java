package com.demanxier.agendamento.healthschedule.application.dto;

public class CadastrarMedicoRequest {
    private String id;
    private String nome;
    private String crm;

    public CadastrarMedicoRequest(String nome, String crm) {
        this.nome = nome;
        this.crm = crm;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCrm() {
        return crm;
    }
}
