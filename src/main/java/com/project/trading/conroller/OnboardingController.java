package com.project.trading.conroller;

import com.project.trading.dto.AccountDetailsResponse;
import com.project.trading.dto.OnboardingRequestDTO;
import com.project.trading.entity.CustomerOnboarding;
import com.project.trading.service.OnboardingService;
import com.project.trading.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/onboarding")
@RequiredArgsConstructor
public class OnboardingController {
    private final JwtUtil jwtUtil;
    private final OnboardingService onboardingService;

    @PostMapping("/apply")
    public ResponseEntity<CustomerOnboarding> apply(
            @RequestBody OnboardingRequestDTO dto,HttpServletRequest request) {
        String authHeader =
                request.getHeader("Authorization");

        String token =
                authHeader.substring(7);

        String email =
                jwtUtil.extractUsername(token);
        return ResponseEntity.ok(
                onboardingService.saveOrUpdate(dto,email)
        );
    }


        @GetMapping("/account-details")
        public ResponseEntity<AccountDetailsResponse>
        getAccountDetails(
                HttpServletRequest request
        ) {

            String authHeader =
                    request.getHeader("Authorization");

            String token =
                    authHeader.substring(7);

            String email =
                    jwtUtil.extractUsername(token);


            CustomerOnboarding onboarding = onboardingService.getApplication(email);

            return ResponseEntity.ok(
                    new AccountDetailsResponse(
                            onboarding.getEmail(),
                            onboarding.getAccountNumber()
                    )
            );
        }
}