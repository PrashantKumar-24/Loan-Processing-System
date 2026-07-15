package com.loan.loan_processing_system.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.loan.loan_processing_system.entity.Loan;
import com.loan.loan_processing_system.repository.LoanRepository;
import com.loan.loan_processing_system.dto.LoanRequest;
import com.loan.loan_processing_system.entity.User;
import com.loan.loan_processing_system.repository.UserRepository;
import com.loan.loan_processing_system.exception.UserNotFoundException;
import com.loan.loan_processing_system.entity.LoanStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import java.time.LocalDateTime;
@Service
public class LoanService {

	@Autowired
	private UserRepository userRepository;
	
    @Autowired
    private LoanRepository repository;

    public Loan applyLoan(LoanRequest request) {

        User user = userRepository
                .findById(request.getUserId())
                .orElseThrow(() ->
                new UserNotFoundException(
                "User Not Found With ID : "
                + request.getUserId()));

        Loan loan = new Loan();

        loan.setLoanType(request.getLoanType());
        loan.setAmount(request.getAmount());
        loan.setTenure(request.getTenure());

        loan.setStatus(LoanStatus.PENDING);

        loan.setCreatedDate(
                LocalDateTime.now());

        loan.setUser(user);

        return repository.save(loan);
    }
    
    public List<Loan> getAllLoans() {
        return repository.findAll();
    }
    
    public List<Loan> getLoansByStatus(
            LoanStatus status) {

        return repository.findByStatus(status);
    }
    
    public Loan getLoanById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException( "Loan Not Found"));
    }
    
    public Loan verifyLoan(Long id) {

        Loan loan = repository.findById(id)
                .orElseThrow();

        loan.setStatus(
                LoanStatus.VERIFIED);

        return repository.save(loan);
    }
    
    public Loan approveLoan(Long id) {

        Loan loan = repository.findById(id)
                .orElseThrow();

        loan.setStatus(LoanStatus.APPROVED);

        return repository.save(loan);
    }
    
    public Loan rejectLoan(Long id) {

        Loan loan = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Loan Not Found"));

        loan.setStatus(LoanStatus.REJECTED);

        return repository.save(loan);
    }
    
    public Page<Loan> getLoans(
            int page,
            int size) {

        return repository.findAll(
                PageRequest.of(page, size));
    }
    
    public List<Loan> getLoansByUser(Long userId) {

        return repository.findByUserId(userId);
    }
    
    public long totalLoans() {

        return repository.count();
    }
    
    public Loan updateLoan(Long id, Loan updatedLoan) {

        Loan loan = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Loan Not Found"));

        loan.setLoanType(updatedLoan.getLoanType());
        loan.setAmount(updatedLoan.getAmount());
        loan.setTenure(updatedLoan.getTenure());

        return repository.save(loan);
    }
    
    public String deleteLoan(Long id) {

        Loan loan = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Loan Not Found"));

        repository.delete(loan);

        return "Loan Deleted Successfully";
    }
    
    public List<Loan> getLoansAboveAmount(
            Double amount) {

        return repository.findByAmountGreaterThan(amount);
    }
}