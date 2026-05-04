package com.example.stock.dto;

import java.util.List;
import com.example.stock.model.StockEntry;

public class WalletResponse {
    private String id;
    private List<StockEntry> stocks;

    public WalletResponse(String id, List<StockEntry> stocks) {
        this.id = id;
        this.stocks = stocks;
    }

    public String getId() { return id; }
    public List<StockEntry> getStocks() { return stocks; }
}