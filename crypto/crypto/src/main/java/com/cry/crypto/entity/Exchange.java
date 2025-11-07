package com.cry.crypto.entity;

public class Exchange {

    private String nome;
    private String simbolo;
    private double precoUsd;

    public Exchange() {}

    public Exchange(String nome, String simbolo, double precoUsd) {
        this.nome = nome;
        this.simbolo = simbolo;
        this.precoUsd = precoUsd;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }

    public double getPrecoUsd() {
        return precoUsd;
    }

    public void setPrecoUsd(double precoUsd) {
        this.precoUsd = precoUsd;
    }

    @Override
    public String toString() {
        return nome + " (" + simbolo + ") - $" + precoUsd;
    }
}
