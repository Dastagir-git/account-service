package com.example.account_service.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class AccountDto {

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;

    private Long customerId;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ac_no_Seq")
    @SequenceGenerator(name ="ac_no_Seq",initialValue = 1203999398, allocationSize = 123)
    private long accountNumber;
    private String type;                     // e.g. Savings, Current
    private BigDecimal balance;
    private String status;



    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }


    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
