package br.edu.poo.m0020;

import java.time.LocalDateTime;
import br.edu.poo.m0020.dao.AgendamentoDAO;
import br.edu.poo.m0020.model.Agendamento;

public class TesteAgendamento {

    public static void main(String[] args) {

        Agendamento agendamento = new Agendamento(
                1,
                2,
                LocalDateTime.now().plusDays(1),
                "PENDENTE"
        );

        AgendamentoDAO dao = new AgendamentoDAO();

        try {
            dao.cadastrar(agendamento);
            dao.listar();

        } catch (Exception erro) {
            System.out.println("Erro ao testar agendamento:");
            System.out.println(erro.getMessage());
        }
    }
}