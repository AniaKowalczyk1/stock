package com.example.stock.model;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class Bank {
    private Map<String, Long> stocks = new ConcurrentHashMap<>();

    public Map<String, Long> getStocks() {
        return stocks;
    }
}