package com.cry.crypto.service;

import com.cry.crypto.entity.Exchange;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExchangeService {

    private static final String URL = "https://api.coingecko.com/api/v3/coins/markets";

    public List<Exchange> listarExchanges() {
        List<Exchange> exchanges = new ArrayList<>();

        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(URL)
                .queryParam("vs_currency", "usd")
                .queryParam("order", "market_cap_desc")
                .queryParam("per_page", 10)
                .queryParam("page", 1)
                .queryParam("sparkline", false);

        RestTemplate restTemplate = new RestTemplate();
        String response = restTemplate.getForObject(builder.toUriString(), String.class);

        if (response != null) {
            org.json.JSONArray array = new org.json.JSONArray(response);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                Exchange ex = new Exchange(
                        obj.getString("name"),
                        obj.getString("symbol"),
                        obj.getDouble("current_price")
                );
                exchanges.add(ex);
            }
        }

        return exchanges;
    }
}
