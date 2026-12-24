package com.example.accountservice.dto;

public class ErrorResponse {

    private final int transactionStatusCode;
    private final String transactionStatusDescription;

    public ErrorResponse(int transactionStatusCode, String transactionStatusDescription){
        this.transactionStatusCode = transactionStatusCode;
        this.transactionStatusDescription = transactionStatusDescription;
    }

    public int getTransactionStatusCode(){
        return transactionStatusCode;
    }

    public String getTransactionStatusDescription(){
        return transactionStatusDescription;
    }
}