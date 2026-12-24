package com.example.library.config;

import com.example.library.model.*;
import com.example.library.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final UserRepository users;
    private final BookRepository books;
    private final GenreRepository genres;
    private final SubscriptionPlanRepository plans;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        if (!users.existsByEmail("admin@library.local")) {
            users.save(User.builder().name("Library Admin").email("admin@library.local")
                    .password(encoder.encode("Admin@123")).role(Role.ADMIN).build());
        }
        if (plans.count() == 0) {
            plans.save(SubscriptionPlan.builder().name("Basic").durationDays(30).maxActiveLoans(2).price(new BigDecimal("99")).build());
            plans.save(SubscriptionPlan.builder().name("Plus").durationDays(90).maxActiveLoans(5).price(new BigDecimal("249")).build());
        }
        if (books.count() == 0) {
            Genre fiction = genres.save(Genre.builder().name("Fiction").build());
            Genre tech = genres.save(Genre.builder().name("Technology").build());
            books.save(Book.builder().title("The Sample Library Novel").author("Demo Author").isbn("DEMO-001")
                    .description("Seed data for the starter application.").genre(fiction)
                    .totalCopies(4).availableCopies(4).build());
            books.save(Book.builder().title("Modern Java Systems").author("Demo Engineer").isbn("DEMO-002")
                    .description("A fictional technical title used as seed data.").genre(tech)
                    .totalCopies(3).availableCopies(3).build());
        }
    }
}
