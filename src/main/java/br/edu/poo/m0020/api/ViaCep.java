package br.edu.poo.m0020.api;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ViaCep {

    public static JsonObject buscarEndereco(String cep) throws Exception {

        String endereco = "https://viacep.com.br/ws/" + cep + "/json/";

        URL url = new URL(endereco);

        HttpURLConnection conexao =
                (HttpURLConnection) url.openConnection();

        conexao.setRequestMethod("GET");

        BufferedReader leitor = new BufferedReader(
                new InputStreamReader(conexao.getInputStream())
        );

        StringBuilder resposta = new StringBuilder();
        String linha;

        while ((linha = leitor.readLine()) != null) {
            resposta.append(linha);
        }

        leitor.close();
        conexao.disconnect();

        JsonObject dados = JsonParser.parseString(
                resposta.toString()
        ).getAsJsonObject();

        if (dados.has("erro")) {
            throw new Exception("CEP não encontrado!");
        }

        return dados;
    }
}