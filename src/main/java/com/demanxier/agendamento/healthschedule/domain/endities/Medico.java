package com.demanxier.agendamento.healthschedule.domain.endities;

import java.util.UUID;

public class Medico {

    private String id;
    private String nome;
    private String crm;

    public Medico(String id, String nome, String crm) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.crm = crm;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
