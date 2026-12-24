package com.example.library.repository;
import com.example.library.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByUserIdOrderByBorrowedAtDesc(Long userId);
    long countByUserIdAndStatus(Long userId, LoanStatus status);
    boolean existsByUserIdAndBookId(Long userId, Long bookId);
}
