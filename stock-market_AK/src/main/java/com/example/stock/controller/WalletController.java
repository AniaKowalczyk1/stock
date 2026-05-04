package com.example.stock.controller;

import org.springframework.web.bind.annotation.*;
import com.example.stock.dto.*;
import com.example.stock.service.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/wallets")
public class WalletController {

    private final WalletService walletService;
    private final TransactionService tx;

    public WalletController(WalletService w, TransactionService t) {
        this.walletService = w;
        this.tx = t;
    }

    @PostMapping("/{walletId}/stocks/{stock}")
    public void trade(@PathVariable String walletId,
                      @PathVariable String stock,
                      @RequestBody BuySellRequest req) {

        tx.trade(walletId, stock, req.getType());
    }

    @GetMapping("/{walletId}")
    public WalletResponse getWallet(@PathVariable String walletId) {
        var w = walletService.getOrCreate(walletId);

        var list = w.getStocks().entrySet().stream()
                .map(e -> new com.example.stock.model.StockEntry(e.getKey(), e.getValue()))
                .collect(Collectors.toList());

        return new WalletResponse(w.getId(), list);
    }

    @GetMapping("/{walletId}/stocks/{stock}")
    public long getStock(@PathVariable String walletId, @PathVariable String stock) {
        return walletService.getStock(walletId, stock);
    }
}