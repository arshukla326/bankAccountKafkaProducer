package com.example.demo.controllers;

import com.example.demo.entities.BankAccount;
import com.example.demo.services.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class BankAccountController {

    @Autowired
    BankAccountService service;

    @GetMapping("/getAccountInfo")
    public List<BankAccount> getAllBankAccount(){
        return service.getAllAccounts();
    }

    @GetMapping("/getAccountInfo/{accountNumber}")
    public BankAccount getBankAccountByNumber(@PathVariable int accountNumber){
        return service.getAccountByAccountNumber(accountNumber);
    }

    @PostMapping("/addBankAccount")
    public boolean addBankAccount(@RequestBody BankAccount account){
        return service.addAccount(account);
    }

    @DeleteMapping("/removeBankAccount/{accountNumber}")
    public boolean removeBankAccount(@PathVariable int accountNumber){
        return service.removeAccountByAccountNumber(accountNumber);
    }
}
