package com.edutech.progressive.controller;
 
import com.edutech.progressive.entity.Transactions;
import com.edutech.progressive.exception.AccountNotFoundException;
import com.edutech.progressive.exception.WithdrawalLimitException;
import com.edutech.progressive.exception.OutOfBalanceException;
import com.edutech.progressive.service.impl.TransactionServiceImplJpa;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.sql.SQLException;
import java.util.List;
 
@RestController
public class TransactionController {
 
    @Autowired
    private TransactionServiceImplJpa transactionServiceImplJpa;
 
    @GetMapping("/transactions")
    public ResponseEntity<List<Transactions>> getAllTransactions()
            throws SQLException {
        return ResponseEntity.ok(transactionServiceImplJpa.getAllTransactions());
    }
 
    @GetMapping("/transactions/{transactionId}")
    public ResponseEntity<Transactions> getTransactionById(
            @PathVariable int transactionId) throws SQLException {
 
        Transactions transaction =
                transactionServiceImplJpa.getTransactionById(transactionId);
 
        if (transaction == null) {
            return ResponseEntity.notFound().build();
        }
 
        return ResponseEntity.ok(transaction);
    }
 
    @PostMapping("/transactions")
    public ResponseEntity<Integer> addTransaction(
            @RequestBody Transactions transaction) throws SQLException {
 
        try {
            int id = transactionServiceImplJpa.addTransaction(transaction);
            return ResponseEntity.status(201).body(id);
 
        } catch (AccountNotFoundException e) {
            return ResponseEntity.notFound().build();
 
        } catch (WithdrawalLimitException e) {
            return ResponseEntity.badRequest().build();
 
        } catch (OutOfBalanceException e) {
            return ResponseEntity.badRequest().build();
        }
    }
 
    @PutMapping("/transactions/{transactionId}")
    public ResponseEntity<Void> updateTransaction(
            @PathVariable int transactionId,
            @RequestBody Transactions transaction) throws SQLException {
 
        Transactions existingTransaction =
                transactionServiceImplJpa.getTransactionById(transactionId);
 
        if (existingTransaction == null) {
            return ResponseEntity.notFound().build();
        }
 
        transaction.setTransactionId(transactionId);
        transactionServiceImplJpa.updateTransaction(transaction);
 
        return ResponseEntity.ok().build();
    }
 
    @DeleteMapping("/transactions/{transactionId}")
    public ResponseEntity<Void> deleteTransaction(
            @PathVariable int transactionId) throws SQLException {
 
        Transactions transaction =
                transactionServiceImplJpa.getTransactionById(transactionId);
 
        if (transaction == null) {
            return ResponseEntity.notFound().build();
        }
 
        transactionServiceImplJpa.deleteTransaction(transactionId);
 
        return ResponseEntity.noContent().build();
    }
 
    @GetMapping("/transactions/user/{customerId}")
    public ResponseEntity<List<Transactions>> getAllTransactionsByCustomerId(
            @PathVariable int customerId) throws SQLException {
 
        try {
            return ResponseEntity.ok(
                    transactionServiceImplJpa.getTransactionsByCustomerId(customerId));
 
        } catch (AccountNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
