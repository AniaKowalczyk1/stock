package com.example.stock.dto;

import java.util.List;
import com.example.stock.model.StockEntry;

public class BankRequest {
    private List<StockEntry> stocks;

    public List<StockEntry> getStocks() { return stocks; }
    public void setStocks(List<StockEntry> stocks) { this.stocks = stocks; }
}