package com.example.accountservice.controller;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.accountservice.dto.CreateAccountRequest;
import com.example.accountservice.dto.CreateAccountResponse;
import com.example.accountservice.dto.CustomerInquiryResponse;
import com.example.accountservice.service.AccountService;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<CreateAccountResponse> createAccount(
        @Valid
        @RequestBody
        CreateAccountRequest request
    ){
        Long customerNumber = accountService.createAccount(request);

        CreateAccountResponse response = new CreateAccountResponse(
            customerNumber,
            HttpStatus.CREATED.value(),
            "Customer account created"
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{customerNumber}")
    public ResponseEntity<CustomerInquiryResponse> getCustomerAccount(@PathVariable Long customerNumber){
        CustomerInquiryResponse response = accountService.getCustomerAccount(customerNumber);

        return ResponseEntity.status(HttpStatus.FOUND).body(response);
    } 
    
}
