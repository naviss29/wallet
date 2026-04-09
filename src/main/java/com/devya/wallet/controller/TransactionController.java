package com.devya.wallet.controller;

import com.devya.wallet.model.Transaction;
import com.devya.wallet.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

private final TransactionService transactionService;

@GetMapping
public List<Transaction> getAll() {
    return transactionService.findAll();
}

@GetMapping("/{id}")
public Transaction getById(@PathVariable UUID id) {
    return transactionService.findById(id);
}

@PostMapping
public Transaction create(@RequestBody Transaction entity) {
    return transactionService.save(entity);
}

@DeleteMapping("/{id}")
public void delete(@PathVariable UUID id) {
    transactionService.delete(id);
}

}