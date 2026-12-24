package com.example.library.controller;

import com.example.library.model.*;
import com.example.library.repository.*;
import com.example.library.service.CurrentUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishlistController {
    private final WishlistRepository wishlist;
    private final BookRepository books;
    private final CurrentUserService current;

    @GetMapping public List<WishlistItem> all() { return wishlist.findByUserId(current.get().getId()); }

    @PostMapping("/{bookId}")
    public WishlistItem add(@PathVariable Long bookId) {
        User u = current.get();
        return wishlist.findByUserIdAndBookId(u.getId(), bookId)
                .orElseGet(() -> wishlist.save(WishlistItem.builder()
                        .user(u).book(books.findById(bookId).orElseThrow()).build()));
    }

    @DeleteMapping("/{bookId}")
    public void remove(@PathVariable Long bookId) {
        wishlist.findByUserIdAndBookId(current.get().getId(), bookId).ifPresent(wishlist::delete);
    }
}
