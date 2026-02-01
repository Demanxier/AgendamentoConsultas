package com.demanxier.agendamento.healthschedule.infrastructure.notifications;

import com.demanxier.agendamento.healthschedule.application.gateways.Notificador;

public class NotificadorEmail implements Notificador {
    @Override
    public void enviar(String mensagem, String destinatario) {
        //Aqui iria o código da biblioteca JavaMail, AWS SES, etc.
        System.out.println("---------------------------------------");
        System.out.println(" EMAIL ENVIADO para: " + destinatario);
        System.out.println("Conteudo: " + mensagem);
        System.out.println("---------------------------------------");
    }
}
