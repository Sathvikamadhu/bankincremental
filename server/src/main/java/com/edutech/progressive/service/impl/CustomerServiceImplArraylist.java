package com.edutech.progressive.service.impl;
 
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.service.CustomerService;
 
@Service("customerServiceImplArraylist")
public class CustomerServiceImplArraylist
        implements CustomerService {

    private static List<Customers> customersList =
            new ArrayList<>();

    public List<Customers> getAllCustomers()
            throws SQLException {

        return customersList;
    }

    @Override
    public int addCustomer(Customers customers)
            throws SQLException {

        customersList.add(customers);

        return customersList.size();
    }

    @Override
    public List<Customers> getAllCustomersSortedByName()
            throws SQLException {

        List<Customers> sortedList =
                new ArrayList<>(customersList);

        sortedList.sort(null);

        return sortedList;
    }

    public void emptyArrayList() {

        customersList.clear();
    }

  
}

