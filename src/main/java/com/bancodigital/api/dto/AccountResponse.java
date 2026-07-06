package com.bancodigital.api.dto;

import com.bancodigital.api.model.Account;
import com.bancodigital.api.model.Transaction;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class AccountResponse {
    private Long id;
    private String accountNumber;
    private String ownerName;
    private BigDecimal balance;
    private LocalDateTime createdAt;
    private List<TransactionResponse> transactions;

    public AccountResponse(Account account) {
        this.id = account.getId();
        this.accountNumber = account.getAccountNumber();
        this.ownerName = account.getOwnerName();
        this.balance = account.getBalance();
        this.createdAt = account.getCreatedAt();
        this.transactions = account.getTransactions().stream()
                .map(TransactionResponse::new)
                .collect(Collectors.toList());
    }

    public Long getId() { return id; }
    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public BigDecimal getBalance() { return balance; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<TransactionResponse> getTransactions() { return transactions; }

    public static class TransactionResponse {
        private Long id;
        private String type;
        private BigDecimal amount;
        private String description;
        private LocalDateTime createdAt;

        public TransactionResponse(Transaction transaction) {
            this.id = transaction.getId();
            this.type = transaction.getType();
            this.amount = transaction.getAmount();
            this.description = transaction.getDescription();
            this.createdAt = transaction.getCreatedAt();
        }

        public Long getId() { return id; }
        public String getType() { return type; }
        public BigDecimal getAmount() { return amount; }
        public String getDescription() { return description; }
        public LocalDateTime getCreatedAt() { return createdAt; }
    }
}
