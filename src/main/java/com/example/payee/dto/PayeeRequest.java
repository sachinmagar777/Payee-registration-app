package com.example.payee.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PayeeRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String accountNumber;

    @NotBlank
    private String ifscCode;

    @NotBlank
    private String contactNumber;
}
