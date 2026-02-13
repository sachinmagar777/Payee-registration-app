package com.example.payee.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "payees", uniqueConstraints = {
        @UniqueConstraint(columnNames = "accountNumber")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payee {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String payeeId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String accountNumber;

    @Column(nullable = false)
    private String ifscCode;

    @Column(nullable = false)
    private String contactNumber;
}
