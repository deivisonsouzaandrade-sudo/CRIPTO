package com.cry.crypto.controller;

import com.cry.crypto.service.CryptoCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class CryptoViewController {

    private final CryptoCache cryptoCache;

    @Autowired
    public CryptoViewController(CryptoCache cryptoCache) {
        this.cryptoCache = cryptoCache;
    }

    @GetMapping("/moedas")
    public List<Map<String, Object>> listarCriptomoedasJson() {
        return cryptoCache.getMoedas();
    }
}
