package com.banking.banking_api.entity;


import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;


import java.math.BigDecimal;

@Entity
@Data
@Table(name = "accounts")
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String accountNumber;

    private BigDecimal balance = BigDecimal.ZERO;
}
