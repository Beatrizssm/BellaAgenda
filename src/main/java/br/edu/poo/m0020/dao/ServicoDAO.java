
package br.edu.poo.m0020.dao;

import br.edu.poo.m0020.Conexao;
import br.edu.poo.m0020.model.Servico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class ServicoDAO {

    public void cadastrar(Servico servico) throws SQLException {

        String sql = "INSERT INTO servicos (nome, descricao, preco, duracao_minutos) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, servico.getNome());
            comando.setString(2, servico.getDescricao());
            comando.setDouble(3, servico.getPreco());
            comando.setInt(4, servico.getDuracaoMinutos());

            comando.executeUpdate();

            System.out.println("Serviço cadastrado com sucesso!");
        }
    }

    public void listar() throws SQLException {

        String sql = "SELECT * FROM servicos";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                System.out.println("--------------------");
                System.out.println("ID: " + resultado.getInt("id"));
                System.out.println("Nome: " + resultado.getString("nome"));
                System.out.println("Descrição: " + resultado.getString("descricao"));
                System.out.println("Preço: R$ " + resultado.getDouble("preco"));
                System.out.println("Duração: " + resultado.getInt("duracao_minutos") + " minutos");
            }
        }
    }

    public void atualizar(int id, double preco) throws SQLException {

        String sql = "UPDATE servicos SET preco = ? WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setDouble(1, preco);
            comando.setInt(2, id);

            int linhas = comando.executeUpdate();

            if (linhas > 0) {
                System.out.println("Serviço atualizado com sucesso!");
            } else {
                System.out.println("Serviço não encontrado.");
            }
        }
    }

    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM servicos WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, id);

            int linhas = comando.executeUpdate();

            if (linhas > 0) {
                System.out.println("Serviço excluído com sucesso!");
            } else {
                System.out.println("Serviço não encontrado.");
            }
        }
    }
}
