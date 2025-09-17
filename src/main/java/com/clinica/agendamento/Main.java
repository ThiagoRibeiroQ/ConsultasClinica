package com.clinica.agendamento;

import com.clinica.agendamento.model.*;
import com.clinica.agendamento.service.*;
import com.clinica.agendamento.exception.AgendamentoException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        SistemaAgendamento sistema = new SistemaAgendamento();
        
        Especialidade cardiologia = new Especialidade("Cardiologia", 
                                                     "Especialidade médica que se dedica ao diagnóstico e tratamento das doenças que acometem o coração", 
                                                     200.0);
        
        Medico medico = new Medico("Dr. João Silva", "123.456.789-00", "(11) 99999-9999", 
                                  "joao.silva@clinica.com", "CRM12345", cardiologia);
        
        medico.adicionarHorarioDisponivel(new HorarioDisponivel(LocalDateTime.of(2025, 9, 20, 10, 0)));
        medico.adicionarHorarioDisponivel(new HorarioDisponivel(LocalDateTime.of(2025, 9, 20, 14, 0)));
        medico.adicionarHorarioDisponivel(new HorarioDisponivel(LocalDateTime.of(2025, 9, 21, 9, 0)));
        
        Paciente paciente = new Paciente("Maria Santos", "987.654.321-00", "(11) 88888-8888",
                                        "maria.santos@email.com", "123456789", "Unimed");
        
        sistema.adicionarMedico(medico);
        sistema.adicionarPaciente(paciente);
        
        try {
            System.out.println("=== AGENDAMENTO DE CONSULTA ===");
            Consulta consulta = sistema.agendarConsulta("987.654.321-00", "CRM12345", 
                                                       LocalDateTime.of(2025, 9, 20, 10, 0));
            
            System.out.println("Consulta agendada com sucesso!");
            System.out.println("ID da Consulta: " + consulta.getId());
            System.out.println("Paciente: " + consulta.getPaciente().getNome());
            System.out.println("Médico: " + consulta.getMedico().getNome());
            System.out.println("Data/Hora: " + consulta.getDataHora().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
            System.out.println("Status: " + consulta.getStatus());
            System.out.println("Valor: R$ " + consulta.getValor());
            
        } catch (AgendamentoException e) {
            System.err.println("Erro no agendamento: " + e.getMessage());
        }
    }
}