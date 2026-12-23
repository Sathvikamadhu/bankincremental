package com.edutech.progressive.dao;
 
 
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
 
import com.edutech.progressive.entity.Accounts;
 
public interface AccountDAO {
    List<Accounts> getAllAccounts() throws SQLException;
    Accounts getAccountById(int accountId) throws SQLException;
    int addAccount(Accounts accounts) throws SQLException;
    void updateAccount(Accounts accounts) throws SQLException ;
    void deleteAccount(int accountId) throws SQLException;
    default List<Accounts> getAllAccountsByCustomer(int customerId) throws SQLException{
        return Collections.emptyList();
    }
}