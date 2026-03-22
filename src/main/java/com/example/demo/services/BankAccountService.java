package com.example.demo.services;


import com.example.demo.entities.BankAccount;
import com.example.demo.repositories.BankAccountRepo;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public interface BankAccountService {
    public List<BankAccount> getAllAccounts();
    public BankAccount getAccountByAccountNumber(int accountNumber);
    public boolean addAccount(BankAccount account);
    public boolean removeAccountByAccountNumber(int accountNumber);
}
