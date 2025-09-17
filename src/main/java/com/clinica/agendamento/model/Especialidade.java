package com.clinica.agendamento.model;

public class Especialidade {
    private String nome;
    private String descricao;
    private double valorConsulta;
    
    public Especialidade(String nome, String descricao, double valorConsulta) {
        this.nome = nome;
        this.descricao = descricao;
        this.valorConsulta = valorConsulta;
    }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public double getValorConsulta() { return valorConsulta; }
    public void setValorConsulta(double valorConsulta) { this.valorConsulta = valorConsulta; }
}