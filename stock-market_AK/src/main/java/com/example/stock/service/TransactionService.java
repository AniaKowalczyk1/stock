package com.example.stock.service;

import org.springframework.stereotype.Service;
import com.example.stock.exception.*;

@Service
public class TransactionService {

    private final BankService bank;
    private final WalletService wallet;
    private final AuditService audit;

    public TransactionService(BankService b, WalletService w, AuditService a) {
        this.bank = b;
        this.wallet = w;
        this.audit = a;
    }

    public void trade(String walletId, String stock, String type) {

        if (!bank.exists(stock)) {
            throw new NotFoundException("Stock not found");
        }

        if ("buy".equals(type)) {
            bank.decrease(stock);
            wallet.buy(walletId, stock);

        } else if ("sell".equals(type)) {
            wallet.sell(walletId, stock);
            bank.increase(stock);

        } else {
            throw new BadRequestException("Invalid type");
        }

        audit.log(type, walletId, stock);
    }
}