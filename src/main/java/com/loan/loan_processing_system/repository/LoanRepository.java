package com.loan.loan_processing_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.loan.loan_processing_system.entity.Loan;
import java.util.List;
import com.loan.loan_processing_system.entity.LoanStatus;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByStatus(LoanStatus status);

    List<Loan> findByUserId(Long userId);
    
    List<Loan> findByAmountGreaterThan(Double amount);
}
