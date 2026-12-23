package com.edutech.progressive.service.impl;
 
import com.edutech.progressive.entity.Transactions;
import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.exception.AccountNotFoundException;
import com.edutech.progressive.exception.WithdrawalLimitException;
import com.edutech.progressive.exception.OutOfBalanceException;
import com.edutech.progressive.repository.TransactionRepository;
import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.service.TransactionService;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
 
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
 
@Service
public class TransactionServiceImplJpa implements TransactionService {
 
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
 
    @Autowired
    public TransactionServiceImplJpa(
            TransactionRepository transactionRepository,
            AccountRepository accountRepository) {
 
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }
 
    @Override
    public List<Transactions> getAllTransactions() throws SQLException {
        return transactionRepository.findAll();
    }
 
    @Override
    public Transactions getTransactionById(int transactionId) throws SQLException {
 
        Transactions transaction = transactionRepository.findByTransactionId(transactionId);
 
        if (transaction == null) {
            return null;
        }
 
        accountRepository.findById(transaction.getAccountId())
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found with ID: " + transaction.getAccountId()));
 
        return transaction;
    }
 
    @Override
    @Transactional
    public int addTransaction(Transactions transaction) throws SQLException {
 
        Accounts account = accountRepository.findById(transaction.getAccountId())
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found with ID: " + transaction.getAccountId()));
 
        double amount = transaction.getAmount();
        double balance = account.getBalance();
 
        if ("debit".equalsIgnoreCase(transaction.getTransactionType())) {
 
            if (amount > 30000) {
                throw new WithdrawalLimitException(
                        "Withdrawal amount cannot exceed 30000");
            }
 
            if (amount > balance) {
                throw new OutOfBalanceException(
                        "Insufficient account balance");
            }
 
            account.setBalance(balance - amount);
 
        } else if ("credit".equalsIgnoreCase(transaction.getTransactionType())) {
 
            account.setBalance(balance + amount);
        }
 
        accountRepository.save(account);
 
        Transactions savedTransaction = transactionRepository.save(transaction);
 
        return savedTransaction.getTransactionId();
    }
 
    @Override
    public void updateTransaction(Transactions transaction) throws SQLException {
        transactionRepository.save(transaction);
    }
 
    @Override
    public void deleteTransaction(int transactionId) throws SQLException {
        transactionRepository.deleteById(transactionId);
    }
 
    @Override
    public List<Transactions> getTransactionsByCustomerId(int customerId)
            throws SQLException {
 
        List<Accounts> customerAccounts = new ArrayList<>();
 
        for (Accounts account : accountRepository.findAll()) {
            if (account.getCustomerId() == customerId) {
                customerAccounts.add(account);
            }
        }
 
        if (customerAccounts.isEmpty()) {
            throw new AccountNotFoundException(
                    "No account found for customer ID: " + customerId);
        }
 
        List<Transactions> transactions = new ArrayList<>();
 
        for (Transactions transaction : transactionRepository.findAll()) {
            for (Accounts account : customerAccounts) {
                if (transaction.getAccountId() == account.getAccountId()) {
                    transactions.add(transaction);
                    break;
                }
            }
        }
 
        return transactions;
    }
}