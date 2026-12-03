package br.edu.poo.m0020.dao;

import br.edu.poo.m0020.Conexao;
import br.edu.poo.m0020.model.Agendamento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class AgendamentoDAO {

    public void cadastrar(Agendamento agendamento) throws SQLException {

        String sql = "INSERT INTO agendamentos " +
                "(cliente_id, servico_id, data_hora, status) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, agendamento.getClienteId());
            comando.setInt(2, agendamento.getServicoId());
            comando.setTimestamp(3, Timestamp.valueOf(agendamento.getDataHora()));
            comando.setString(4, agendamento.getStatus());

            comando.executeUpdate();

            System.out.println("Agendamento cadastrado com sucesso!");
        }
    }

    public void listar() throws SQLException {

        String sql = "SELECT a.id, c.nome AS cliente, s.nome AS servico, " +
                "a.data_hora, a.status " +
                "FROM agendamentos a " +
                "JOIN clientes c ON a.cliente_id = c.id " +
                "JOIN servicos s ON a.servico_id = s.id";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                System.out.println("-------------------------");
                System.out.println("ID: " + resultado.getInt("id"));
                System.out.println("Cliente: " + resultado.getString("cliente"));
                System.out.println("Serviço: " + resultado.getString("servico"));
                System.out.println("Data: " + resultado.getTimestamp("data_hora"));
                System.out.println("Status: " + resultado.getString("status"));
            }
        }
    }
}