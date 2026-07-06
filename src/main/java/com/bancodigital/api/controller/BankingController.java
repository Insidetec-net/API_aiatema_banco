package com.bancodigital.api.controller;

import com.bancodigital.api.dto.AccountResponse;
import com.bancodigital.api.model.Account;
import com.bancodigital.api.service.BankingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class BankingController {

    private final BankingService bankingService;

    public BankingController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody Map<String, String> payload) {
        return ResponseEntity.ok(bankingService.createAccount(payload.get("ownerName")));
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getAllAccounts() {
        List<AccountResponse> response = bankingService.getAllAccounts().stream()
                .map(AccountResponse::new)
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable String accountNumber) {
        return bankingService.getAccount(accountNumber)
                .map(account -> ResponseEntity.ok(new AccountResponse(account)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{accountNumber}/statement")
    public ResponseEntity<AccountResponse> getStatement(@PathVariable String accountNumber) {
        return bankingService.getAccount(accountNumber)
                .map(account -> ResponseEntity.ok(new AccountResponse(account)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<Account> deposit(@PathVariable String accountNumber, @RequestBody Map<String, BigDecimal> payload) {
        return ResponseEntity.ok(bankingService.deposit(accountNumber, payload.get("amount")));
    }

    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<Account> withdraw(@PathVariable String accountNumber, @RequestBody Map<String, BigDecimal> payload) {
        return ResponseEntity.ok(bankingService.withdraw(accountNumber, payload.get("amount")));
    }

    @PostMapping("/{accountNumber}/transfer")
    public ResponseEntity<Account> transfer(@PathVariable String accountNumber, @RequestBody Map<String, String> payload) {
        return ResponseEntity.ok(bankingService.transfer(accountNumber, payload.get("toAccountNumber"), new BigDecimal(payload.get("amount"))));
    }
}
