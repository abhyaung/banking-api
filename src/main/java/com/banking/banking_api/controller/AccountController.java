package com.banking.banking_api.controller;

import com.banking.banking_api.entity.Account;
import com.banking.banking_api.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired  // FIX 1: Inject repository
    private AccountRepository accountRepository;

    @GetMapping("/hello")
    public String hello() {
        return "🚀 Banking API LIVE!";
    }

    @PostMapping
    public Account create(@RequestBody Account account) {
        account.setBalance(BigDecimal.ZERO);
        Account savedAccount = accountRepository.save(account);  // FIX 2: SAVE to DB!
        return savedAccount;  // Returns with id:1
    }

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable Long id) {
        return accountRepository.findById(id).orElse(null);
    }
}
