package com.example.stock.controller;

import org.springframework.web.bind.annotation.*;
import com.example.stock.service.*;
import com.example.stock.dto.*;
import com.example.stock.model.StockEntry;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/stocks")
public class BankController {

    private final BankService bank;

    public BankController(BankService b) {
        this.bank = b;
    }

    @GetMapping
    public BankResponse get() {
        var list = bank.snapshot().entrySet().stream()
                .map(e -> new StockEntry(e.getKey(), e.getValue()))
                .collect(Collectors.toList());

        return new BankResponse(list);
    }

    @PostMapping
    public void set(@RequestBody BankRequest req) {
        bank.setStocks(req.getStocks());
    }
}