package com.clinica.agendamento.service;

public class SMSNotificacao implements NotificacaoService {
    @Override
    public void enviarNotificacao(String destinatario, String mensagem) {
        System.out.println("SMS enviado para: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
    }
}