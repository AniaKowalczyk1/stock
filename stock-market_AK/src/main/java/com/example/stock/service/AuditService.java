package com.example.stock.service;

import com.example.stock.model.StockOperation;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AuditService {

    private final List<StockOperation> log =
            Collections.synchronizedList(new ArrayList<>());

    public void log(String type, String walletId, String stockName) {
        log.add(new StockOperation(type, walletId, stockName));
    }

    public List<StockOperation> getLog() {
        return new ArrayList<>(log);
    }
}