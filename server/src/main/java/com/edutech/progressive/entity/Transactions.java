package com.edutech.progressive.entity;
 
import java.util.Date;
import javax.persistence.*;
 
@Entity
public class Transactions {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int transactionId;
 
    private int accountId;
    private int customerId;
    private double amount;
    private String transactionType;
    private Date transactionDate;
 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "accountId", insertable = false, updatable = false)
    private Accounts accounts;
 
    public Transactions() {
    }
 
    public Transactions(int transactionId, int accountId, double amount,
                        Date transactionDate, String transactionType) {
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.amount = amount;
        this.transactionDate = transactionDate;
        this.transactionType = transactionType;
    }
 
    public int getTransactionId() {
        return transactionId;
    }
 
    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }
 
    public int getAccountId() {
        return accountId;
    }
 
    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }
 
    public int getCustomerId() {
        return customerId;
    }
 
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
 
    public double getAmount() {
        return amount;
    }
 
    public void setAmount(double amount) {
        this.amount = amount;
    }
 
    public String getTransactionType() {
        return transactionType;
    }
 
    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }
 
    public Date getTransactionDate() {
        return transactionDate;
    }
 
    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }
 
    public Accounts getAccounts() {
        return accounts;
    }
 
    public void setAccounts(Accounts accounts) {
        this.accounts = accounts;
 
        if (accounts != null) {
            this.accountId = accounts.getAccountId();
        }
    }
}