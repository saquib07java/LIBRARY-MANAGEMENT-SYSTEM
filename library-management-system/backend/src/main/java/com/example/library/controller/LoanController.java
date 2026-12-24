package com.example.library.controller;

import com.example.library.model.Loan;
import com.example.library.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {
    private final LoanService service;

    @GetMapping("/me")
    public List<Map<String,Object>> mine() {
        return service.mine().stream().map(l -> {
            Map<String,Object> m = new LinkedHashMap<>();
            m.put("loan", l);
            m.put("outstandingFine", service.outstandingFine(l));
            return m;
        }).toList();
    }

    @PostMapping("/borrow/{bookId}") public Loan borrow(@PathVariable Long bookId) { return service.borrow(bookId); }
    @PostMapping("/{id}/return") public Loan ret(@PathVariable Long id) { return service.returnBook(id); }
    @PostMapping("/{id}/renew") public Loan renew(@PathVariable Long id) { return service.renew(id); }
}
