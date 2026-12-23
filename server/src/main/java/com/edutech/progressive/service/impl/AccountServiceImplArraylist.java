package com.edutech.progressive.service.impl;
 
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
 
import org.springframework.stereotype.Service;
 
import com.edutech.progressive.entity.Accounts;
 
@Service
public class AccountServiceImplArraylist {
 
    private static List<Accounts> accountsList = new ArrayList<>();
 
    public AccountServiceImplArraylist() {
        if (accountsList == null) {
            accountsList = new ArrayList<>();
        }
    }
 
    public List<Accounts> getAllAccounts() throws SQLException {
        return accountsList;
    }
 
    public int addAccount(Accounts accounts) {
        accountsList.add(accounts);
        return accountsList.size();
    }
 
    public List<Accounts> getAllAccountsSortedByBalance() {
        List<Accounts> sortedAccounts = new ArrayList<>(accountsList);
        Collections.sort(sortedAccounts);
        return sortedAccounts;
    }
 
    public void emptyArrayList() {
        accountsList.clear();
    }
}