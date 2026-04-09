package com.devya.wallet.service;

import com.devya.wallet.model.Transaction;
import com.devya.wallet.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {

private final TransactionRepository transactionRepository;

public List<Transaction> findAll() {
    return transactionRepository.findAll();
}

public Transaction findById(UUID id) {
    return transactionRepository.findById(id).orElseThrow();
}

public Transaction save(Transaction entity) {
    return transactionRepository.save(entity);
}

public void delete(UUID id) {
    transactionRepository.deleteById(id);
}

}