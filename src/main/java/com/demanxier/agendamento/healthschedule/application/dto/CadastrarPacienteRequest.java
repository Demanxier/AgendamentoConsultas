package com.demanxier.agendamento.healthschedule.application.dto;

public class CadastrarPacienteRequest {
    private String id;
    private String nome;
    private String cpf;

    public CadastrarPacienteRequest(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }
}
