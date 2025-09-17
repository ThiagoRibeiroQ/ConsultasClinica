package com.clinica.agendamento.model;

import java.util.ArrayList;
import java.util.List;

public class Medico extends Pessoa {
    private String crm;
    private Especialidade especialidade;
    private List<HorarioDisponivel> horariosDisponiveis;
    
    public Medico(String nome, String cpf, String telefone, String email, 
                  String crm, Especialidade especialidade) {
        super(nome, cpf, telefone, email);
        this.crm = crm;
        this.especialidade = especialidade;
        this.horariosDisponiveis = new ArrayList<>();
    }
    
    public String getCrm() { return crm; }
    public void setCrm(String crm) { this.crm = crm; }
    
    public Especialidade getEspecialidade() { return especialidade; }
    public void setEspecialidade(Especialidade especialidade) { 
        this.especialidade = especialidade; 
    }
    
    public List<HorarioDisponivel> getHorariosDisponiveis() { 
        return horariosDisponiveis; 
    }
    
    public void adicionarHorarioDisponivel(HorarioDisponivel horario) {
        this.horariosDisponiveis.add(horario);
    }
    
    @Override
    public String getTipo() {
        return "Médico";
    }
}