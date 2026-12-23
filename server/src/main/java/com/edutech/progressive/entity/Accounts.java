package com.edutech.progressive.entity;
 
import javax.persistence.*;
 
@Entity
public class Accounts implements Comparable<Accounts> {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int accountId;
 
    private int customerId;
    private double balance;
 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customerId", insertable = false, updatable = false)
    private Customers customer;
 
    public Accounts() {
    }
 
    public Accounts(int accountId, int customerId, double balance) {
        this.accountId = accountId;
        this.customerId = customerId;
        this.balance = balance;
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
 
    public double getBalance() {
        return balance;
    }
 
    public void setBalance(double balance) {
        this.balance = balance;
    }
 
    public Customers getCustomer() {
        return customer;
    }
 
    public void setCustomer(Customers customer) {
        this.customer = customer;
        if (customer != null) {
            this.customerId = customer.getCustomerId();
        }
    }
 
    @Override
    public int compareTo(Accounts otherAccounts) {
        return Double.compare(this.balance, otherAccounts.balance);
    }
}