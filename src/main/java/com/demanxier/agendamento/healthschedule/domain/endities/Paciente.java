package com.demanxier.agendamento.healthschedule.domain.endities;

import java.util.UUID;

public class Paciente {

    private String id;
    private String nome;
    private String cpf;

    public Paciente(String id, String nome, String cpf) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
