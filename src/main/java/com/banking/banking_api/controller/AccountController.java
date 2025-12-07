package com.banking.banking_api.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @GetMapping("/hello")
    public String hello() {
        return "\uD83D\uDE80 Banking API + PostgreSQL LIVE!";
    }
}


