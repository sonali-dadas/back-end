package com.project.trading.repository;

import com.project.trading.entity.CustomerOnboarding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerOnboardingRepository
        extends JpaRepository<CustomerOnboarding, Long> {
    Optional<CustomerOnboarding>
    findByEmail(String email);


}
