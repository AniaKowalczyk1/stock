package com.example.stock.dto;

import java.util.List;
import com.example.stock.model.StockEntry;

public class BankResponse {
    private List<StockEntry> stocks;

    public BankResponse(List<StockEntry> stocks) {
        this.stocks = stocks;
    }

    public List<StockEntry> getStocks() { return stocks; }
}