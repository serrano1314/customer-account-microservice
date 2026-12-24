package com.example.accountservice.service;

import com.example.accountservice.dto.CreateAccountRequest;
import com.example.accountservice.dto.CustomerInquiryResponse;

public interface AccountService {

    Long createAccount(CreateAccountRequest request);
    CustomerInquiryResponse getCustomerAccount(Long customerNumber);
    
}