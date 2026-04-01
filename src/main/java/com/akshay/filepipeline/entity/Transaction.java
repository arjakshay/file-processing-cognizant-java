package com.akshay.filepipeline.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Entity class representing a financial transaction.
 * This maps to DB table: transaction
 */
@Entity
@Table(name = "transactions")
@Data               // Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Default constructor
@AllArgsConstructor // All args constructor
@Builder            // Builder pattern (clean object creation)
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Transaction date
     */
    private LocalDate date;

    /**
     * Description (e.g., Swiggy, Salary)
     */
    @Column(nullable = false)
    private String description;

    /**
     * Amount of transaction
     */
    @Column(nullable = false)
    private Double amount;

    /**
     * Type: CREDIT / DEBIT
     */
    @Column(nullable = false)
    private String type;

    /**
     * Status: NEW / PROCESSED / FAILED
     */
    private String status;
}