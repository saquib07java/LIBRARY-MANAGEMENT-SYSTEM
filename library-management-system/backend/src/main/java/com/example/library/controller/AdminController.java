package com.example.library.controller;

import com.example.library.model.LoanStatus;
import com.example.library.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final UserRepository users;
    private final BookRepository books;
    private final LoanRepository loans;
    private final ReservationRepository reservations;

    @GetMapping("/stats")
    public Map<String,Object> stats() {
        long totalCopies = books.findAll().stream().mapToLong(b -> b.getTotalCopies()).sum();
        long available = books.findAll().stream().mapToLong(b -> b.getAvailableCopies()).sum();
        long activeLoans = loans.findAll().stream().filter(l -> l.getStatus() == LoanStatus.ACTIVE).count();
        return Map.of("users", users.count(), "titles", books.count(), "totalCopies", totalCopies,
                "availableCopies", available, "activeLoans", activeLoans, "reservations", reservations.count());
    }
}
