package com.akshay.filepipeline.service.impl;

import com.akshay.filepipeline.entity.Transaction;
import com.akshay.filepipeline.repository.TransactionRepository;
import com.akshay.filepipeline.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of TransactionService
 */
@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository repository;

    /**
     * Create a new transaction
     */
    @Override
    public Transaction createTransaction(Transaction transaction) {
        transaction.setStatus("NEW"); // default status
        return repository.save(transaction);
    }

    /**
     * Fetch all transactions
     */
    @Override
    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    /**
     * Fetch transaction by ID
     */
    @Override
    public Transaction getTransactionById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
    }

    /**
     * Update existing transaction
     */
    @Override
    public Transaction updateTransaction(Long id, Transaction updatedTransaction) {
        Transaction existing = getTransactionById(id);

        existing.setDate(updatedTransaction.getDate());
        existing.setDescription(updatedTransaction.getDescription());
        existing.setAmount(updatedTransaction.getAmount());
        existing.setType(updatedTransaction.getType());

        return repository.save(existing);
    }

    /**
     * Delete transaction
     */
    @Override
    public void deleteTransaction(Long id) {
        repository.deleteById(id);
    }
}