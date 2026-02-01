package com.demanxier.agendamento.healthschedule.application.gateways;

public interface Notificador {
    void enviar(String mensagem, String destinatario);
}
