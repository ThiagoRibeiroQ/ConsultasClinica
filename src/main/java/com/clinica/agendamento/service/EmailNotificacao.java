package com.clinica.agendamento.service;

public class EmailNotificacao implements NotificacaoService {
    @Override
    public void enviarNotificacao(String destinatario, String mensagem) {
        System.out.println("Email enviado para: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
    }
}