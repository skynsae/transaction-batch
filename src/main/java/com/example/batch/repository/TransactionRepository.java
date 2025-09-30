package com.example.batch.repository;

import com.example.batch.model.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
    Page<Transaction> findByCustomerId(String customerId, Pageable pageable);
    Page<Transaction> findByAccountNumber(String accountNumber, Pageable pageable);
    Page<Transaction> findByDescriptionContainingIgnoreCase(String description, Pageable pageable);
}
