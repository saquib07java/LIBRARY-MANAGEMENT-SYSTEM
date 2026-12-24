package com.example.library.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String title;

    @Column(nullable=false)
    private String author;

    @Column(unique=true)
    private String isbn;

    @Column(length=2000)
    private String description;

    private String coverUrl;

    @ManyToOne
    private Genre genre;

    @Column(nullable=false)
    private int totalCopies;

    @Column(nullable=false)
    private int availableCopies;
}
