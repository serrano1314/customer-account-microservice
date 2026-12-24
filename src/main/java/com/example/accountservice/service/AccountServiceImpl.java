package com.example.accountservice.service;

import java.util.List;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.example.accountservice.dto.AccountDetailsResponse;
import com.example.accountservice.dto.CreateAccountRequest;
import com.example.accountservice.dto.CustomerInquiryResponse;
import com.example.accountservice.entity.Account;
import com.example.accountservice.entity.AccountType;
import com.example.accountservice.entity.Customer;
import com.example.accountservice.exception.CustomerNotFoundException;
import com.example.accountservice.repository.AccountRepository;
import com.example.accountservice.repository.CustomerRepository;


@Service
public class AccountServiceImpl implements AccountService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    public AccountServiceImpl(CustomerRepository customerRepository,AccountRepository accountRepository) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    @Transactional
    public Long createAccount(CreateAccountRequest request) {
        Customer customer = new Customer(
            request.getCustomerName(),
            request.getCustomerMobile(),
            request.getCustomerEmail(),
            request.getAddress1(),
            request.getAddress2()
        );

        Customer savedCustomer = customerRepository.save(customer);

        Account account = new Account(
            savedCustomer,
            AccountType.fromCode(request.getAccountType())
        );
        accountRepository.save(account);
        
        return savedCustomer.getCustomerNumber();
    }

    @Override
    @Transactional
    public CustomerInquiryResponse getCustomerAccount(Long customerNumber) {
        Customer customer = customerRepository.findById(customerNumber).orElseThrow(() -> new CustomerNotFoundException(customerNumber));

        List<AccountDetailsResponse> savings = accountRepository
                .findByCustomer_CustomerNumber(customerNumber)
                .stream()
                .map(account -> new AccountDetailsResponse(
                        account.getAccountNumber(),
                        account.getAccountType().getDisplayName(),
                        account.getAvailableBalance()))
                .collect(Collectors.toList());

        return new CustomerInquiryResponse(
                String.valueOf(customer.getCustomerNumber()),
                customer.getCustomerName(),
                customer.getCustomerMobile(),
                customer.getCustomerEmail(),
                customer.getAddress1(),
                customer.getAddress2(),
                savings,
                302,
                "Customer Account found");
    }
    
}
