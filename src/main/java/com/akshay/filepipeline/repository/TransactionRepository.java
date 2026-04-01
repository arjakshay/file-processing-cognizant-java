package com.akshay.filepipeline.repository;

import com.akshay.filepipeline.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Transaction entity.
 * Provides built-in CRUD operations.
 */
@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // You can add custom queries later if needed
    // Example:
    // List<Transaction> findByType(String type);
}