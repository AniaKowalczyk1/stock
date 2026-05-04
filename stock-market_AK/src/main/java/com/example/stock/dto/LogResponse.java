package com.example.stock.dto;

import java.util.List;
import com.example.stock.model.StockOperation;

public class LogResponse {
    private List<StockOperation> log;

    public LogResponse(List<StockOperation> log) {
        this.log = log;
    }

    public List<StockOperation> getLog() { return log; }
}