package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BankAccount {
    @Id
    private int accountNumber;
    private String holderName;
    private String currency;
    private String branch;


    public Integer getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Integer accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String toString(){
        return "{\n"+
                    "\n\taccountNumber: "+this.accountNumber+
                    "\n\taccountHolderName: "+this.holderName+
                    "\n\tcurrency: "+this.currency+
                    "\n\tbranch: "+this.branch+
                "\n}"
                ;
    }
}
