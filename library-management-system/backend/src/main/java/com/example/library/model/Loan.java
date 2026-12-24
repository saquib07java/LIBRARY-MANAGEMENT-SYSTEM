package com.example.library.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Loan {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    private User user;

    @ManyToOne(optional=false)
    private Book book;

    @Column(nullable=false)
    private LocalDate borrowedAt;

    @Column(nullable=false)
    private LocalDate dueDate;

    private LocalDate returnedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private LoanStatus status;

    @Column(nullable=false)
    private int renewalCount;

    @Column(nullable=false, precision=10, scale=2)
    private BigDecimal finePaid = BigDecimal.ZERO;
}
