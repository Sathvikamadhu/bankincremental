package com.edutech.progressive.service.impl;
 
import java.sql.SQLException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
 
import com.edutech.progressive.dao.AccountDAO;
import com.edutech.progressive.entity.Accounts;
 
public class AccountServiceImpl  {
private AccountDAO accountDAO;
public AccountServiceImpl(AccountDAO accountDAO){
    this.accountDAO=accountDAO;
}
  public List<Accounts> getAllAccounts() throws SQLException{
    return accountDAO.getAllAccounts();
}
public int addAccount(Accounts accounts) throws SQLException{
    return accountDAO.addAccount(accounts);
}
  public List<Accounts> getAllAccountsSortedByBalance() throws SQLException{
       List<Accounts> accounts=accountDAO.getAllAccounts();
       Collections.sort(accounts,Comparator.comparingDouble(Accounts::getBalance));
       return accounts;
}
public List<Accounts> getAccountsByUser(int userId) throws SQLException{
    return accountDAO.getAllAccountsByCustomer(userId);
}
public Accounts getAccountById(int accountId) throws SQLException{
    return accountDAO.getAccountById(accountId);
}
  public void updateAccount(Accounts accounts) throws SQLException{
   accountDAO.updateAccount(accounts);
}
public void deleteAccount(int accountId) throws SQLException{
    accountDAO.deleteAccount(accountId);
}
}