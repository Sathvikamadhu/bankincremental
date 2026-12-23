package com.edutech.progressive.service;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
 
import com.edutech.progressive.entity.Loan;

import com.edutech.progressive.repository.LoanRepository;
 
@Service

public class LoanService {
 
    private final LoanRepository loanRepository;
 
    @Autowired

    public LoanService(LoanRepository loanRepository) {

        this.loanRepository = loanRepository;

    }
 
    public List<Loan> getAllLoans() {

        return loanRepository.findAll();

    }
 
    public Loan getLoanById(Long id) {

        return loanRepository.findById(id).orElse(null);

    }
 
    public Loan createLoan(Loan loan) {

        return loanRepository.save(loan);

    }
 
    public void updateLoan(Loan loan) {

        Loan existingLoan = loanRepository.findById(loan.getId())

                .orElse(null);
 
        if (existingLoan != null) {

            existingLoan.setLoanType(loan.getLoanType());

            existingLoan.setAmount(loan.getAmount());

            existingLoan.setDuration(loan.getDuration());
 
            loanRepository.save(existingLoan);

        }

    }
 
    public void deleteLoan(Long id) {

        if (loanRepository.existsById(id)) {

            loanRepository.deleteById(id);

        }

    }

}

 