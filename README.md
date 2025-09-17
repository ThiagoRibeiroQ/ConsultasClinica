O requisito funcional levantado e implementado foi:
"Permitir que pacientes agendem consultas"
Detalhamento da Implementação:
Requisito Funcional Principal:

O sistema deve permitir que pacientes agendem consultas médicas, selecionando médico, data e horário disponível.

Funcionalidades Implementadas:

Agendamento de Consulta (Método principal agendarConsulta())

Busca e validação do paciente pelo CPF
Busca e validação do médico pelo CRM
Verificação de disponibilidade de horário
Criação da consulta com status "AGENDADA"
Atualização da disponibilidade do médico
Envio de notificação de confirmação


Funcionalidades Complementares:

Cancelamento de consultas (cancelarConsulta())
Verificação de disponibilidade (verificarDisponibilidade())
Sistema de notificações (Email/SMS)
Gestão de status da consulta (Enum StatusConsulta)
Tratamento de exceções (AgendamentoException)



Regras de Negócio Implementadas:

✅ Paciente deve estar cadastrado no sistema
✅ Médico deve estar cadastrado no sistema
✅ Horário deve estar disponível na agenda do médico
✅ Consulta recebe ID único automaticamente
✅ Status inicial é "AGENDADA"
✅ Valor da consulta é definido pela especialidade do médico
✅ Notificação é enviada após agendamento bem-sucedido
✅ Horário fica indisponível após agendamento

Demonstração no Código:
java// Exemplo de uso do requisito implementado
Consulta consulta = sistema.agendarConsulta(
    "987.654.321-00",  // CPF do paciente
    "CRM12345",        // CRM do médico
    LocalDateTime.of(2025, 9, 20, 10, 0) // Data/hora desejada
);
Este requisito foi escolhido por ser o core business de um sistema de agendamento médico e por permitir demonstrar todos os conceitos de orientação a objetos de forma prática e funcional.
