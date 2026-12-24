package com.example.accountservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Optional;

import com.example.accountservice.dto.AccountDetailsResponse;
import com.example.accountservice.dto.CreateAccountRequest;
import com.example.accountservice.dto.CustomerInquiryResponse;
import com.example.accountservice.entity.Account;
import com.example.accountservice.entity.AccountType;
import com.example.accountservice.entity.Customer;
import com.example.accountservice.exception.CustomerNotFoundException;
import com.example.accountservice.repository.AccountRepository;
import com.example.accountservice.repository.CustomerRepository;
import com.example.accountservice.service.AccountServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AccountServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountServiceImpl accountService;

    @Test
    void getCustomerAccountThrowsWhenCustomerDoesNotExist() {
        Long customerNumber = 999L;
        when(customerRepository.findById(customerNumber))
                .thenReturn(Optional.empty());

        assertThrows(
                CustomerNotFoundException.class,
                () -> accountService.getCustomerAccount(customerNumber));

        verifyNoInteractions(accountRepository);
    }

    @Test
    void createAccountSavesCustomerAndAccount() {
        CreateAccountRequest request = new CreateAccountRequest();
        request.setCustomerName("Test");
        request.setCustomerMobile("09081234567");
        request.setCustomerEmail("test12345@gmail.com");
        request.setAddress1("test");
        request.setAddress2("test");
        request.setAccountType("S");

        Customer savedCustomer = mock(Customer.class);
        when(savedCustomer.getCustomerNumber()).thenReturn(123L);
        when(customerRepository.save(any(Customer.class))).thenReturn(savedCustomer);

        Long customerNumber = accountService.createAccount(request);

        assertEquals(Long.valueOf(123L), customerNumber);

        ArgumentCaptor<Account> accountCaptor = ArgumentCaptor.forClass(Account.class);
        verify(accountRepository).save(accountCaptor.capture());

        Account savedAccount = accountCaptor.getValue();
        assertSame(savedCustomer, savedAccount.getCustomer());
        assertEquals(AccountType.SAVINGS, savedAccount.getAccountType());
        assertEquals(BigDecimal.ZERO, savedAccount.getAvailableBalance());
    }

    @Test
    void getCustomerAccountReturnsCustomerAndAccounts() {
        Long customerNumber = 123L;

        Customer customer = mock(Customer.class);
        when(customer.getCustomerNumber()).thenReturn(customerNumber);
        when(customer.getCustomerName()).thenReturn("Test");
        when(customer.getCustomerMobile()).thenReturn("09081234567");
        when(customer.getCustomerEmail()).thenReturn("test12345@gmail.com");
        when(customer.getAddress1()).thenReturn("test");
        when(customer.getAddress2()).thenReturn("test");

        Account account = mock(Account.class);
        when(account.getAccountNumber()).thenReturn(10001L);
        when(account.getAccountType()).thenReturn(AccountType.SAVINGS);
        when(account.getAvailableBalance()).thenReturn(new BigDecimal("0.00"));

        when(customerRepository.findById(customerNumber))
                .thenReturn(Optional.of(customer));
        when(accountRepository.findByCustomer_CustomerNumber(customerNumber))
                .thenReturn(Collections.singletonList(account));

        CustomerInquiryResponse response =
                accountService.getCustomerAccount(customerNumber);

        assertEquals("123", response.getCustomerNumber());
        assertEquals("Test", response.getCustomerName());
        assertEquals(302, response.getTransactionStatusCode());
        assertEquals("Customer Account found",
                response.getTransactionStatusDescription());

        assertEquals(1, response.getSavings().size());
        AccountDetailsResponse accountResponse = response.getSavings().get(0);
        assertEquals(Long.valueOf(10001L), accountResponse.getAccountNumber());
        assertEquals("Savings", accountResponse.getAccountType());
        assertEquals(new BigDecimal("0.00"), accountResponse.getAvailableBalance());
    }
}

