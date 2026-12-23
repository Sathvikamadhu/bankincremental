package com.edutech.progressive.controller;
 
import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.exception.CustomerAlreadyExistsException;
import com.edutech.progressive.service.impl.CustomerServiceImplJpa;
import com.edutech.progressive.service.impl.CustomerServiceImplArraylist;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.sql.SQLException;
import java.util.List;
 
@RestController
@RequestMapping("/customers")
public class CustomerController {
 
    @Autowired
    private CustomerServiceImplJpa customerServiceJpa;
 
    @Autowired
    private CustomerServiceImplArraylist customerServiceArraylist;
 
    @GetMapping
    public ResponseEntity<List<Customers>> getAllCustomers() throws SQLException {
        return ResponseEntity.ok(customerServiceJpa.getAllCustomers());
    }
 
    @GetMapping("/{customerId}")
    public ResponseEntity<Customers> getCustomerById(@PathVariable int customerId)
            throws SQLException {
 
        Customers customer = customerServiceJpa.getCustomerById(customerId);
 
        if (customer == null) {
            return ResponseEntity.notFound().build();
        }
 
        return ResponseEntity.ok(customer);
    }
 
    @GetMapping("/fromArrayList")
    public ResponseEntity<List<Customers>> getAllCustomersFromArrayList()
            throws SQLException {
        return ResponseEntity.ok(customerServiceArraylist.getAllCustomers());
    }
 
    @GetMapping("/fromArrayList/all")
    public ResponseEntity<List<Customers>> getAllCustomersSortedByNameFromArrayList()
            throws SQLException {
        return ResponseEntity.ok(customerServiceArraylist.getAllCustomersSortedByName());
    }
 
    @PostMapping
    public ResponseEntity<?> addCustomer(@RequestBody Customers customers)
            throws SQLException {
 
        try {
            int customerId = customerServiceJpa.addCustomer(customers);
            return ResponseEntity.status(HttpStatus.CREATED).body(customerId);
 
        } catch (CustomerAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
 
    @PostMapping("/toArrayList")
    public ResponseEntity<Integer> addCustomersToArrayList(@RequestBody Customers customers)
            throws SQLException {
        int customerId = customerServiceArraylist.addCustomer(customers);
        return ResponseEntity.status(HttpStatus.CREATED).body(customerId);
    }
 
    @PutMapping("/{customerId}")
    public ResponseEntity<?> updateCustomer(
            @PathVariable int customerId,
            @RequestBody Customers customers) throws SQLException {
 
        try {
            customers.setCustomerId(customerId);
            customerServiceJpa.updateCustomer(customers);
            return ResponseEntity.ok().build();
 
        } catch (CustomerAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
 
    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable int customerId)
            throws SQLException {
 
        customerServiceJpa.deleteCustomer(customerId);
        return ResponseEntity.ok().build();
    }
}