package com.example.demo.services;

import com.example.demo.entities.BankAccount;
import com.example.demo.exceptions.AccountAlreadyThereException;
import com.example.demo.exceptions.AccountNotFoundException;
import com.example.demo.repositories.BankAccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BankAccountServiceImp implements BankAccountService{

    @Autowired
    BankAccountRepo repo;

    @Override
    public List<BankAccount> getAllAccounts() {
        List<BankAccount> bankAccountList = repo.findAll();
        if(bankAccountList.isEmpty()){
            throw new AccountNotFoundException("No Account Found");
        }
        return bankAccountList;
    }

    @Override
    public BankAccount getAccountByAccountNumber(int accountNumber) {
        return repo.findById(accountNumber)
                .orElseThrow(
                        ()-> new AccountNotFoundException(
                                "Account Not Found For "+accountNumber
                        )
                );
    }

    @Override
    public boolean addAccount(BankAccount account) {
        if(repo.existsById(account.getAccountNumber())) {
            throw new AccountAlreadyThereException("Account With Account Number: "+account.getAccountNumber()+" Already There.");
        }
        repo.save(account);
        return true;
    }

    @Override
    public boolean removeAccountByAccountNumber(int accountNumber) {
        if(repo.existsById(accountNumber)){
            repo.deleteById(accountNumber);
            return true;
        }
        throw new AccountNotFoundException("Account Not Found For "+accountNumber);
    }
}
