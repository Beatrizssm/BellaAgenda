
package br.edu.poo.m0020.dao;

import br.edu.poo.m0020.Conexao;
import br.edu.poo.m0020.model.Cliente;
import br.edu.poo.m0020.api.ViaCep;

import com.google.gson.JsonObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class ClienteDAO {

    // CADASTRAR CLIENTE
    public void cadastrar(Cliente cliente) throws SQLException {

        try {
            // Consulta o endereço pelo CEP
            JsonObject endereco = ViaCep.buscarEndereco(cliente.getCep());

            // Preenche os dados do endereço
            cliente.setRua(endereco.get("logradouro").getAsString());
            cliente.setBairro(endereco.get("bairro").getAsString());
            cliente.setCidade(endereco.get("localidade").getAsString());

        } catch (Exception erro) {
            System.out.println("Não foi possível consultar o CEP: "
                    + erro.getMessage());
            return;
        }

        String sql = "INSERT INTO clientes "
                   + "(nome, telefone, cep, rua, bairro, cidade) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, cliente.getNome());
            comando.setString(2, cliente.getTelefone());
            comando.setString(3, cliente.getCep());
            comando.setString(4, cliente.getRua());
            comando.setString(5, cliente.getBairro());
            comando.setString(6, cliente.getCidade());

            comando.executeUpdate();

            System.out.println("Cliente cadastrado com sucesso!");
        }
    }

    // LISTAR CLIENTES
    public void listar() throws SQLException {

        String sql = "SELECT * FROM clientes";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                System.out.println("--------------------");
                System.out.println("ID: " + resultado.getInt("id"));
                System.out.println("Nome: " + resultado.getString("nome"));
                System.out.println("Telefone: " + resultado.getString("telefone"));
                System.out.println("Cidade: " + resultado.getString("cidade"));
            }
        }
    }

    // ATUALIZAR CLIENTE
    public void atualizar(int id, String telefone) throws SQLException {

        String sql = "UPDATE clientes SET telefone = ? WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, telefone);
            comando.setInt(2, id);

            int linhas = comando.executeUpdate();

            if (linhas > 0) {
                System.out.println("Cliente atualizado com sucesso!");
            } else {
                System.out.println("Cliente não encontrado.");
            }
        }
    }

    // EXCLUIR CLIENTE
    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM clientes WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, id);

            int linhas = comando.executeUpdate();

            if (linhas > 0) {
                System.out.println("Cliente excluído com sucesso!");
            } else {
                System.out.println("Cliente não encontrado.");
            }
        }
    }
}
