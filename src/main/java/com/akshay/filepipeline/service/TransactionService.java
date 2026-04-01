package com.akshay.filepipeline.service;

import com.akshay.filepipeline.entity.Transaction;

import java.util.List;

/**
 * Service interface to define business logic
 */
public interface TransactionService {

    Transaction createTransaction(Transaction transaction);

    List<Transaction> getAllTransactions();

    Transaction getTransactionById(Long id);

    Transaction updateTransaction(Long id, Transaction transaction);

    void deleteTransaction(Long id);
}