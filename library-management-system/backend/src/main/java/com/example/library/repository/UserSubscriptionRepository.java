package com.example.library.repository;
import com.example.library.model.UserSubscription;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.Optional;
public interface UserSubscriptionRepository extends JpaRepository<UserSubscription, Long> {
    Optional<UserSubscription> findFirstByUserIdAndExpiresAtGreaterThanEqualOrderByExpiresAtDesc(Long userId, LocalDate date);
}
