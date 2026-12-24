package com.example.library.controller;

import com.example.library.model.*;
import com.example.library.repository.*;
import com.example.library.service.CurrentUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {
    private final SubscriptionPlanRepository plans;
    private final UserSubscriptionRepository subscriptions;
    private final CurrentUserService current;

    @GetMapping("/plans")
    public List<SubscriptionPlan> plans() { return plans.findAll(); }

    @PostMapping("/{planId}")
    public UserSubscription subscribe(@PathVariable Long planId) {
        SubscriptionPlan p = plans.findById(planId).orElseThrow();
        LocalDate start = LocalDate.now();
        return subscriptions.save(UserSubscription.builder().user(current.get()).plan(p)
                .startsAt(start).expiresAt(start.plusDays(p.getDurationDays())).build());
    }
}
