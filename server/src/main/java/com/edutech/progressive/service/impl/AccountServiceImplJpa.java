package com.edutech.progressive.service.impl;
 
import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.exception.AccountNotFoundException;
import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.repository.TransactionRepository;
import com.edutech.progressive.service.AccountService;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
 
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
 
@Service
public class AccountServiceImplJpa implements AccountService {
 
    private final AccountRepository accountRepository;
 
    @Autowired
    private TransactionRepository transactionRepository;
 
    @Autowired
    public AccountServiceImplJpa(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
 
    @Override
    public List<Accounts> getAllAccounts() throws SQLException {
        return accountRepository.findAll();
    }
 
    @Override
    public List<Accounts> getAccountsByUser(int userId) throws SQLException {
        List<Accounts> accounts = new ArrayList<>();
 
        for (Accounts account : accountRepository.findAll()) {
            if (account.getCustomerId() == userId) {
                accounts.add(account);
            }
        }
 
        return accounts;
    }
 
    @Override
    public Accounts getAccountById(int accountId) throws SQLException {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found with ID: " + accountId));
    }
 
    @Override
    public int addAccount(Accounts accounts) throws SQLException {
        Accounts savedAccount = accountRepository.save(accounts);
        return savedAccount.getAccountId();
    }
 
    @Override
    public void updateAccount(Accounts accounts) throws SQLException {
        accountRepository.save(accounts);
    }
 
    @Override
    @Transactional
    public void deleteAccount(int accountId) throws SQLException {
        transactionRepository.deleteByAccountId(accountId);
        accountRepository.deleteById(accountId);
    }
 
    @Override
    public List<Accounts> getAllAccountsSortedByBalance() throws SQLException {
        List<Accounts> accounts = accountRepository.findAll();
        Collections.sort(accounts);
        return accounts;
    }
}