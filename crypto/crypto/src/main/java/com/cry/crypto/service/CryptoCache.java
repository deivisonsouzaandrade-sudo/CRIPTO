package com.cry.crypto.service;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Component
public class CryptoCache {

    private List<Map<String, Object>> moedasCache;
    private Instant ultimaAtualizacao;
    private final long cacheDuracaoSegundos = 30; // cache de 30 segundos
    private final RestTemplate restTemplate = new RestTemplate();

    public List<Map<String, Object>> getMoedas() {
        boolean atualizar = moedasCache == null || ultimaAtualizacao == null ||
                Instant.now().getEpochSecond() - ultimaAtualizacao.getEpochSecond() > cacheDuracaoSegundos;

        if (atualizar) {
            moedasCache = restTemplate.getForObject(
                    "https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd&order=market_cap_desc",
                    List.class
            );
            ultimaAtualizacao = Instant.now();
            System.out.println("===============================================");
            System.out.println("Atualizando cache da API em: " + ultimaAtualizacao);
            System.out.println("Dados enviados para o frontend:");
            for (int i = 0; i < Math.min(10, moedasCache.size()); i++) { // mostra só os 10 primeiros para não poluir
                Map<String, Object> moeda = moedasCache.get(i);
                System.out.println(
                        String.format("%s (%s) - Preço: $%s - 24h: %s%% - Market Cap: %s",
                                moeda.get("name"),
                                moeda.get("symbol"),
                                moeda.get("current_price"),
                                moeda.get("price_change_percentage_24h"),
                                moeda.get("market_cap")
                        )
                );
            }
            System.out.println("===============================================");
        } else {
            System.out.println("Usando cache existente...");
        }

        return moedasCache;
    }
}
