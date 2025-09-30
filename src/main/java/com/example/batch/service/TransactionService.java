package com.example.batch.service;

import com.example.batch.model.Transaction;
import com.example.batch.repository.TransactionRepository;
import jakarta.persistence.OptimisticLockException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class TransactionService {
    private final TransactionRepository repo;

    public TransactionService(TransactionRepository repo) {
        this.repo = repo;
    }

    public Page<Transaction> search(String customerId, String accountNumber, String description, Pageable pageable) {
        if (customerId != null && !customerId.isBlank()) return repo.findByCustomerId(customerId, pageable);
        if (accountNumber != null && !accountNumber.isBlank()) return repo.findByAccountNumber(accountNumber, pageable);
        if (description != null && !description.isBlank()) return repo.findByDescriptionContainingIgnoreCase(description, pageable);
        return repo.findAll(pageable);
    }

    public Transaction updateDescription(String id, String newDescription, Long version) {
        Transaction trx = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Transaction not found"));
        if (!trx.getVersion().equals(version)) throw new OptimisticLockException("Concurrent update detected");
        trx.setDescription(newDescription);
        return repo.save(trx);
    }
}
