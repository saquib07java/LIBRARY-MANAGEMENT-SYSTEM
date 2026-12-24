package com.example.library.controller;

import com.example.library.model.*;
import com.example.library.repository.*;
import com.example.library.service.CurrentUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationRepository reservations;
    private final BookRepository books;
    private final CurrentUserService current;

    @GetMapping("/me")
    public List<Reservation> mine() {
        return reservations.findByUserIdOrderByCreatedAtDesc(current.get().getId());
    }

    @PostMapping("/{bookId}")
    public Reservation create(@PathVariable Long bookId) {
        User u = current.get();
        Book b = books.findById(bookId).orElseThrow();
        if (b.getAvailableCopies() > 0) throw new IllegalStateException("Book is available; borrow it instead");
        if (reservations.existsByUserIdAndBookIdAndStatus(u.getId(), bookId, ReservationStatus.WAITING))
            throw new IllegalStateException("Already reserved");
        return reservations.save(Reservation.builder().user(u).book(b)
                .createdAt(LocalDateTime.now()).status(ReservationStatus.WAITING).build());
    }
}
