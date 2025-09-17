package com.clinica.agendamento.service;

import com.clinica.agendamento.model.*;
import com.clinica.agendamento.exception.AgendamentoException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class SistemaAgendamento {
    private List<Paciente> pacientes;
    private List<Medico> medicos;
    private List<Consulta> consultas;
    private NotificacaoService notificacaoService;
    
    public SistemaAgendamento() {
        this.pacientes = new ArrayList<>();
        this.medicos = new ArrayList<>();
        this.consultas = new ArrayList<>();
        this.notificacaoService = new EmailNotificacao();
    }
    
    public Consulta agendarConsulta(String cpfPaciente, String crmMedico, 
                                  LocalDateTime dataHora) throws AgendamentoException {
        
        Paciente paciente = buscarPacientePorCpf(cpfPaciente);
        if (paciente == null) {
            throw new AgendamentoException("Paciente não encontrado!");
        }
        
        Medico medico = buscarMedicoPorCrm(crmMedico);
        if (medico == null) {
            throw new AgendamentoException("Médico não encontrado!");
        }
        
        if (!verificarDisponibilidade(medico, dataHora)) {
            throw new AgendamentoException("Horário não disponível!");
        }
        
        Consulta consulta = new Consulta(paciente, medico, dataHora);
        consultas.add(consulta);
        
        atualizarDisponibilidadeMedico(medico, dataHora, false);
        
        String mensagem = String.format("Consulta agendada para %s com Dr. %s em %s",
                                       paciente.getNome(), 
                                       medico.getNome(),
                                       dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        
        notificacaoService.enviarNotificacao(paciente.getEmail(), mensagem);
        
        return consulta;
    }
    
    public boolean cancelarConsulta(int idConsulta) throws AgendamentoException {
        Consulta consulta = buscarConsultaPorId(idConsulta);
        
        if (consulta == null) {
            throw new AgendamentoException("Consulta não encontrada!");
        }
        
        if (consulta.getStatus() == StatusConsulta.REALIZADA) {
            throw new AgendamentoException("Não é possível cancelar uma consulta já realizada!");
        }
        
        consulta.setStatus(StatusConsulta.CANCELADA);
        
        atualizarDisponibilidadeMedico(consulta.getMedico(), consulta.getDataHora(), true);
        
        String mensagem = String.format("Sua consulta do dia %s foi cancelada.",
                                       consulta.getDataHora().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        
        notificacaoService.enviarNotificacao(consulta.getPaciente().getEmail(), mensagem);
        
        return true;
    }
    
    // Métodos privados auxiliares
    private Paciente buscarPacientePorCpf(String cpf) {
        for (Paciente p : pacientes) {
            if (p.getCpf().equals(cpf)) {
                return p;
            }
        }
        return null;
    }
    
    private Medico buscarMedicoPorCrm(String crm) {
        for (Medico m : medicos) {
            if (m.getCrm().equals(crm)) {
                return m;
            }
        }
        return null;
    }
    
    private Consulta buscarConsultaPorId(int id) {
        for (Consulta c : consultas) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
    
    private boolean verificarDisponibilidade(Medico medico, LocalDateTime dataHora) {
        for (HorarioDisponivel h : medico.getHorariosDisponiveis()) {
            if (h.getDataHora().equals(dataHora) && h.isDisponivel()) {
                return true;
            }
        }
        return false;
    }
    
    private void atualizarDisponibilidadeMedico(Medico medico, LocalDateTime dataHora, boolean disponivel) {
        for (HorarioDisponivel h : medico.getHorariosDisponiveis()) {
            if (h.getDataHora().equals(dataHora)) {
                h.setDisponivel(disponivel);
                break;
            }
        }
    }
    
    // Métodos públicos
    public void adicionarPaciente(Paciente paciente) {
        pacientes.add(paciente);
    }
    
    public void adicionarMedico(Medico medico) {
        medicos.add(medico);
    }
    
    public List<Consulta> getConsultas() { return consultas; }
    public List<Paciente> getPacientes() { return pacientes; }
    public List<Medico> getMedicos() { return medicos; }
    
    public void setNotificacaoService(NotificacaoService notificacaoService) {
        this.notificacaoService = notificacaoService;
    }
}