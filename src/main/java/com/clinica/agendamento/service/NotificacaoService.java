package com.clinica.agendamento.service;

public interface NotificacaoService {
    void enviarNotificacao(String destinatario, String mensagem);
}