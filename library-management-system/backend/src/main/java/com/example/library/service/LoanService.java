package com.example.library.service;

import com.example.library.model.*;
import com.example.library.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {
    private final LoanRepository loans;
    private final BookRepository books;
    private final ReservationRepository reservations;
    private final CurrentUserService current;
    private final UserSubscriptionRepository subscriptions;

    @Value("${app.loans.days}") int loanDays;
    @Value("${app.loans.max-renewals}") int maxRenewals;
    @Value("${app.loans.fine-per-day}") BigDecimal finePerDay;

    public List<Loan> mine() { return loans.findByUserIdOrderByBorrowedAtDesc(current.get().getId()); }

    @Transactional
    public Loan borrow(Long bookId) {
        User user = current.get();
        Book book = books.findById(bookId).orElseThrow();
        int limit = subscriptions.findFirstByUserIdAndExpiresAtGreaterThanEqualOrderByExpiresAtDesc(user.getId(), LocalDate.now())
                .map(s -> s.getPlan().getMaxActiveLoans()).orElse(2);
        if (loans.countByUserIdAndStatus(user.getId(), LoanStatus.ACTIVE) >= limit)
            throw new IllegalStateException("Active-loan limit reached");
        if (book.getAvailableCopies() <= 0) throw new IllegalStateException("No copies available");
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        books.save(book);
        return loans.save(Loan.builder().user(user).book(book).borrowedAt(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(loanDays)).status(LoanStatus.ACTIVE)
                .renewalCount(0).finePaid(BigDecimal.ZERO).build());
    }

    @Transactional
    public Loan renew(Long loanId) {
        Loan l = ownedActive(loanId);
        if (l.getRenewalCount() >= maxRenewals) throw new IllegalStateException("Renewal limit reached");
        boolean queueExists = reservations.findFirstByBookIdAndStatusOrderByCreatedAtAsc(l.getBook().getId(), ReservationStatus.WAITING).isPresent();
        if (queueExists) throw new IllegalStateException("Cannot renew; another member has reserved this book");
        l.setDueDate(l.getDueDate().plusDays(loanDays));
        l.setRenewalCount(l.getRenewalCount() + 1);
        return loans.save(l);
    }

    @Transactional
    public Loan returnBook(Long loanId) {
        Loan l = ownedActive(loanId);
        l.setStatus(LoanStatus.RETURNED);
        l.setReturnedAt(LocalDate.now());
        Book b = l.getBook();
        b.setAvailableCopies(b.getAvailableCopies() + 1);
        books.save(b);
        reservations.findFirstByBookIdAndStatusOrderByCreatedAtAsc(b.getId(), ReservationStatus.WAITING)
                .ifPresent(r -> { r.setStatus(ReservationStatus.FULFILLED); reservations.save(r); });
        return loans.save(l);
    }

    public BigDecimal outstandingFine(Loan l) {
        LocalDate end = l.getReturnedAt() == null ? LocalDate.now() : l.getReturnedAt();
        long overdue = Math.max(0, ChronoUnit.DAYS.between(l.getDueDate(), end));
        return finePerDay.multiply(BigDecimal.valueOf(overdue)).subtract(l.getFinePaid()).max(BigDecimal.ZERO);
    }

    private Loan ownedActive(Long id) {
        Loan l = loans.findById(id).orElseThrow();
        if (!l.getUser().getId().equals(current.get().getId())) throw new SecurityException("Not your loan");
        if (l.getStatus() != LoanStatus.ACTIVE) throw new IllegalStateException("Loan is closed");
        return l;
    }
}
