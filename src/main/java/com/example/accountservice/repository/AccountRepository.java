package com.example.accountservice.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.accountservice.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

    List<Account> findByCustomer_CustomerNumber(Long customerNumber);
}