package com.example.payee.service;

import com.example.payee.dto.PayeeRequest;
import com.example.payee.entity.Payee;
import com.example.payee.repository.PayeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PayeeService {

    private final PayeeRepository repository;

    public String registerPayee(PayeeRequest request) {

        repository.findByAccountNumber(request.getAccountNumber())
                .ifPresent(p -> {
                    throw new RuntimeException("Payee with this account already exists");
                });

        Payee payee = Payee.builder()
                .name(request.getName())
                .accountNumber(request.getAccountNumber())
                .ifscCode(request.getIfscCode())
                .contactNumber(request.getContactNumber())
                .build();

        Payee saved = repository.save(payee);

        return saved.getPayeeId();
    }
}
