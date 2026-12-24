package com.example.accountservice.dto;

import java.util.List;

public class CustomerInquiryResponse {

    private final String customerNumber;
    private final String customerName;
    private final String customerMobile;
    private final String customerEmail;
    private final String address1;
    private final String address2;
    private final List<AccountDetailsResponse> savings;
    private final int transactionStatusCode;
    private final String transactionStatusDescription;

    public CustomerInquiryResponse(
            String customerNumber,
            String customerName,
            String customerMobile,
            String customerEmail,
            String address1,
            String address2,
            List<AccountDetailsResponse> savings,
            int transactionStatusCode,
            String transactionStatusDescription){
        this.customerNumber = customerNumber;
        this.customerName = customerName;
        this.customerMobile = customerMobile;
        this.customerEmail = customerEmail;
        this.address1 = address1;
        this.address2 = address2;
        this.savings = savings;
        this.transactionStatusCode = transactionStatusCode;
        this.transactionStatusDescription = transactionStatusDescription;
    }

    public String getCustomerNumber(){
        return customerNumber;
    }

    public String getCustomerName(){
        return customerName;
    }

    public String getCustomerMobile(){
        return customerMobile;
    }

    public String getCustomerEmail(){
        return customerEmail;
    }

    public String getAddress1(){
        return address1;
    }

    public String getAddress2(){
        return address2;
    }

    public List<AccountDetailsResponse> getSavings(){
        return savings;
    }

    public int getTransactionStatusCode(){
        return transactionStatusCode;
    }

    public String getTransactionStatusDescription(){
        return transactionStatusDescription;
    }
}