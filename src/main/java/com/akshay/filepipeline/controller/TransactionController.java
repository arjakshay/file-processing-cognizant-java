package com.akshay.filepipeline.controller;

import com.akshay.filepipeline.entity.Transaction;
import com.akshay.filepipeline.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Transaction APIs
 */
@RestController
@RequestMapping("/transactions")
@CrossOrigin
public class TransactionController {

    @Autowired
    private TransactionService service;

    /**
     * CREATE transaction
     */
    @PostMapping
    public Transaction create(@RequestBody Transaction transaction) {
        return service.createTransaction(transaction);
    }

    /**
     * GET all transactions
     */
    @GetMapping
    public List<Transaction> getAll() {
        return service.getAllTransactions();
    }

    /**
     * GET transaction by ID
     */
    @GetMapping("/{id}")
    public Transaction getById(@PathVariable Long id) {
        return service.getTransactionById(id);
    }

    /**
     * UPDATE transaction
     */
    @PutMapping("/{id}")
    public Transaction update(@PathVariable Long id,
                              @RequestBody Transaction transaction) {
        return service.updateTransaction(id, transaction);
    }

    /**
     * DELETE transaction
     */
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteTransaction(id);
        return "Transaction deleted successfully";
    }
}