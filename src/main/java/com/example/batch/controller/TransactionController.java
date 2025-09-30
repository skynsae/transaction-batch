package com.example.batch.controller;

import com.example.batch.model.Transaction;
import com.example.batch.service.TransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @GetMapping
    public Page<Transaction> search(@RequestParam(required = false) String customerId,
                                    @RequestParam(required = false) String accountNumber,
                                    @RequestParam(required = false) String description,
                                    Pageable pageable) {
        return service.search(customerId, accountNumber, description, pageable);
    }

   @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") String id,
                                @RequestParam("description") String description,
                                @RequestParam("version") Long version) {
        try {
            return ResponseEntity.ok(service.updateDescription(id, description, version));
        } catch (jakarta.persistence.OptimisticLockException e) {
            return ResponseEntity.status(409).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
