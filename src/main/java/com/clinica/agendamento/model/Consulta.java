package com.clinica.agendamento.model;

import java.time.LocalDateTime;

public class Consulta {
    private static int proximoId = 1;
    private int id;
    private Paciente paciente;
    private Medico medico;
    private LocalDateTime dataHora;
    private StatusConsulta status;
    private String observacoes;
    private double valor;
    
    public Consulta(Paciente paciente, Medico medico, LocalDateTime dataHora) {
        this.id = proximoId++;
        this.paciente = paciente;
        this.medico = medico;
        this.dataHora = dataHora;
        this.status = StatusConsulta.AGENDADA;
        this.valor = medico.getEspecialidade().getValorConsulta();
    }
    
    // Getters
    public int getId() { return id; }
    public Paciente getPaciente() { return paciente; }
    public Medico getMedico() { return medico; }
    public LocalDateTime getDataHora() { return dataHora; }
    public StatusConsulta getStatus() { return status; }
    public String getObservacoes() { return observacoes; }
    public double getValor() { return valor; }
    
    // Setters
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    public void setStatus(StatusConsulta status) { this.status = status; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}