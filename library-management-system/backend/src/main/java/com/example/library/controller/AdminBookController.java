package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/books")
@RequiredArgsConstructor
public class AdminBookController {
    private final BookRepository books;

    @GetMapping public List<Book> all() { return books.findAll(); }

    @PostMapping
    public Book create(@RequestBody Book b) {
        if (b.getAvailableCopies() == 0) b.setAvailableCopies(b.getTotalCopies());
        return books.save(b);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book in) {
        Book b = books.findById(id).orElseThrow();
        b.setTitle(in.getTitle()); b.setAuthor(in.getAuthor()); b.setIsbn(in.getIsbn());
        b.setDescription(in.getDescription()); b.setCoverUrl(in.getCoverUrl());
        int delta = in.getTotalCopies() - b.getTotalCopies();
        b.setTotalCopies(in.getTotalCopies());
        b.setAvailableCopies(Math.max(0, b.getAvailableCopies() + delta));
        return books.save(b);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { books.deleteById(id); }
}
