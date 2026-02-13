package com.example.payee.repository;

import com.example.payee.entity.Payee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PayeeRepository extends JpaRepository<Payee, String> {
    Optional<Payee> findByAccountNumber(String accountNumber);
}
