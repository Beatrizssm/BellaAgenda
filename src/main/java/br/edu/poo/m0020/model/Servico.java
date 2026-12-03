package br.edu.poo.m0020.model;

public class Servico {

    private int id;
    private String nome;
    private String descricao;
    private double preco;
    private int duracaoMinutos;

    public Servico(String nome, String descricao, double preco, int duracaoMinutos) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.duracaoMinutos = duracaoMinutos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }
}