package br.edu.poo.m0020;

import br.edu.poo.m0020.dao.ClienteDAO;
import br.edu.poo.m0020.model.Cliente;

public class TesteCliente {

    public static void main(String[] args) {

        Cliente cliente = new Cliente(
            "Ana",
            "87999999999",
            "56500000",
            "Rua das Flores",
            "Centro",
            "Arcoverde"
        );

        ClienteDAO dao = new ClienteDAO();

        try {
    dao.listar();

    dao.atualizar(1, "87988887777");

    dao.excluir(3);

    dao.listar();

} catch (Exception erro) {
    System.out.println("Erro ao executar operação:");
    System.out.println(erro.getMessage());
}
      
    }
}