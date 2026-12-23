package com.edutech.progressive.dao;
 
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.edutech.progressive.entity.Transactions;
 
public class TransactionDAOImpl implements TransactionDAO {
 
    private List<Transactions> transactionList = new ArrayList<>();
 
    @Override
    public List<Transactions> getAllTransactions() throws SQLException {
        return transactionList;
    }
 
    @Override
    public Transactions getTransactionById(int transactionId) throws SQLException {
        for (Transactions transaction : transactionList) {
            if (transaction.getTransactionId() == transactionId) {
                return transaction;
            }
        }
        return null;
    }
 
    @Override
    public int addTransaction(Transactions transaction) throws SQLException {
        transactionList.add(transaction);
        return transaction.getTransactionId();
    }
 
    @Override
    public void updateTransaction(Transactions transaction) throws SQLException {
        for (int i = 0; i < transactionList.size(); i++) {
            if (transactionList.get(i).getTransactionId() == transaction.getTransactionId()) {
                transactionList.set(i, transaction);
                return;
            }
        }
    }
 
    @Override
    public void deleteTransaction(int transactionId) throws SQLException {
        transactionList.removeIf(transaction ->
                transaction.getTransactionId() == transactionId);
    }
}