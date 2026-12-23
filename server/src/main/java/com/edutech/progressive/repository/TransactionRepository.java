package com.edutech.progressive.repository;
 
import com.edutech.progressive.entity.Transactions;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Modifying;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.repository.query.Param;

import java.util.List;
 
public interface TransactionRepository extends JpaRepository<Transactions, Integer> {
 
    Transactions findByTransactionId(int transactionId);
 
    List<Transactions> findByAccountId(int accountId);
 
    @Modifying

    @Query("DELETE FROM Transactions t WHERE t.accountId = :accountId")

    void deleteByAccountId(@Param("accountId") int accountId);
 
    @Modifying

    @Query("DELETE FROM Transactions t WHERE t.customerId = :customerId")

    void deleteByCustomerId(@Param("customerId") int customerId);

}
 