package com.example.accountservice.dto;

public class CreateAccountResponse {
    private final long customerNumber;
    private final int transactionStatusCode;
    private final String transactionStatusDescription;

    public CreateAccountResponse(long customerNumber,int transactionStatusCode,String transactionStatusDescription) {
        this.customerNumber = customerNumber;
        this.transactionStatusCode = transactionStatusCode;
        this.transactionStatusDescription = transactionStatusDescription;
    }

    public long getCustomerNumber(){
        return customerNumber;
    }

    public int getTransactionStatusCode(){
        return transactionStatusCode;
    }

    public String getTransactionStatusDescription(){
        return transactionStatusDescription;
    }


}
