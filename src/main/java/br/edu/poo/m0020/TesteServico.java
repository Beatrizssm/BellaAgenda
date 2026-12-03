package br.edu.poo.m0020;

import br.edu.poo.m0020.dao.ServicoDAO;
import br.edu.poo.m0020.model.Servico;

public class TesteServico {

    public static void main(String[] args) {

        ServicoDAO dao = new ServicoDAO();

        Servico servico = new Servico(
            "Manicure",
            "Fazer as unhas",
            30.00,
            40
        );

        try {
            dao.cadastrar(servico);

            dao.listar();

            dao.atualizar(1, 35.00);

            dao.listar();

            dao.excluir(1);

            dao.listar();

        } catch (Exception erro) {
            System.out.println("Erro ao executar operação:");
            System.out.println(erro.getMessage());
        }
    }
}