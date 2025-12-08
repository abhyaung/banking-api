package com.banking.banking_api.controller;

import com.banking.banking_api.entity.Account;
import com.banking.banking_api.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountRepository accountRepository;

    @GetMapping("/hello")
    public String hello() {
        return "🚀 Banking API LIVE!";
    }

    @PostMapping
    public Account create(@RequestBody Account account) {
        account.setBalance(BigDecimal.ZERO);
        return accountRepository.save(account);
    }

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable Long id) {
        return accountRepository.findById(id).orElse(null);
    }

    //READ ALL
    @GetMapping
    public List<Account> getAllAccounts() {
        return (List<Account>) accountRepository.findAll();
    }

    //DEPOSIT
    @PostMapping("/{id}/deposit")
    public Account Deposit(@PathVariable Long id, @RequestParam BigDecimal amount) {
        Account account = accountRepository.findById(id).orElseThrow();
        account.setBalance(account.getBalance().add(amount));
        return accountRepository.save(account);
    }

    //WITHDRAW
    @PostMapping("/{id}/withdraw")
    public Account withdraw(@PathVariable Long id, @RequestParam BigDecimal amount){
        Account account = accountRepository.findById(id).orElseThrow();
        if (account.getBalance().compareTo(amount) < 0){
            throw new RuntimeException("Insufficient funds");
        }
        account.setBalance(account.getBalance().subtract(amount));
        return accountRepository.save(account);
    }

    //TRANSFER
    @PostMapping("/transfer")
    public Account transfer(
            @RequestParam Long fromId,
            @RequestParam Long toId,
            @RequestParam BigDecimal amount
    ) {
        Account from = accountRepository.findById(fromId).orElseThrow();
        Account to = accountRepository.findById(toId).orElseThrow();

        if (from.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));

        accountRepository.save(from);
        return accountRepository.save(to);
    }
}
