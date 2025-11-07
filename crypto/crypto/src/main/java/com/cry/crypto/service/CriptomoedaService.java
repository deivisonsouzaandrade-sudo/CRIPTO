package com.cry.crypto.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CriptomoedaService {

    public List<Moeda> listarCriptomoedas() {
        List<Moeda> lista = new ArrayList<>();
        lista.add(new Moeda("Bitcoin", "btc", 109160.0));
        lista.add(new Moeda("Ethereum", "eth", 3913.94));
        lista.add(new Moeda("Tether", "usdt", 1.001));
        lista.add(new Moeda("BNB", "bnb", 1067.79));
        lista.add(new Moeda("XRP", "xrp", 2.44));
        lista.add(new Moeda("Solana", "sol", 188.63));
        lista.add(new Moeda("USDC", "usdc", 0.9999));
        lista.add(new Moeda("Lido Staked Ether", "steth", 3906.19));
        lista.add(new Moeda("TRON", "trx", 0.322808));
        lista.add(new Moeda("Dogecoin", "doge", 0.195997));
        return lista;
    }

    // Classe interna para simplificar
    public static class Moeda {
        private String nome;
        private String simbolo;
        private double precoUsd;

        public Moeda(String nome, String simbolo, double precoUsd) {
            this.nome = nome;
            this.simbolo = simbolo;
            this.precoUsd = precoUsd;
        }

        public String getNome() { return nome; }
        public String getSimbolo() { return simbolo; }
        public double getPrecoUsd() { return precoUsd; }
    }
}
