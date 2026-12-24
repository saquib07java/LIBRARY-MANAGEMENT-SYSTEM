package com.example.library.repository;
import com.example.library.model.WishlistItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface WishlistRepository extends JpaRepository<WishlistItem, Long> {
    List<WishlistItem> findByUserId(Long userId);
    Optional<WishlistItem> findByUserIdAndBookId(Long userId, Long bookId);
}
