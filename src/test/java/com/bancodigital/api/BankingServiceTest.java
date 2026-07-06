package com.bancodigital.api;

import com.bancodigital.api.model.Account;
import com.bancodigital.api.service.BankingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class BankingServiceTest {

    @Autowired
    private BankingService bankingService;

    @Test
    void shouldCreateAccountAndDeposit() {
        Account account = bankingService.createAccount("Ana");
        assertNotNull(account.getId());
        assertEquals("Ana", account.getOwnerName());

        Account updated = bankingService.deposit(account.getAccountNumber(), new BigDecimal("100.00"));
        assertEquals(new BigDecimal("100.00"), updated.getBalance());
    }

    @Test
    void shouldRejectWithdrawalWhenInsufficientFunds() {
        Account account = bankingService.createAccount("Carlos");
        assertThrows(RuntimeException.class, () -> bankingService.withdraw(account.getAccountNumber(), new BigDecimal("50.00")));
    }
}
