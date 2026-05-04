package com.example.stock.controller;

import org.springframework.web.bind.annotation.*;
import com.example.stock.service.AuditService;
import com.example.stock.dto.LogResponse;

@RestController
@RequestMapping("/log")
public class LogController {

    private final AuditService audit;

    public LogController(AuditService a) {
        this.audit = a;
    }

    @GetMapping
    public LogResponse get() {
        return new LogResponse(audit.getLog());
    }
}