
package br.edu.poo.m0020;

import br.edu.poo.m0020.dao.ClienteDAO;
import br.edu.poo.m0020.dao.ServicoDAO;
import br.edu.poo.m0020.dao.AgendamentoDAO;

import br.edu.poo.m0020.model.Cliente;
import br.edu.poo.m0020.model.Servico;
import br.edu.poo.m0020.model.Agendamento;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ClienteDAO clienteDAO = new ClienteDAO();
        ServicoDAO servicoDAO = new ServicoDAO();
        AgendamentoDAO agendamentoDAO = new AgendamentoDAO();

        int opcao = -1;

        do {
            System.out.println("\n================================");
            System.out.println("       BELLA AGENDA");
            System.out.println("================================");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Atualizar telefone do cliente");
            System.out.println("4 - Excluir cliente");
            System.out.println("5 - Cadastrar serviço");
            System.out.println("6 - Listar serviços");
            System.out.println("7 - Atualizar preço do serviço");
            System.out.println("8 - Excluir serviço");
            System.out.println("9 - Cadastrar agendamento");
            System.out.println("10 - Listar agendamentos");
            System.out.println("0 - Sair");
            System.out.println("================================");
            System.out.print("Escolha uma opção: ");

            if (!entrada.hasNextLine()) {
                break;
            }

            String escolha = entrada.nextLine();

            try {
                opcao = Integer.parseInt(escolha);

                switch (opcao) {

                    case 1:
                        System.out.print("Nome do cliente: ");
                        String nome = entrada.nextLine();

                        if (nome.trim().isEmpty()) {
                            System.out.println("Erro: O nome do cliente é obrigatório.");
                            break;
                        }

                        System.out.print("Telefone: ");
                        String telefone = entrada.nextLine();

                        if (telefone.trim().isEmpty()) {
                            System.out.println("Erro: O telefone do cliente é obrigatório.");
                            break;
                        }

                        System.out.print("CEP: ");
                        String cep = entrada.nextLine();

                        Cliente cliente = new Cliente(
                                nome, telefone, cep, "", "", ""
                        );

                        clienteDAO.cadastrar(cliente);
                        break;

                    case 2:
                        clienteDAO.listar();
                        break;

                    case 3:
                        System.out.print("ID do cliente: ");
                        int idClienteAtualizar = Integer.parseInt(entrada.nextLine());

                        System.out.print("Novo telefone: ");
                        String novoTelefone = entrada.nextLine();

                        if (novoTelefone.trim().isEmpty()) {
                            System.out.println("Erro: O telefone é obrigatório.");
                            break;
                        }

                        clienteDAO.atualizar(idClienteAtualizar, novoTelefone);
                        break;

                    case 4:
                        System.out.print("ID do cliente: ");
                        int idClienteExcluir = Integer.parseInt(entrada.nextLine());

                        clienteDAO.excluir(idClienteExcluir);
                        break;

                    case 5:
                        System.out.print("Nome do serviço: ");
                        String nomeServico = entrada.nextLine();

                        if (nomeServico.trim().isEmpty()) {
                            System.out.println("Erro: O nome do serviço é obrigatório.");
                            break;
                        }

                        System.out.print("Descrição: ");
                        String descricao = entrada.nextLine();

                        System.out.print("Preço: ");
                        double preco = Double.parseDouble(entrada.nextLine().replace(",", "."));

                        if (!Double.isFinite(preco) || preco <= 0) {
                            System.out.println("Erro: O preço deve ser maior que zero.");
                            break;
                        }

                        System.out.print("Duração em minutos: ");
                        int duracao = Integer.parseInt(entrada.nextLine());

                        if (duracao <= 0) {
                            System.out.println("Erro: A duração deve ser maior que zero.");
                            break;
                        }

                        Servico servico = new Servico(
                                nomeServico, descricao, preco, duracao
                        );

                        servicoDAO.cadastrar(servico);
                        break;

                    case 6:
                        servicoDAO.listar();
                        break;

                    case 7:
                        System.out.print("ID do serviço: ");
                        int idServicoAtualizar = Integer.parseInt(entrada.nextLine());

                        System.out.print("Novo preço: ");
                        double novoPreco = Double.parseDouble(entrada.nextLine().replace(",", "."));

                        if (!Double.isFinite(novoPreco) || novoPreco <= 0) {
                            System.out.println("Erro: O preço deve ser maior que zero.");
                            break;
                        }

                        servicoDAO.atualizar(idServicoAtualizar, novoPreco);
                        break;

                    case 8:
                        System.out.print("ID do serviço: ");
                        int idServicoExcluir = Integer.parseInt(entrada.nextLine());

                        servicoDAO.excluir(idServicoExcluir);
                        break;

                    case 9:
                        System.out.print("ID do cliente: ");
                        int clienteId = Integer.parseInt(entrada.nextLine());

                        System.out.print("ID do serviço: ");
                        int servicoId = Integer.parseInt(entrada.nextLine());

                        System.out.print("Quantos dias a partir de hoje? ");
                        int dias = Integer.parseInt(entrada.nextLine());

                        if (dias < 0) {
                            System.out.println("Erro: A quantidade de dias não pode ser negativa.");
                            break;
                        }

                        Agendamento agendamento = new Agendamento(
                                clienteId,
                                servicoId,
                                LocalDateTime.now().plusDays(dias),
                                "PENDENTE"
                        );

                        agendamentoDAO.cadastrar(agendamento);
                        break;

                    case 10:
                        agendamentoDAO.listar();
                        break;

                    case 0:
                        System.out.println("Encerrando o Bella Agenda...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException erro) {
                System.out.println("Erro: Digite um número válido.");
            } catch (Exception erro) {
                System.out.println("Ocorreu um erro: " + erro.getMessage());
            }

        } while (opcao != 0);

        entrada.close();
    }
}
