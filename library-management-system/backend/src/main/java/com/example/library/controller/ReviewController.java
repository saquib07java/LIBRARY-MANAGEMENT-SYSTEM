package com.example.library.controller;

import com.example.library.model.*;
import com.example.library.repository.*;
import com.example.library.service.CurrentUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewRepository reviews;
    private final BookRepository books;
    private final LoanRepository loans;
    private final CurrentUserService current;

    public record ReviewRequest(int rating, String comment) {}

    @GetMapping("/book/{bookId}")
    public List<Review> book(@PathVariable Long bookId) {
        return reviews.findByBookIdOrderByCreatedAtDesc(bookId);
    }

    @PostMapping("/{bookId}")
    public Review add(@PathVariable Long bookId, @RequestBody ReviewRequest req) {
        User u = current.get();
        if (req.rating() < 1 || req.rating() > 5) throw new IllegalArgumentException("Rating must be 1-5");
        if (!loans.existsByUserIdAndBookId(u.getId(), bookId))
            throw new IllegalStateException("Only verified borrowers can review");
        Review r = reviews.findByUserIdAndBookId(u.getId(), bookId).orElseGet(Review::new);
        r.setUser(u); r.setBook(books.findById(bookId).orElseThrow());
        r.setRating(req.rating()); r.setComment(req.comment()); r.setCreatedAt(LocalDateTime.now());
        return reviews.save(r);
    }
}
