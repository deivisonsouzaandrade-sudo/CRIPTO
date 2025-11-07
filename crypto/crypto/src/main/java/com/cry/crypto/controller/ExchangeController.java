package com.cry.crypto.controller;

import com.cry.crypto.entity.Exchange;
import com.cry.crypto.service.ExchangeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ExchangeController {

    private final ExchangeService exchangeService;

    public ExchangeController(ExchangeService exchangeService) {
        this.exchangeService = exchangeService;
    }

    @GetMapping("/exchanges")
    public List<Exchange> listarExchanges() {
        return exchangeService.listarExchanges();
    }
}
