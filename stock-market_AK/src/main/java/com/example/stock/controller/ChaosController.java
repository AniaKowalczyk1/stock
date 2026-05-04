package com.example.stock.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class ChaosController {

    @PostMapping("/chaos")
    public void chaos() {
        System.exit(1);
    }
}