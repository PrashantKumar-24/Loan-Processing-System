package com.loan.loan_processing_system.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.loan.loan_processing_system.entity.Loan;
import com.loan.loan_processing_system.service.LoanService;
import com.loan.loan_processing_system.dto.LoanRequest;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.loan.loan_processing_system.entity.LoanStatus;
import org.springframework.data.domain.Page;
@RestController
@RequestMapping("/loans")
public class LoanController {

    @Autowired
    private LoanService service;

    @PostMapping
    public Loan applyLoan(@RequestBody LoanRequest request) {
        return service.applyLoan(request);
    }

    @GetMapping
    public List<Loan> getAllLoans() {
        return service.getAllLoans();
    }

    @GetMapping("/id/{id}")
    public Loan getLoanById(
            @PathVariable Long id) {

        return service.getLoanById(id);
    }

    @PutMapping("/verify/{id}")
    public Loan verifyLoan(@PathVariable Long id) {
        return service.verifyLoan(id);
    }
    
    @PutMapping("/approve/{id}")
    public Loan approveLoan(@PathVariable Long id) {

        return service.approveLoan(id);
    }
    
    @PutMapping("/reject/{id}")
    public Loan rejectLoan(@PathVariable Long id) {

        return service.rejectLoan(id);
    }
    
    @GetMapping("/status/{status}")
    public List<Loan> getLoansByStatus(
            @PathVariable LoanStatus status) {

        return service.getLoansByStatus(status);
    }
    
    @GetMapping("/page")
    public Page<Loan> getLoans(

            @RequestParam int page,

            @RequestParam int size) {

        return service.getLoans(
                page,
                size);
    }
    
    @GetMapping("/user/{userId}")
    public List<Loan> getLoansByUser(
            @PathVariable Long userId) {

        return service.getLoansByUser(userId);
    }
    
    @GetMapping("/count")
    public long totalLoans() {

        return service.totalLoans();
    }
    
    @PutMapping("/{id}")
    public Loan updateLoan(
            @PathVariable Long id,
            @RequestBody Loan loan) {

        return service.updateLoan(id, loan);
    }
    
    @DeleteMapping("/{id}")
    public String deleteLoan(
            @PathVariable Long id) {

        return service.deleteLoan(id);
    }
    
    @GetMapping("/amount/{amount}")
    public List<Loan> getLoansAboveAmount(
            @PathVariable Double amount) {

        return service.getLoansAboveAmount(amount);
    }
    
    
}