package com.edutech.progressive.dao;
 
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
 
import com.edutech.progressive.entity.Accounts;
 
public class AccountDAOImpl implements AccountDAO{
   private List<Accounts> accountsList=new ArrayList<>();
   @Override 
   public List<Accounts> getAllAccounts() throws SQLException{
    return accountsList;
   }
   @Override
   public List<Accounts> getAllAccountsByCustomer(int customer_id) throws SQLException{
    List<Accounts> result=new ArrayList<>();
    for(Accounts account:accountsList){
        if(account.getCustomerId()==customer_id){
            result.add(account);
        }
    }
    return result;
   }
   @Override 
   public Accounts getAccountById(int accountId) throws SQLException{
    for(Accounts account:accountsList){
        if(account.getAccountId()==accountId){
            return account;
        }
    }
    return null;
   }
   @Override 
   public int addAccount(Accounts accounts) throws SQLException{
    accountsList.add(accounts);
    return accounts.getAccountId();
   }
   @Override 
   public void updateAccount(Accounts accounts) throws SQLException{
    for(int i=0;i<accountsList.size();i++){
        if(accountsList.get(i).getAccountId()==accounts.getAccountId()){
            accountsList.set(i,accounts);
            return;
        }
    }
   }
   @Override 
   public void deleteAccount(int accountId) throws SQLException{
    accountsList.removeIf(account -> account.getAccountId()== accountId);
   }
 
}
