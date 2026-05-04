package com.example.stock.model;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class Wallet {

    private String id;
    private Map<String, Long> stocks = new ConcurrentHashMap<>();

    public Wallet(String id) {
        this.id = id;
    }

    public String getId() { return id; }

    public Map<String, Long> getStocks() { return stocks; }
}