package com.example.demo.exceptions;

public class AccountAlreadyThereException extends RuntimeException {
    public AccountAlreadyThereException(String message){
        super(message);
    }
}
