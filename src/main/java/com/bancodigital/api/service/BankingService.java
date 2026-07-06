package com.bancodigital.api.service;

import com.bancodigital.api.exception.BusinessException;
import com.bancodigital.api.model.Account;
import com.bancodigital.api.model.Transaction;
import com.bancodigital.api.repository.AccountRepository;
import com.bancodigital.api.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class BankingService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public BankingService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public Account createAccount(String ownerName) {
        if (ownerName == null || ownerName.isBlank()) {
            throw new BusinessException("Nome do titular é obrigatório");
        }
        String accountNumber = generateAccountNumber();
        Account account = new Account(accountNumber, ownerName);
        return accountRepository.save(account);
    }

    @Transactional
    public Account deposit(String accountNumber, BigDecimal amount) {
        Account account = findAccount(accountNumber);
        account.deposit(amount);
        Transaction tx = new Transaction("DEPOSIT", amount, "Depósito em conta");
        account.addTransaction(tx);
        transactionRepository.save(tx);
        return accountRepository.save(account);
    }

    @Transactional
    public Account withdraw(String accountNumber, BigDecimal amount) {
        Account account = findAccount(accountNumber);
        account.withdraw(amount);
        Transaction tx = new Transaction("WITHDRAW", amount, "Saque em conta");
        account.addTransaction(tx);
        transactionRepository.save(tx);
        return accountRepository.save(account);
    }

    @Transactional
    public Account transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new BusinessException("Não é possível transferir para a mesma conta");
        }
        Account source = findAccount(fromAccountNumber);
        Account target = findAccount(toAccountNumber);
        source.withdraw(amount);
        target.deposit(amount);

        Transaction sourceTx = new Transaction("TRANSFER_OUT", amount, "Transferência enviada para " + toAccountNumber);
        Transaction targetTx = new Transaction("TRANSFER_IN", amount, "Transferência recebida de " + fromAccountNumber);

        source.addTransaction(sourceTx);
        target.addTransaction(targetTx);

        transactionRepository.save(sourceTx);
        transactionRepository.save(targetTx);
        accountRepository.save(source);
        accountRepository.save(target);
        return source;
    }

    public Optional<Account> getAccount(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber);
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    private Account findAccount(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new BusinessException("Conta não encontrada"));
    }

    private String generateAccountNumber() {
        return String.valueOf((int) (Math.random() * 900000) + 100000);
    }
}
