package com.example.stock.model;

public class StockOperation {
    private String type;
    private String walletId;
    private String stockName;

    public StockOperation(String type, String walletId, String stockName) {
        this.type = type;
        this.walletId = walletId;
        this.stockName = stockName;
    }

    public String getType() { return type; }
    public String getWalletId() { return walletId; }
    public String getStockName() { return stockName; }
}