package com.example.library.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserSubscription {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false)
    private User user;
    @ManyToOne(optional=false)
    private SubscriptionPlan plan;
    @Column(nullable=false)
    private LocalDate startsAt;
    @Column(nullable=false)
    private LocalDate expiresAt;
}
