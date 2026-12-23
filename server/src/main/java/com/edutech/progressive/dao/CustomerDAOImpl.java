package com.edutech.progressive.dao;
 
import java.util.ArrayList;
 
import com.edutech.progressive.dto.CustomerAccountInfo;
import com.edutech.progressive.entity.Customers;
import java.util.List;
 
public class CustomerDAOImpl implements CustomerDAO {
private List<Customers> customerList=new ArrayList<>();
@Override 
   public Customers getCustomerById(int customerId){
    for(Customers customer:customerList){
        if(customer.getCustomerId()==customerId){
            return customer;
        }
    }
    return null;
   }
    @Override 
   public int addCustomer(Customers customers){
    customerList.add(customers);
    return customers.getCustomerId();
   }
   @Override 
   public void updateCustomer(Customers customers){
    for(int i=0;i<customerList.size();i++){
        if(customerList.get(i).getCustomerId()==customers.getCustomerId()){
            customerList.set(i,customers);
            return;
        }
    }
}
@Override 
   public void deleteCustomer(int customerId){
    customerList.removeIf(customer -> customer.getCustomerId()== customerId);
   }
   @Override 
   public CustomerAccountInfo getCustomerAccountInfo(int customerId){
    return null;
   }
   @Override
   public List<Customers> getAllCustomers() {
    return customerList;
   }
}
