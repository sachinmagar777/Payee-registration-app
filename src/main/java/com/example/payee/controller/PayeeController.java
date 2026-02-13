package com.example.payee.controller;

import com.example.payee.dto.PayeeRequest;
import com.example.payee.service.PayeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payees")
@RequiredArgsConstructor
public class PayeeController {

    private final PayeeService service;

    @PostMapping("/register")
    public ResponseEntity<String> registerPayee(@Valid @RequestBody PayeeRequest request) {
        String payeeId = service.registerPayee(request);
        return ResponseEntity.ok("Payee Registered Successfully. PayeeId: " + payeeId);
    }
}
