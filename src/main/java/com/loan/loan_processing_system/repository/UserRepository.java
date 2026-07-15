package com.loan.loan_processing_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.loan.loan_processing_system.entity.User;
import java.util.Optional;

public interface UserRepository
extends JpaRepository<User, Long> {

Optional<User> findByEmail(String email);
}