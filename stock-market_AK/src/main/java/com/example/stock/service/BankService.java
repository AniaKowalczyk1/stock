package com.example.stock.service;

import com.example.stock.model.*;
import com.example.stock.exception.*;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BankService {

    private final Bank bank = new Bank();

    public synchronized void setStocks(List<StockEntry> stocks) {
        bank.getStocks().clear();

        for (StockEntry s : stocks) {
            if (s.getQuantity() < 0)
                throw new BadRequestException("Negative quantity");

            bank.getStocks().put(s.getName(), s.getQuantity());
        }
    }

    public synchronized Map<String, Long> getStocks() {
        return bank.getStocks();
    }

    public synchronized boolean exists(String stock) {
        return bank.getStocks().containsKey(stock);
    }

    public synchronized void decrease(String stock) {
        long qty = bank.getStocks().getOrDefault(stock, 0L);

        if (qty <= 0)
            throw new BadRequestException("No stock in bank");

        bank.getStocks().put(stock, qty - 1);
    }

    public synchronized void increase(String stock) {
        bank.getStocks().put(stock,
                bank.getStocks().getOrDefault(stock, 0L) + 1);
    }

    public synchronized Map<String, Long> snapshot() {
        return new HashMap<>(bank.getStocks());
    }

}