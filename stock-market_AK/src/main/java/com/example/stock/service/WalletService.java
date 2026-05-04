package com.example.stock.service;

import com.example.stock.model.Wallet;
import com.example.stock.exception.*;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class WalletService {

    private final Map<String, Wallet> wallets = new ConcurrentHashMap<>();

    public Wallet getOrCreate(String id) {
        return wallets.computeIfAbsent(id, Wallet::new);
    }

    public Wallet get(String id) {
        Wallet w = wallets.get(id);
        if (w == null) throw new NotFoundException("Wallet not found");
        return w;
    }

    public long getStock(String walletId, String stock) {
        return get(walletId).getStocks().getOrDefault(stock, 0L);
    }

    public void buy(String walletId, String stock) {
        Wallet w = getOrCreate(walletId);
        w.getStocks().put(stock,
                w.getStocks().getOrDefault(stock, 0L) + 1);
    }

    public void sell(String walletId, String stock) {
        Wallet w = get(walletId);
        long qty = w.getStocks().getOrDefault(stock, 0L);

        if (qty <= 0) {
            throw new BadRequestException("No stock in wallet");
        }

        w.getStocks().put(stock, qty - 1);
    }
}