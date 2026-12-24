package com.example.accountservice.exception;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(Long customerNumber) {
        super("Customer " + customerNumber + " not found");
    }
}