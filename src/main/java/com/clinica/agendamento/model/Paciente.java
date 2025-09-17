package com.clinica.agendamento.model;

public class Paciente extends Pessoa {
    private String numeroCarteirinha;
    private String convenio;
    
    public Paciente(String nome, String cpf, String telefone, String email, 
                   String numeroCarteirinha, String convenio) {
        super(nome, cpf, telefone, email);
        this.numeroCarteirinha = numeroCarteirinha;
        this.convenio = convenio;
    }
    
    public String getNumeroCarteirinha() { return numeroCarteirinha; }
    public void setNumeroCarteirinha(String numeroCarteirinha) { 
        this.numeroCarteirinha = numeroCarteirinha; 
    }
    
    public String getConvenio() { return convenio; }
    public void setConvenio(String convenio) { this.convenio = convenio; }
    
    @Override
    public String getTipo() {
        return "Paciente";
    }
}