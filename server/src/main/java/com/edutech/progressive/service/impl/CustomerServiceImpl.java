package com.edutech.progressive.service.impl;
 
import java.sql.SQLException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
 
import com.edutech.progressive.dao.CustomerDAO;
import com.edutech.progressive.dao.CustomerDAOImpl;
import com.edutech.progressive.entity.Customers;
 
 
public class CustomerServiceImpl {
private CustomerDAO customerDAO;
public CustomerServiceImpl(CustomerDAO customerDAO){
    this.customerDAO=customerDAO;
}
public List<Customers> getAllCustomers() throws SQLException{
    return customerDAO.getAllCustomers();
}
public List<Customers> getAllCustomersSortedByName() throws SQLException{
       List<Customers> customers=customerDAO.getAllCustomers();
       Collections.sort(customers,Comparator.comparing(Customers::getName));
       return customers;
}
public int addCustomer(Customers customers) throws SQLException{
   return customerDAO.addCustomer(customers);
}
public void updateCustomer(Customers customers) throws SQLException{
    customerDAO.updateCustomer(customers);
}
public void deleteCustomer(int customerId) throws SQLException{
    customerDAO.deleteCustomer(customerId);
}
public Customers getCustomerById(int customerId) throws SQLException{
    return customerDAO.getCustomerById(customerId);
}
}