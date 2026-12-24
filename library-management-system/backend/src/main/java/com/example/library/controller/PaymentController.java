package com.example.library.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    @PostMapping("/razorpay/order")
    public Map<String,Object> createOrder(@RequestBody Map<String,Object> request) {
        // Integrate the official Razorpay Java SDK here using keys from environment variables.
        // Keep secret keys only on the backend. This response is intentionally a development placeholder.
        return Map.of(
            "status", "NOT_CONFIGURED",
            "message", "Add Razorpay server credentials and SDK before enabling payments.",
            "requestedAmount", request.getOrDefault("amount", 0)
        );
    }
}
