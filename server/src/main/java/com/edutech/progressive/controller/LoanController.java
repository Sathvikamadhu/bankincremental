package com.edutech.progressive.controller;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
 
import com.edutech.progressive.entity.Loan;

import com.edutech.progressive.service.LoanService;
 
import java.util.List;
 
@RestController

@RequestMapping("/loans")

public class LoanController {
 
    private final LoanService loanService;
 
    @Autowired

    public LoanController(LoanService loanService) {

        this.loanService = loanService;

    }
 
    @GetMapping

    public ResponseEntity<List<Loan>> getAllLoans() {

        List<Loan> loans = loanService.getAllLoans();

        return new ResponseEntity<>(loans, HttpStatus.OK);

    }
 
    @GetMapping("/{id}")

    public ResponseEntity<Loan> getLoanById(@PathVariable Long id) {

        Loan loan = loanService.getLoanById(id);
 
        if (loan == null) {

            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }
 
        return new ResponseEntity<>(loan, HttpStatus.OK);

    }
 
    @PostMapping

    public ResponseEntity<Loan> createLoan(@RequestBody Loan loan) {

        Loan savedLoan = loanService.createLoan(loan);

        return new ResponseEntity<>(savedLoan, HttpStatus.CREATED);

    }
 
    @PutMapping("/{id}")

    public ResponseEntity<Void> updateLoan(

            @PathVariable Long id,

            @RequestBody Loan loan) {
 
        Loan existingLoan = loanService.getLoanById(id);
 
        if (existingLoan == null) {

            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }
 
        loan.setId(id);

        loanService.updateLoan(loan);
 
        return new ResponseEntity<>(HttpStatus.OK);

    }
 
    @DeleteMapping("/{id}")

    public ResponseEntity<Void> deleteLoan(@PathVariable Long id) {
 
        Loan existingLoan = loanService.getLoanById(id);
 
        if (existingLoan == null) {

            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }
 
        loanService.deleteLoan(id);
 
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

}
 