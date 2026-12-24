package com.example.library.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SubscriptionPlan {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, unique=true)
    private String name;
    @Column(nullable=false)
    private int durationDays;
    @Column(nullable=false)
    private int maxActiveLoans;
    @Column(nullable=false, precision=10, scale=2)
    private BigDecimal price;
}
