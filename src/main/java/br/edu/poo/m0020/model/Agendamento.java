
package br.edu.poo.m0020.model;

import java.time.LocalDateTime;

public class Agendamento {

    private int id;
    private int clienteId;
    private int servicoId;
    private LocalDateTime dataHora;
    private String status;

    public Agendamento(int clienteId, int servicoId,
                       LocalDateTime dataHora, String status) {

        if (clienteId <= 0) {
            throw new IllegalArgumentException("O ID do cliente deve ser válido.");
        }

        if (servicoId <= 0) {
            throw new IllegalArgumentException("O ID do serviço deve ser válido.");
        }

        if (dataHora == null || dataHora.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("A data do agendamento deve ser válida e não pode estar no passado.");
        }

        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("O status do agendamento é obrigatório.");
        }

        this.clienteId = clienteId;
        this.servicoId = servicoId;
        this.dataHora = dataHora;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public int getServicoId() {
        return servicoId;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getStatus() {
        return status;
    }
}
