package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookRepository books;

    @GetMapping
    public List<Book> all(@RequestParam(defaultValue="") String q) {
        return q.isBlank() ? books.findAll() : books.search(q);
    }

    @GetMapping("/{id}")
    public Book one(@PathVariable Long id) {
        return books.findById(id).orElseThrow();
    }
}
