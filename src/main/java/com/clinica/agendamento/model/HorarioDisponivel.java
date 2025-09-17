package com.clinica.agendamento.model;

import java.time.LocalDateTime;

public class HorarioDisponivel {
    private LocalDateTime dataHora;
    private boolean disponivel;
    
    public HorarioDisponivel(LocalDateTime dataHora) {
        this.dataHora = dataHora;
        this.disponivel = true;
    }
    
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
}