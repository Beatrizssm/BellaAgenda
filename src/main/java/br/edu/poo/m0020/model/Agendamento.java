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