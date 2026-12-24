package com.example.accountservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.accountservice.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}