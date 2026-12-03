package br.edu.poo.m0020;

import com.google.gson.JsonObject;
import br.edu.poo.m0020.api.ViaCep;

public class TesteViaCep {

    public static void main(String[] args) {

        try {
            JsonObject endereco = ViaCep.buscarEndereco("01001000");

            System.out.println("CEP: " + endereco.get("cep").getAsString());
            System.out.println("Rua: " + endereco.get("logradouro").getAsString());
            System.out.println("Bairro: " + endereco.get("bairro").getAsString());
            System.out.println("Cidade: " + endereco.get("localidade").getAsString());

        } catch (Exception erro) {
            System.out.println("Erro ao consultar CEP:");
            System.out.println(erro.getMessage());
        }
    }
}